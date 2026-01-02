package pawsshop;

import java.io.BufferedReader;
import java.io.IOException; 
import java.util.ArrayList;
import java.util.List;

public class ViewCashier {
    FileSystem fileSystem = new FileSystem("ProductDetails.txt");

    private String Category;  //abstraction
    private int Quantity;
    private double Price;      //ENCAPSULATION

    private int ProductCount;

    public ViewCashier() {}

    public ViewCashier(String Category, int Quantity, double Price) {
        this.Category = Category;
        this.Quantity = Quantity;
        this.Price = Price;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }

    public int getProductCount() {
        return ProductCount;
    }

    public void setProductCount(int ProductCount) {
        this.ProductCount = ProductCount;
    }

    public boolean addNewProduct() {
        if (!fileSystem.create_NewFile()) {
            String record = Category + " " + Quantity + " " + Price;
            System.out.println("Writing to file: " + record);
            return fileSystem.writeDataToFile(record);
        }

        return false;
    }

    public List<String[]> searchProducts(String category) {
    List<String[]> matchingProducts = new ArrayList<>();
    try {
        BufferedReader productReader = fileSystem.readAFile();
        String product;

        while ((product = productReader.readLine()) != null) {
            System.out.println("Read from file: " + product); 
            String[] words = product.trim().split("\\s+"); 
            if (words.length >= 3 && words[0].equalsIgnoreCase(category)) { 
                matchingProducts.add(words); 
            }
        }
    } catch (IOException ex) {
        System.err.println("Error searching product: " + ex);
    }
    return matchingProducts; 
}


}
