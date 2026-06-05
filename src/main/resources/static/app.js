async function   loadProducts() {

    const response = await fetch('/products');
    const products = await response.json();

    let html = "";

    products.forEach(product => {

        html += `
        <div class="product-card">
            <h3>${product.name}</h3>
            <p class="price">₹${product.price}</p>
            <p class="quantity">
                Available: ${product.quantity}
            </p>
            <button onclick="addToCart(${product.id})">
                Add to Cart
            </button>
        </div>
        `;
    });

    document.getElementById("products").innerHTML = html;
}

async function addToCart(productId) {

    const response = await fetch(
        `/cart/${productId}?quantity=1`,
        {
            method: 'POST'
        }
    );

    if (response.ok) {
        alert("Product added to cart!");
    } else {
        alert("Failed to add product");
    }
}