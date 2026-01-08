package lab08;

public abstract class Animal {
    protected String name;
    protected static int population = 0;
    
    public Animal(){}
    
    public Animal(String name){
        population++;
        this.name = name;
    }
    
    public abstract void makeASound();
    public void introduce(){
        makeASound();
        System.out.println("Toi ten la " + this.name);
    }
    
    public static int getPopulation(){
        return population;
    }
    
    public abstract Animal giveBirth();
    
    public abstract void finalize();
}
