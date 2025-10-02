package hcmute.edu.vn.ck.Service;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.ORDER.OrderDetail;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItem;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItemCustomization;

import java.util.List;

public interface OrderService {
    Order createOrder(String userId, Order order, List<OrderItem> orderItems, OrderDetail orderDetail, List<OrderItemCustomization> customizations);
    OrderDetail updateOrderStatus(String orderId, String status);
    List<Order> getOrdersByUser(String userId);
    List<Order> getAllOrders();
    Order getOrderById(String orderId);
    OrderDetail getOrderDetailByOrderId(String orderId);
    List<OrderItem> getOrderItemsByOrderId(String orderId);
    List<OrderItemCustomization> getCustomizationsByItemId(String itemId);
    Order updateOrder(String orderId, Order order);
    OrderDetail updateOrderDetail(String orderId, OrderDetail orderDetail);
    OrderItem updateOrderItem(String orderId, String itemId, OrderItem orderItem);
    OrderItemCustomization updateCustomization(String orderId, String itemId, String customizationId, OrderItemCustomization customization);
    void deleteOrder(String orderId);
    void deleteOrderItem(String orderId, String itemId);
    void deleteCustomization(String orderId, String itemId, String customizationId);
    double calculateTotalPrice(List<OrderItem> orderItems);
}