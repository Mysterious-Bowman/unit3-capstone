public class Cat {
   
   private static int numCats = 0;
   
   private String name;
   private int age;
   private String coloring;
   private boolean perfersWetFood;
   private double weight;
   private FavoriteToy favoriteToy;
   
   
   public Cat() {
      name = "A";
      age = 1;
      coloring = "grey";
      perfersWetFood = false;
      weight = 0.1;
      favoriteToy = new FavoriteToy();
   }
   
   public Cat(String name, int age, double weight) {
      this.name = name;
      this.age = age;
      coloring = "grey";
      perfersWetFood = false;
      this.weight = weight;
      favoriteToy = new FavoriteToy();
   }
   
   public Cat(String name, int age, String coloring, boolean perfersWetFood, double weight, FavoriteToy favoriteToy) {
      this.name = name;
      this.age = age;
      this.coloring = coloring;
      this.perfersWetFood = perfersWetFood;
      this.weight = weight;
      this.favoriteToy = favoriteToy;
   }
   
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