const components = {
    bookCard: (book) => `
        <div class="book-card" onclick="router.navigate('/books/${book.id}')">
            <div class="book-cover">
                <img src="${book.coverImageUrl || 'https://via.placeholder.com/250x350'}" alt="${book.title}">
            </div>
            <div class="book-info">
                <h3 class="book-title">${book.title}</h3>
                <p class="book-author">by ${book.author}</p>
                <p class="book-price">$${book.price.toFixed(2)}</p>
            </div>
        </div>
    `,

    cartItem: (item) => `
        <div class="cart-item">
            <div class="cart-item-info">
                <img src="${item.coverUrl || 'https://via.placeholder.com/60x90'}" alt="${item.bookTitle}">
                <div>
                    <h4>${item.bookTitle}</h4>
                    <p>$${item.price.toFixed(2)} x ${item.quantity}</p>
                </div>
            </div>
            <button class="remove-btn" onclick="app.removeFromCart(${item.id})">
                <i class="fas fa-trash"></i>
            </button>
        </div>
    `,

    orderItem: (order) => `
        <div class="cart-item" style="cursor: default;">
            <div class="cart-item-info">
                <div>
                    <h4>Order #${order.id}</h4>
                    <p>Date: ${new Date(order.createdAt).toLocaleDateString()}</p>
                    <p>Status: <span style="color: var(--secondary-color); font-weight: bold;">${order.status}</span></p>
                </div>
            </div>
            <div style="text-align: right;">
                <p style="font-weight: bold; font-size: 1.2rem;">$${order.totalAmount.toFixed(2)}</p>
                <p>${order.items.length} items</p>
            </div>
        </div>
    `
};
