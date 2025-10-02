const apiBase = 'http://localhost:8080/api/products';
const productModal = new bootstrap.Modal(document.getElementById('productModal'));

async function loadProducts() {
    try {
        const res = await fetch(`${apiBase}/available`);
        if (!res.ok) throw new Error('Failed to fetch products');
        const data = await res.json();
        const table = document.getElementById('productTable');
        table.innerHTML = '';
        data.forEach(p => {
            table.innerHTML += `
                <tr>
                    <td>${p.id}</td>
                    <td>${p.name}</td>
                    <td>
                        <button class="btn btn-sm btn-warning" onclick="editProduct('${p.id}')">Edit</button>
                        <button class="btn btn-sm btn-danger" onclick="deleteProduct('${p.id}')">Delete</button>
                    </td>
                </tr>
            `;
        });
    } catch (error) {
        handleError(error);
    }
}

document.getElementById('addProductBtn').addEventListener('click', () => {
    document.getElementById('productId').value = '';
    document.getElementById('productName').value = '';
    document.getElementById('categoryId').value = '';
    document.getElementById('imageFile').value = '';
    productModal.show();
});

document.getElementById('saveProduct').addEventListener('click', async () => {
    const id = document.getElementById('productId').value;
    const formData = new FormData();
    formData.append('product', new Blob([JSON.stringify({
        name: document.getElementById('productName').value
        // Thêm fields khác từ entity Product nếu cần
    })], { type: 'application/json' }));
    formData.append('categoryId', document.getElementById('categoryId').value);
    const imageFile = document.getElementById('imageFile').files[0];
    if (imageFile) formData.append('imageFile', imageFile);

    try {
        const method = id ? 'PUT' : 'POST';
        const url = id ? `${apiBase}/${id}` : apiBase;
        const res = await fetch(url, { method, body: formData });
        if (!res.ok) throw new Error('Failed to save product');
        productModal.hide();
        loadProducts();
    } catch (error) {
        handleError(error);
    }
});

async function editProduct(id) {
    try {
        const res = await fetch(`${apiBase}/${id}`); // Giả sử có endpoint GET /api/products/{id}, nhưng code backend không có - cần thêm nếu dùng
        if (!res.ok) throw new Error('Failed to fetch product');
        const p = await res.json();
        document.getElementById('productId').value = p.id;
        document.getElementById('productName').value = p.name;
        // categoryId không fetch, giả sử
        productModal.show();
    } catch (error) {
        handleError(error);
    }
}

async function deleteProduct(id) {
    if (confirm('Are you sure?')) {
        try {
            const res = await fetch(`${apiBase}/${id}`, { method: 'DELETE' });
            if (!res.ok) throw new Error('Failed to delete product');
            loadProducts();
        } catch (error) {
            handleError(error);
        }
    }
}

window.onload = loadProducts;