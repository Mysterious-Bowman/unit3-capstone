public class Cat {
   
   private static int numCats = 0;
   
   private String name;
   private int age;
   private String coloring;
   private boolean perfersWetFood;
   private double weight;
   private FavoriteToy favoriteToy;
   
   
   public Cat() {
      name = "fluff";
      age = 1;
      coloring = "grey";
      perfersWetFood = false;
      weight = 0.1;
      favoriteToy = new FavoriteToy();
      numCats++;
   }
   
   public Cat(String name, int age, double weight) {
      this.name = name;
      this.age = age;
      coloring = "grey";
      perfersWetFood = false;
      this.weight = weight;
      favoriteToy = new FavoriteToy();
      numCats++;
   }
   
   public Cat(String name, int age, String coloring, boolean perfersWetFood, double weight, String appearance, double cost, int daysItLasts) {
      this.name = name;
      this.age = age;
      this.coloring = coloring;
      this.perfersWetFood = perfersWetFood;
      this.weight = weight;
      this.favoriteToy = new FavoriteToy(appearance,cost,daysItLasts);
      numCats++;
   }
   
   
   public String toString() {return "A cat named " + name + " who is " + age + " and who favorite toy is a " + favoriteToy.toString();}
   
   public String getName() {return name;}
   public int getAge() {return age;}
   public String getColoring() {return coloring;}
   public boolean getPerfersWetFood() {return perfersWetFood;}
   public double getWeight() {return weight;}
   public FavoriteToy getFavoriteToy() {return favoriteToy;}
   
   public void setName(String name) {this.name = name;}
   public void setAge(int age) {this.age = age;}
   public void setColoring(String coloring) {this.coloring = coloring;}
   public void setPerfersWetFood(boolean perfersWetFood) {this.perfersWetFood = perfersWetFood;}
   public void setWeight(double weight) {this.weight = weight;}
   public void setFavoriteToy(FavoriteToy favoriteToy) {this.favoriteToy = favoriteToy;}
   
   
   
}