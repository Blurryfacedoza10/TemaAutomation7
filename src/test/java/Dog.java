public class Dog {

    String name;
    int age;


    public void bark() {
        System.out.println("Câinele " + name + " latră");
    }

    public int getAgeInHumanYears() {
        return age * 7;
    }


    public static void main(String[] args) {
        Dog caine1 = new Dog();
        caine1.name = "Rex";
        caine1.age = 3;
        Dog caine2 = new Dog();
        caine2.name = "Max";
        caine2.age = 5;
        caine1.bark();
        System.out.println(caine1.name + " are " + caine1.getAgeInHumanYears() + " ani umani.");
        caine2.bark();
        System.out.println(caine2.name + " are " + caine2.getAgeInHumanYears() + " ani umani.");
    }
}