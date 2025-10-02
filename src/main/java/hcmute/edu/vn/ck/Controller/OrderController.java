package hcmute.edu.vn.ck.Controller;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.ORDER.OrderDetail;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItem;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItemCustomization;
import hcmute.edu.vn.ck.Service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable @NotBlank String orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    @GetMapping("/{orderId}/detail")
    public ResponseEntity<OrderDetail> getOrderDetailByOrderId(@PathVariable @NotBlank String orderId) {
        return ResponseEntity.ok(orderService.getOrderDetailByOrderId(orderId));
    }

    @GetMapping("/{orderId}/items")
    public ResponseEntity<List<OrderItem>> getOrderItemsByOrderId(@PathVariable @NotBlank String orderId) {
        return ResponseEntity.ok(orderService.getOrderItemsByOrderId(orderId));
    }

    @GetMapping("/{orderId}/items/{itemId}/customizations")
    public ResponseEntity<List<OrderItemCustomization>> getCustomizationsByItemId(@PathVariable @NotBlank String orderId, @PathVariable @NotBlank String itemId) {
        return ResponseEntity.ok(orderService.getCustomizationsByItemId(itemId));
    }

    @PostMapping("/{userId}")
    public ResponseEntity<Order> createOrder(
            @PathVariable @NotBlank(message = "User ID is required") String userId,
            @Valid @RequestBody Order order,
            @Valid @RequestBody List<OrderItem> orderItems,
            @Valid @RequestBody OrderDetail orderDetail,
            @RequestBody List<OrderItemCustomization> customizations) {
        return new ResponseEntity<>(orderService.createOrder(userId, order, orderItems, orderDetail, customizations), HttpStatus.CREATED);
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable @NotBlank String orderId,
            @Valid @RequestBody Order order) {
        return ResponseEntity.ok(orderService.updateOrder(orderId, order));
    }

    @PutMapping("/{orderId}/detail")
    public ResponseEntity<OrderDetail> updateOrderDetail(
            @PathVariable @NotBlank String orderId,
            @Valid @RequestBody OrderDetail orderDetail) {
        return ResponseEntity.ok(orderService.updateOrderDetail(orderId, orderDetail));
    }

    @PutMapping("/{orderId}/items/{itemId}")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable @NotBlank String orderId,
            @PathVariable @NotBlank String itemId,
            @Valid @RequestBody OrderItem orderItem) {
        return ResponseEntity.ok(orderService.updateOrderItem(orderId, itemId, orderItem));
    }

    @PutMapping("/{orderId}/items/{itemId}/customizations/{customizationId}")
    public ResponseEntity<OrderItemCustomization> updateCustomization(
            @PathVariable @NotBlank String orderId,
            @PathVariable @NotBlank String itemId,
            @PathVariable @NotBlank String customizationId,
            @Valid @RequestBody OrderItemCustomization customization) {
        return ResponseEntity.ok(orderService.updateCustomization(orderId, itemId, customizationId, customization));
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderDetail> updateOrderStatus(
            @PathVariable @NotBlank String orderId,
            @RequestParam @NotBlank @Pattern(regexp = "PENDING|PREPARING|DELIVERED") String status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, status));
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable @NotBlank String orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{orderId}/items/{itemId}")
    public ResponseEntity<Void> deleteOrderItem(@PathVariable @NotBlank String orderId, @PathVariable @NotBlank String itemId) {
        orderService.deleteOrderItem(orderId, itemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{orderId}/items/{itemId}/customizations/{customizationId}")
    public ResponseEntity<Void> deleteCustomization(@PathVariable @NotBlank String orderId, @PathVariable @NotBlank String itemId, @PathVariable @NotBlank String customizationId) {
        orderService.deleteCustomization(orderId, itemId, customizationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable @NotBlank String userId) {
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }
}