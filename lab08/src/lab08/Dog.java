package lab08;


public class Dog extends Animal {
    private static int population = 0;
    public Dog(String name){
        super(name);
        population++;
        System.out.println("Goi lop Dog");
    }

    @Override
    public void makeASound() {
        System.out.println("Gau gau");
    }
    
    public static int getPopulation(){
        return population;
    }
    
    @Override
    public Animal giveBirth() {
        String babyName = name + "'s baby";
        return new Dog(babyName);
    }

    @Override
    public void finalize() {
        population--;
        Animal.population--;
    }
}
