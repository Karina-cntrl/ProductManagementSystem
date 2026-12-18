public class Main {
    public static void main(String[] args){
       Product[] products = new Product[5];
    //No-argument constructor + setters
       products[0] = new Product();
       products[0].setName("Chess");
       products[0].setCategory("Gameboard");
       products[0].setPrice(4500.0);
    //Parameterized constructor
       products[1] = new Product("Puzzle", "Gameboard", 6000.0);
    //No-argument constructor + setters
       products[2] = new Product();
       products[2].setName("Piano");
       products[2].setCategory("Instruments");
       products[2].setPrice(65000.0);
    //Parameterized constructor
       products[3] = new Product("Teddy", "Toys", 1500.0);
       products[4] = new Product("Dombra", "Instruments", 45000.0);

       for(int i = 0; i < products.length; i++){
           System.out.println(products[i]);
       }
    }
}