package metier;

public class Animal {
    protected String nom;
    protected String famille;
    protected int age;
    Aquatic[] aquatics = new Aquatic[10]; 
    int nb=0;

    public Animal() {}

    public Animal(String nom, String famille, int age) {
        this.nom = nom;
        this.famille = famille;
        setAge(age);
    }

    public void setAge(int age) {
        this.age = age < 0 ? 0 : age;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom +
                " famille='" + famille +
                ", age=" + age ;
    }




    public void addAquaticAnima(Aquatic aquatic){
        if (nb<10){
            aquatics[nb]=aquatic;
            nb++;
        }

    }
}
