package model;

public interface OrderService {
    void addOrder (Order order);
    void printOrders ();
    void updateOrder (String id) throws Exception;
    void deleteOrder(String id) throws Exception;
}
