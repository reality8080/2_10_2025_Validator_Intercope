const apiBase = 'http://localhost:8080/api/users';

document.getElementById('registerForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const user = {
        username: document.getElementById('username').value,
        email: document.getElementById('email').value,
        password: document.getElementById('password').value
        // Thêm fields khác nếu entity User yêu cầu
    };

    try {
        const res = await fetch(apiBase, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(user)
        });
        if (!res.ok) {
            const errorData = await res.json();
            throw new Error(errorData.message || 'Registration failed');
        }
        alert('Registration successful! Please login.');
        window.location.href = '/login.html';
    } catch (error) {
        handleError(error);
    }
});