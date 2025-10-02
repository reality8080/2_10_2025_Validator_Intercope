package hcmute.edu.vn.ck.Service.Implement;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.ORDER.OrderDetail;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItem;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItemCustomization;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import hcmute.edu.vn.ck.Entity.USER.User;
import hcmute.edu.vn.ck.Repository.ORDER.OrderDetailRepository;
import hcmute.edu.vn.ck.Repository.ORDER.OrderItemCustomizationRepository;
import hcmute.edu.vn.ck.Repository.ORDER.OrderItemRepository;
import hcmute.edu.vn.ck.Repository.ORDER.OrderRepository;
import hcmute.edu.vn.ck.Repository.PRODUCT.ProductRepository;
import hcmute.edu.vn.ck.Repository.USER.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImple implements hcmute.edu.vn.ck.Service.OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final OrderItemCustomizationRepository customizationRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public Order createOrder(String userId, Order order, List<OrderItem> orderItems, OrderDetail orderDetail, List<OrderItemCustomization> customizations) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        order.setUser(user);
        order.setCreatedAt(LocalDateTime.now());
        order.setTotalPrice(calculateTotalPrice(orderItems));
        Order savedOrder = orderRepository.save(order);

        orderDetail.setOrder(savedOrder);
        orderDetailRepository.save(orderDetail);

        for (OrderItem item : orderItems) {
            Product product = productRepository.findById(item.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            item.setOrder(savedOrder);
            item.setProduct(product);
            orderItemRepository.save(item);

            // Lưu customizations cho mỗi OrderItem
            for (OrderItemCustomization customization : customizations) {
                if (customization.getItem() != null && customization.getItem().getItemId().equals(item.getItemId())) {
                    customization.setItem(item);
                    customizationRepository.save(customization);
                }
            }
        }

        return savedOrder;
    }

    @Override
    public OrderDetail updateOrderStatus(String orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        OrderDetail detail = orderDetailRepository.findByOrder(order)
                .orElseThrow(() -> new RuntimeException("Order detail not found"));
        detail.setStatus(status);
        return orderDetailRepository.save(detail);
    }

    @Override
    public List<Order> getOrdersByUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public OrderDetail getOrderDetailByOrderId(String orderId) {
        Order order = getOrderById(orderId);
        return orderDetailRepository.findByOrder(order)
                .orElseThrow(() -> new RuntimeException("Order detail not found"));
    }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(String orderId) {
        Order order = getOrderById(orderId);
        return orderItemRepository.findByOrder(order);
    }

    @Override
    public List<OrderItemCustomization> getCustomizationsByItemId(String itemId) {
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
        return customizationRepository.findByItem(item);
    }

    @Override
    public Order updateOrder(String orderId, Order order) {
        Order existingOrder = getOrderById(orderId);
        existingOrder.setUser(userRepository.findById(order.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found")));
        existingOrder.setTotalPrice(order.getTotalPrice());
        return orderRepository.save(existingOrder);
    }

    @Override
    public OrderDetail updateOrderDetail(String orderId, OrderDetail orderDetail) {
        Order order = getOrderById(orderId);
        OrderDetail existingDetail = orderDetailRepository.findByOrder(order)
                .orElseThrow(() -> new RuntimeException("Order detail not found"));
        existingDetail.setStatus(orderDetail.getStatus());
        existingDetail.setPaymentMethod(orderDetail.getPaymentMethod());
        existingDetail.setDeliveryAddress(orderDetail.getDeliveryAddress());
        return orderDetailRepository.save(existingDetail);
    }

    @Override
    public OrderItem updateOrderItem(String orderId, String itemId, OrderItem orderItem) {
        Order order = getOrderById(orderId);
        OrderItem existingItem = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
        if (!existingItem.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to the specified order");
        }
        existingItem.setProduct(productRepository.findById(orderItem.getProduct().getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found")));
        existingItem.setQuantity(orderItem.getQuantity());
        existingItem.setUnitPrice(orderItem.getUnitPrice());
        return orderItemRepository.save(existingItem);
    }

    @Override
    public OrderItemCustomization updateCustomization(String orderId, String itemId, String customizationId, OrderItemCustomization customization) {
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to the specified order");
        }
        OrderItemCustomization existingCustomization = customizationRepository.findById(customizationId)
                .orElseThrow(() -> new RuntimeException("Customization not found"));
        existingCustomization.setSize(customization.getSize());
        existingCustomization.setToppings(customization.getToppings());
        return customizationRepository.save(existingCustomization);
    }

    @Override
    public void deleteOrder(String orderId) {
        Order order = getOrderById(orderId);
        // Xóa các OrderItem liên quan
        List<OrderItem> items = orderItemRepository.findByOrder(order);
        for (OrderItem item : items) {
            // Xóa các customization liên quan
            List<OrderItemCustomization> customizations = customizationRepository.findByItem(item);
            customizationRepository.deleteAll(customizations);
            orderItemRepository.delete(item);
        }
        // Xóa OrderDetail
        OrderDetail detail = orderDetailRepository.findByOrder(order)
                .orElse(null);
        if (detail != null) {
            orderDetailRepository.delete(detail);
        }
        // Xóa Order
        orderRepository.delete(order);
    }

    @Override
    public void deleteOrderItem(String orderId, String itemId) {
        Order order = getOrderById(orderId);
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to the specified order");
        }
        // Xóa các customization liên quan
        List<OrderItemCustomization> customizations = customizationRepository.findByItem(item);
        customizationRepository.deleteAll(customizations);
        orderItemRepository.delete(item);
    }

    @Override
    public void deleteCustomization(String orderId, String itemId, String customizationId) {
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("Order item does not belong to the specified order");
        }
        OrderItemCustomization customization = customizationRepository.findById(customizationId)
                .orElseThrow(() -> new RuntimeException("Customization not found"));
        customizationRepository.delete(customization);
    }

    @Override
    public double calculateTotalPrice(List<OrderItem> orderItems) {
        return orderItems.stream()
                .mapToDouble(item -> item.getUnitPrice() * item.getQuantity())
                .sum();
    }
}