package Uebung7;


public class maintest {
    public static void main(String[] args) {
//        Product p = new Product(1, "Pizza", 100.0, 2);
//        Order o = new Order(1,p ,1, status.NEW);
//        o.setStatus(status.COMPLETED);
//        System.out.println(o.getStatus());

        Product p2 = new Product(2, "Burger", 20.0, 4);
        Order o2 = new Order(2, p2, 4, status.NEW);
        Thread op1 = new OrderProzessor2(o2);
        Thread op2 = new OrderProzessor2(o2);
        op1.start();
        op2.start();
    }
}
