public class CatTester {
   public static void main(String[] args) {
      Cat cat1 = new Cat();
      Cat cat2 = new Cat("fluff", 12, 15.0);
      FavoriteToy toy1 = new FavoriteToy("Blue plastic ball", 2.5, 20);
      Cat cat3 = new Cat("floof", 14, "dark gray", true, 16.0, toy1);
      
      System.out.println(cat3.toString());
      
      
      
   }
   
   
   
   
   
}