public class Temperature {
    double celsius;
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    public double toKelvin() {
        return celsius + 273.15;
    }

    public static void main(String[] args) {

        Temperature temp = new Temperature();
        temp.celsius = 25.0;
        System.out.println("Temperatura de " + temp.celsius + " grade Celsius este egală cu:");
        System.out.println("-> " + temp.toFahrenheit() + " grade Fahrenheit");
        System.out.println("-> " + temp.toKelvin() + " grade Kelvin");
    }
}