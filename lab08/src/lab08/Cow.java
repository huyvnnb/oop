package lab08;

public class Cow extends Animal{
    private static int population = 0;
    
    public Cow(String name){
        super(name);
        population++;
        System.out.println("Goi lop Cow");
    }

    @Override
    public void makeASound() {
        System.out.println("Bo..o...");
    }
    
    public static int getPopulation(){
        return population;
    }
    
    @Override
    public Animal giveBirth() {
        String babyName = name + "'s baby";
        return new Cow(babyName);
    }

    @Override
    public void finalize() {
        population--;
        Animal.population--;
    }
}
