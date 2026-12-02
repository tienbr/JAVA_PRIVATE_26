package model;

public interface ProductService {
    void addProduct (Product product);
    Product findById (String id) throws Exception;
    void printProducts ();
}
