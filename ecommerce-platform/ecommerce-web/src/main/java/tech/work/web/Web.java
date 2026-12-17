package tech.work.web;

import tech.work.order.OrderService;
import tech.work.product.ProductService;

public class Web {

    static void main() {
        new OrderService().info();
        new ProductService().info();
    }

}
