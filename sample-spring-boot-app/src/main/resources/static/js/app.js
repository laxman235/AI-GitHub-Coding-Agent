document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('register-form');
    const feedback = document.getElementById('auth-feedback');
    if (form) {
        form.addEventListener('submit', async (e) => {
            e.preventDefault();
            const username = document.getElementById('reg-username').value;
            const email = document.getElementById('reg-email').value;
            const password = document.getElementById('reg-password').value;
            feedback.textContent = 'Registering candidate...';
            feedback.style.color = 'var(--text-muted)';
            try {
                const res = await fetch('/api/auth/register', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ username, email, password })
                });
                if (res.ok) {
                    const data = await res.json();
                    feedback.textContent = `Candidate '${data.username}' registered successfully!`;
                    feedback.style.color = 'var(--success)';
                    form.reset();
                } else {
                    const err = await res.json();
                    feedback.textContent = err.message || 'Registration failed.';
                    feedback.style.color = '#ef4444';
                }
            } catch (err) {
                feedback.textContent = 'Network or server error connecting to CareerPilot backend.';
                feedback.style.color = '#ef4444';
            }
        });
    }
});
