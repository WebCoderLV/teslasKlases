public class Tesla {

    int riteni;
    String color;
    String model;
    double batteryCapacity;

    public Tesla() {
    }

    public Tesla(String color) {
        this.color = color;
    }

    public Tesla(int riteni, String color, String model, double batteryCapacity) {
        this.riteni = riteni;
        this.color = color;
        this.model = model;
        this.batteryCapacity = batteryCapacity;
    }

    public String gaze(String uzraviens, int speed) {
        return "Tesla sāk uzņemt ātrumu " + uzraviens + "!" + " Ar ātrumu: " + speed * 2 + " km/h.";
    }

    public void bremze() {
        System.out.println("Tesla bremzē!");
    }

}
