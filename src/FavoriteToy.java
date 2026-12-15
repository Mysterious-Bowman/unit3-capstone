public class FavoriteToy {
   
   private static int numToys = 0;
   
   private String appearance;
   private double cost;
   private int daysItLasts;
   
   public FavoriteToy() {
      appearance = "Yellow ball";
      cost = 1.5;
      daysItLasts = 10;
   }
   
   public FavoriteToy(String appearance, double cost, int daysItLasts) {
      this.appearance = appearance;
      this.cost = cost;
      this.daysItLasts = daysItLasts;
   }
   
   public String toString() {return appearance + " which costs " + cost + "$";}
}