public class App {
    public static void main(String[] args) throws Exception {

        Tesla tesla1 = new Tesla();
        tesla1.riteni = 4;
        tesla1.color = "sarkans";
        tesla1.model = "Model S";
        tesla1.batteryCapacity = 300.0;

        System.out.println("Tesla 1: " + tesla1.model + ", " + tesla1.color + ", " + tesla1.riteni + " riteni, " + tesla1.batteryCapacity + " kWh");
        tesla1.bremze();
        String ga = tesla1.gaze("baigi", 100);
        System.out.println(ga);

        Tesla tesla2 = new Tesla("zilizaļš");
        tesla2.riteni = 3;

        tesla2.color = "melns";
        tesla2.model = "Model Binomobilis";
        tesla2.batteryCapacity = 50.5;

        System.out.println("Tesla 2: " + tesla2.model + ", " + tesla2.color + ", " + tesla2.riteni + " riteni, " + tesla2.batteryCapacity + " kWh");
        tesla2.bremze();
        System.out.println(tesla2.gaze("jeļi jeļi", 15));

        Tesla tesla3 = new Tesla(4, "balts", "Model X", 150.0);
        System.out.println("Tesla 3: " + tesla3.model + ", " + tesla3.color + ", " + tesla3.riteni + " riteni, " + tesla3.batteryCapacity + " kWh");
        tesla3.bremze();
        System.out.println(tesla3.gaze("ātri", 80));

    }
}
