package lab08;

public class Cat extends Animal{
    private static int population = 0;
    
    public Cat(String name) {
        super(name);
        population++;
        System.out.println("Goi lop Cat");
    }

    @Override
    public void makeASound() {
        System.out.println("Meo meo");
    }
    
    public static int getPopulation(){
        return population;
    }

    @Override
    public Animal giveBirth() {
        String babyName = name + "'s baby";
        return new Cat(babyName);
    }

    @Override
    public void finalize() {
        population--;
        Animal.population--;
    }
    
    
    
}
