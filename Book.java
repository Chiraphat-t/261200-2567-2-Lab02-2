public class Book {
    String title;
    String author;
    double price;
    double discount;

    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
        this.discount = 0.0;
    }
    public Book(String title,String author,double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("author: " + author);
        System.out.println("price: " + price);

    }
    public void updatePrice(double newPrice) {
        if (newPrice>=0) {
            this.price = newPrice;
        }
        else {
            System.out.println("eror");
        }

    }
    public void applyDiscount(double newdiscount){
        if (newdiscount < 100.0 && newdiscount > 0.0){
            this.discount = newdiscount;
            this.price = price - (price*(discount/100));
        }
        else{
            System.out.println("The discount percentage must be greater than 0.00 and less than 100.00");
        }
    }

}
