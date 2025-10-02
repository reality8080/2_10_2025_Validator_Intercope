const apiBase = 'http://localhost:8080/api/users';

document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;

    try {
        const res = await fetch(`${apiBase}/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });
        if (!res.ok) {
            const errorData = await res.json();
            throw new Error(errorData.message || 'Login failed');
        }
        const data = await res.json();
        // Giả sử backend trả về token hoặc user info
        localStorage.setItem('user', JSON.stringify(data));
        window.location.href = '/index.html';
    } catch (error) {
        handleError(error);
    }
});