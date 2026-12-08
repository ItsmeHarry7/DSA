package Arrays.CustomArray;

public class Markers {
    String brand;
    String color;
    int price;

    Markers(String brand, String color, int price) {
        this.brand = brand;
        this.color = color;
        this.price = price;
    }

    @Override 
    public String toString(){
        return "Brand :" +brand+ " Color : "+ color +" price" +price;
    }

    public static void main(String[] args) {
        Markers [] markers = new Markers[6];
        markers [0] = new Markers("doms", "Red", 30);
        markers [1] = new Markers("camal", "black", 40);
        markers [2] = new Markers("Apsa", "Red", 35);
        markers [3] = new Markers("doms", "blue", 20);
        markers [4] = new Markers("Aspa", "Red", 50);
        markers [5] = new Markers("camel", "black", 10);

        for(Markers ele : markers){
            System.out.println((markers));
        }

    }
}
