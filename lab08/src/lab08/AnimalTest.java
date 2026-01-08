package lab08;

public class AnimalTest {
    public static void main(String[] args) {
        Animal cat = new Cat("Tom");
        Animal dog = new Dog("Peter");
        Animal cow = new Cow("Bo sua");
        
        cat.introduce();
        dog.introduce();
        cow.introduce();
        
        System.out.println("So luong meo: " + Cat.getPopulation());
        System.out.println("So luong cho: " + Dog.getPopulation());
        System.out.println("So luong bo: " + Cow.getPopulation());
        System.out.println("So luong dong vat: " + Animal.getPopulation());
        
        Animal meoCon = cat.giveBirth();
        meoCon.introduce();
        System.out.println("So luong meo: " + Cat.getPopulation());
        System.out.println("So luong cho: " + Dog.getPopulation());
        System.out.println("So luong bo: " + Cow.getPopulation());
        System.out.println("So luong dong vat: " + Animal.getPopulation());
        
        cat.finalize();
        dog.finalize();
        System.out.println("So luong meo: " + Cat.getPopulation());
        System.out.println("So luong cho: " + Dog.getPopulation());
        System.out.println("So luong bo: " + Cow.getPopulation());
        System.out.println("So luong dong vat: " + Animal.getPopulation());
    }
}
