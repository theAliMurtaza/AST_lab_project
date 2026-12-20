package steps;

import shop.Cart;

public class World {

    Cart cart;

    IllegalArgumentException error;

    void reset() {
        cart = new Cart();
        error = null;
    }
}