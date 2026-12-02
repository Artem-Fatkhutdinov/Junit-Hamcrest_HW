public class ProductService {

    public boolean addProduct(Product product) {
        if (product == null) {
            return false;
        }

        if (product.getName() == null || product.getName().isBlank()) {
            return false;
        }

        if (product.getPrice() <= 0) {
            return false;
        }

        if (product.getQuantity() < 0) {
            return false;
        }

        return true;
    }

    public boolean isAvailable(Product product) {
        if (product == null) {
            return false;
        }

        return product.getQuantity() > 0;
    }
}
