package alvarico.allynn.entity;

public class StockItemObjectInput {

    private String brand;
    private String material;
    private String type;
    private int weight;
    private String color;
    private String status;

    public StockItemObjectInput(){}
    public StockItemObjectInput(String b, String m, String t, int w, String c, String s){
        this.brand = b;
        this.material = m;
        this.type = t;
        this.weight = w;
        this.color = c;
        this.status = s;
    }

    public void setBrand(String brand) {this.brand = brand;}

    public void setMaterial(String material) {this.material = material;}

    public void setType(String type) {this.type = type;}

    public void setWeight(int weight) {this.weight = weight;}

    public void setColor(String color) {this.color = color;}

    public void setStatus(String status) {this.status = status;}

    public String getBrand() {return this.brand;}
    public String getMaterial() {return this.material;}
    public String getType() {return this.type;}
    public int getWeight() {return this.weight;}
    public String getColor() {return this.color;}
    public String getStatus() {return this.status;}

    @Override
    public String toString() {
        return "StockItemObjectInput{" +
                "brand='" + brand + '\'' +
                ", material='" + material + '\'' +
                ", type='" + type + '\'' +
                ", weight=" + weight +
                ", color='" + color + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
