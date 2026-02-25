import entities.Product;
import services.ProductService;


void main() {
    List<Product> list = new ArrayList<>();

    list.add(new Product("TV",900.00));
    list.add(new Product("Smartphone",1500.00));
    list.add(new Product("Tablet",1200.00));
    list.add(new Product("Notebook", 3000.00));
    list.add(new Product("Mouse", 50.00));
    list.add(new Product("Monitor", 500.00));
    list.add(new Product("Headset", 76.00));

    ProductService ps = new ProductService();
    double sum = ps.filteredSum(list, p->p.getName().charAt(0)=='T');
    IO.println("Sum = "+ String.format("%.2f",sum));

}
