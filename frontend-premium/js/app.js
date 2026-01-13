const app = {
    user: null,
    
    init: () => {
        app.checkAuth();
        app.setupRouter();
    },

    checkAuth: () => {
        const token = api.getToken();
        if (token) {
            // Decode token to get user info (simplified)
            try {
                const payload = JSON.parse(atob(token.split('.')[1]));
                app.user = {
                    username: payload.sub,
                    role: payload.authorities[0]
                };
                document.getElementById('cartLink').style.display = 'flex';
                app.updateNav(true);
                if (app.user.role === 'ROLE_REGISTERED') {
                    app.updateCartCount();
                }
            } catch (e) {
                api.removeToken();
                app.updateNav(false);
            }
        } else {
            app.updateNav(false);
        }
    },

    updateNav: (isLoggedIn) => {
        const navLinks = document.getElementById('navLinks');
        if (isLoggedIn) {
            navLinks.innerHTML = `
                <a href="#" onclick="router.navigate('/')">Home</a>
                <a href="#" onclick="router.navigate('/books')">Books</a>
                ${app.user.role === 'ROLE_ADMIN' ? '<a href="#" onclick="router.navigate(\'/admin\')">Admin</a>' : '<a href="#" onclick="router.navigate(\'/orders\')">My Orders</a>'}
                <a href="#" onclick="app.logout()">Logout</a>
            `;
        } else {
            navLinks.innerHTML = `
                <a href="#" onclick="router.navigate('/')">Home</a>
                <a href="#" onclick="router.navigate('/books')">Books</a>
                <a href="#" onclick="router.navigate('/login')">Login</a>
                <a href="#" onclick="router.navigate('/register')">Register</a>
            `;
        }
    },

    updateCartCount: async () => {
        // Mock user ID 1 for now, in real app extract from token or user profile
        try {
            const items = await api.get('/cart/1'); 
            const count = items.reduce((sum, item) => sum + item.quantity, 0);
            document.getElementById('cartCount').textContent = count;
        } catch (e) {
            console.error('Failed to update cart count');
        }
    },

    logout: () => {
        api.removeToken();
        app.user = null;
        document.getElementById('cartLink').style.display = 'none';
        app.updateNav(false);
        router.navigate('/');
        app.showToast('Logged out successfully');
    },

    showToast: (message) => {
        const toast = document.getElementById('toast');
        toast.textContent = message;
        toast.className = 'toast show';
        setTimeout(() => { toast.className = toast.className.replace('show', ''); }, 3000);
    },

    // Page Renderers
    renderHome: async () => {
        const main = document.getElementById('mainContent');
        try {
            const data = await api.get('/books?size=4');
            main.innerHTML = `
                <section class="hero">
                    <h1>Welcome to BookHaven</h1>
                    <p>Discover your next favorite story today.</p>
                    <button class="btn" onclick="router.navigate('/books')">Browse Collection</button>
                </section>
                <h2>Featured Books</h2>
                <div class="book-grid">
                    ${data.content.map(components.bookCard).join('')}
                </div>
            `;
        } catch (e) {
            main.innerHTML = '<p>Error loading content.</p>';
        }
    },

    renderBooks: async () => {
        const main = document.getElementById('mainContent');
        try {
            const data = await api.get('/books?size=20');
            main.innerHTML = `
                <h1>Our Collection</h1>
                <div class="book-grid" style="margin-top: 20px;">
                    ${data.content.map(components.bookCard).join('')}
                </div>
            `;
        } catch (e) {
            main.innerHTML = '<p>Error loading books.</p>';
        }
    },

    renderBookDetail: async (params) => {
        const main = document.getElementById('mainContent');
        try {
            // Use summary endpoint for guests, full endpoint for registered
            const endpoint = app.user ? `/books/${params.id}` : `/books/${params.id}/summary`;
            const book = await api.get(endpoint);
            
            main.innerHTML = `
                <div class="book-detail-container">
                    <div class="detail-cover">
                        <img src="${book.coverImageUrl || 'https://via.placeholder.com/400x600'}" alt="${book.title}">
                    </div>
                    <div class="detail-info">
                        <h1>${book.title}</h1>
                        <div class="meta-info">
                            <p>By <strong>${book.author}</strong></p>
                            <p>Category: ${book.category || 'General'}</p>
                        </div>
                        <div class="price-tag">$${book.price.toFixed(2)}</div>
                        <div class="description">
                            ${book.description || 'Log in to view full description.'}
                        </div>
                        ${app.user ? 
                            `<button class="btn btn-block" onclick="app.addToCart(${book.id})">Add to Cart</button>` : 
                            `<button class="btn btn-block" onclick="router.navigate('/login')">Login to Purchase</button>`
                        }
                    </div>
                </div>
            `;
        } catch (e) {
            main.innerHTML = '<p>Book not found.</p>';
        }
    },

    renderLogin: () => {
        document.getElementById('mainContent').innerHTML = `
            <div class="auth-container">
                <h2 style="text-align: center; margin-bottom: 20px;">Welcome Back</h2>
                <form onsubmit="app.handleLogin(event)">
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" id="email" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" id="password" required>
                    </div>
                    <button type="submit" class="btn btn-block">Login</button>
                </form>
                <p style="text-align: center; margin-top: 15px;">
                    New here? <a href="#" onclick="router.navigate('/register')" style="color: var(--secondary-color);">Create account</a>
                </p>
            </div>
        `;
    },

    renderRegister: () => {
        document.getElementById('mainContent').innerHTML = `
            <div class="auth-container">
                <h2 style="text-align: center; margin-bottom: 20px;">Join BookHaven</h2>
                <form onsubmit="app.handleRegister(event)">
                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" id="name" required>
                    </div>
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" id="email" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" id="password" required>
                    </div>
                    <button type="submit" class="btn btn-block">Register</button>
                </form>
                <p style="text-align: center; margin-top: 15px;">
                    Already have an account? <a href="#" onclick="router.navigate('/login')" style="color: var(--secondary-color);">Login</a>
                </p>
            </div>
        `;
    },

    renderCart: async () => {
        if (!app.user) return router.navigate('/login');
        const main = document.getElementById('mainContent');
        try {
            const items = await api.get('/cart/1'); // Hardcoded userId 1
            if (items.length === 0) {
                main.innerHTML = '<h1>Your Cart</h1><p>Your cart is empty.</p>';
                return;
            }
            
            const total = items.reduce((sum, item) => sum + (item.price * item.quantity), 0);
            
            main.innerHTML = `
                <h1>Your Cart</h1>
                <div style="display: grid; grid-template-columns: 2fr 1fr; gap: 40px; margin-top: 20px;">
                    <div>
                        ${items.map(components.cartItem).join('')}
                    </div>
                    <div class="cart-summary">
                        <h3>Summary</h3>
                        <div style="display: flex; justify-content: space-between; margin: 20px 0;">
                            <span>Total</span>
                            <span style="font-weight: bold; font-size: 1.2rem;">$${total.toFixed(2)}</span>
                        </div>
                        <button class="btn btn-block" onclick="app.checkout()">Checkout</button>
                    </div>
                </div>
            `;
        } catch (e) {
            main.innerHTML = '<p>Error loading cart.</p>';
        }
    },

    renderOrders: async () => {
        if (!app.user) return router.navigate('/login');
        const main = document.getElementById('mainContent');
        try {
            const orders = await api.get('/orders/user/1'); // Hardcoded userId 1
            main.innerHTML = `
                <h1>My Orders</h1>
                <div style="margin-top: 20px;">
                    ${orders.length ? orders.map(components.orderItem).join('') : '<p>No orders found.</p>'}
                </div>
            `;
        } catch (e) {
            main.innerHTML = '<p>Error loading orders.</p>';
        }
    },

    // Actions
    handleLogin: async (e) => {
        e.preventDefault();
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        try {
            const data = await api.post('/auth/login', { email, password });
            api.setToken(data.token);
            app.checkAuth();
            router.navigate('/');
            app.showToast('Welcome back!');
        } catch (err) {
            app.showToast(err.message);
        }
    },

    handleRegister: async (e) => {
        e.preventDefault();
        const name = document.getElementById('name').value;
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        try {
            const data = await api.post('/auth/register', { name, email, password });
            api.setToken(data.token);
            app.checkAuth();
            router.navigate('/');
            app.showToast('Account created successfully!');
        } catch (err) {
            app.showToast(err.message);
        }
    },

    searchBooks: () => {
        const query = document.getElementById('searchInput').value;
        if (query) {
            // Implement search results page or filter
            app.showToast('Search feature coming soon!');
        }
    },

    addToCart: async (bookId) => {
        try {
            await api.post('/cart/1', { bookId, quantity: 1 }); // Hardcoded userId 1
            app.showToast('Added to cart');
            app.updateCartCount();
        } catch (e) {
            app.showToast('Failed to add to cart');
        }
    },

    removeFromCart: async (cartItemId) => {
        try {
            await api.delete(`/cart/1/${cartItemId}`); // Hardcoded userId 1
            app.renderCart(); // Re-render
            app.updateCartCount();
            app.showToast('Item removed');
        } catch (e) {
            app.showToast('Failed to remove item');
        }
    },

    checkout: async () => {
        try {
            await api.post('/orders/1'); // Hardcoded userId 1
            app.showToast('Order placed successfully!');
            app.updateCartCount();
            router.navigate('/orders');
        } catch (e) {
            app.showToast('Checkout failed');
        }
    },

    setupRouter: () => {
        window.router = new Router({
            '/': app.renderHome,
            '/books': app.renderBooks,
            '/books/:id': app.renderBookDetail,
            '/login': app.renderLogin,
            '/register': app.renderRegister,
            '/cart': app.renderCart,
            '/orders': app.renderOrders,
            '/404': () => document.getElementById('mainContent').innerHTML = '<h1>404 - Page Not Found</h1>'
        });
        window.router.handleRoute();
    }
};

app.init();
