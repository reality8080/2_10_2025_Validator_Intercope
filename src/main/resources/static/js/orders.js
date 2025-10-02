const apiBase = 'http://localhost:8080/api/orders';
const orderModal = new bootstrap.Modal(document.getElementById('orderModal'));
const demoUserId = 'user1'; // Giả sử cho demo

async function loadOrders() {
    try {
        const res = await fetch(`${apiBase}/user/${demoUserId}`);
        if (!res.ok) throw new Error('Failed to fetch orders');
        const data = await res.json();
        const table = document.getElementById('orderTable');
        table.innerHTML = '';
        data.forEach(o => {
            table.innerHTML += `
                <tr>
                    <td>${o.id}</td>
                    <td>${o.status}</td>
                    <td>
                        <button class="btn btn-sm btn-warning" onclick="editOrder('${o.id}')">Edit Status</button>
                    </td>
                </tr>
            `;
        });
    } catch (error) {
        handleError(error);
    }
}

document.getElementById('addOrderBtn').addEventListener('click', () => {
    document.getElementById('orderId').value = '';
    document.getElementById('userId').value = demoUserId;
    document.getElementById('orderStatus').value = 'PENDING';
    orderModal.show();
});

document.getElementById('saveOrder').addEventListener('click', async () => {
    const id = document.getElementById('orderId').value;
    const userId = document.getElementById('userId').value;
    const status = document.getElementById('orderStatus').value;

    if (id) {
        // Update status
        try {
            const res = await fetch(`${apiBase}/${id}/status?status=${status}`, { method: 'PUT' });
            if (!res.ok) throw new Error('Failed to update order');
            orderModal.hide();
            loadOrders();
        } catch (error) {
            handleError(error);
        }
    } else {
        // Create new order (demo đơn giản, cần adjust cho full entity)
        const request = {
            order: { status: status }, // Entity Order
            orderItems: [], // List<OrderItem> - thêm nếu cần
            orderDetail: {} // OrderDetail - thêm nếu cần
        };
        try {
            const res = await fetch(`${apiBase}/${userId}`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(request)
            });
            if (!res.ok) throw new Error('Failed to create order');
            orderModal.hide();
            loadOrders();
        } catch (error) {
            handleError(error);
        }
    }
});

async function editOrder(id) {
    // Giả sử fetch order detail (backend không có GET /orders/{id}, cần thêm)
    document.getElementById('orderId').value = id;
    // Fetch và populate status nếu cần
    orderModal.show();
}

window.onload = loadOrders;