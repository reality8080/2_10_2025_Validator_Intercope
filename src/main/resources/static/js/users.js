const apiBase = 'http://localhost:8080/api/users';
const userModal = new bootstrap.Modal(document.getElementById('userModal'));

async function loadUsers() {
    try {
        const res = await fetch(apiBase); // Giả sử thêm endpoint GET /api/users ở backend (hiện không có, cần add)
        if (!res.ok) throw new Error('Failed to fetch users');
        const data = await res.json();
        const table = document.getElementById('userTable');
        table.innerHTML = '';
        data.forEach(u => {
            table.innerHTML += `
                <tr>
                    <td>${u.id}</td>
                    <td>${u.username}</td>
                    <td>
                        <button class="btn btn-sm btn-warning" onclick="editUser('${u.id}')">Edit</button>
                        <button class="btn btn-sm btn-danger" onclick="deleteUser('${u.id}')">Delete</button>
                    </td>
                </tr>
            `;
        });
    } catch (error) {
        handleError(error);
    }
}

document.getElementById('addUserBtn').addEventListener('click', () => {
    document.getElementById('userId').value = '';
    document.getElementById('username').value = '';
    document.getElementById('email').value = '';
    userModal.show();
});

document.getElementById('saveUser').addEventListener('click', async () => {
    const id = document.getElementById('userId').value;
    const user = {
        username: document.getElementById('username').value,
        email: document.getElementById('email').value
        // Thêm fields khác từ entity User
    };

    try {
        const method = id ? 'PUT' : 'POST';
        const url = id ? `${apiBase}/${id}` : apiBase;
        const res = await fetch(url, {
            method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(user)
        });
        if (!res.ok) throw new Error('Failed to save user');
        userModal.hide();
        loadUsers();
    } catch (error) {
        handleError(error);
    }
});

async function editUser(id) {
    try {
        const res = await fetch(`${apiBase}/${id}`);
        if (!res.ok) throw new Error('Failed to fetch user');
        const u = await res.json();
        document.getElementById('userId').value = u.id;
        document.getElementById('username').value = u.username;
        document.getElementById('email').value = u.email;
        userModal.show();
    } catch (error) {
        handleError(error);
    }
}

async function deleteUser(id) {
    if (confirm('Are you sure?')) {
        try {
            const res = await fetch(`${apiBase}/${id}`, { method: 'DELETE' });
            if (!res.ok) throw new Error('Failed to delete user');
            loadUsers();
        } catch (error) {
            handleError(error);
        }
    }
}

window.onload = loadUsers;