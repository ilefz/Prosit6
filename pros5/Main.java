package main;

import metier.*;

public class Main {
    public static void main(String[] args) {

        System.out.println(" Constructeurs par défaut");
        Aquatic aq = new Aquatic();
        Terrestrial te = new Terrestrial();
        Dolphin dof = new Dolphin();
        Penguin pen = new Penguin();

        System.out.println(aq);
        System.out.println(te);
        System.out.println(dof);
        System.out.println(pen);

    
        System.out.println("Constructeurs paramétrés ");
        Aquatic aq2 = new Aquatic("Poisson", "Aquatique", 2, "océan");
        Terrestrial te2 = new Terrestrial("Lion", "mammifere", 5, 4);
        Dolphin dof2 = new Dolphin("Flipper", "Cétacé", 8, "mer", 25.6f);
        Penguin pen2 = new Penguin("Pingo", "Oiseau", 3, "bassin", 12.5f);

        System.out.println(aq2);
        System.out.println(te2);
        System.out.println(dof2);
        System.out.println(pen2);

        System.out.println("Test  swim()");
        aq2.swim();
        dof2.swim();
        pen2.swim(); 
        public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        Dolphin d1 = new Dolphin("Flipper", 4, "Mer", 20);
        Dolphin d2 = new Dolphin("Blue", 3, "Océan", 25);
        Penguin p1 = new Penguin("Pingu", 2, "Antarctique", 30);
        Penguin p2 = new Penguin("Pingo", 5, "Antarctique", 50);

        zoo.addAquaticAnimal(d1);
        zoo.addAquaticAnimal(d2);
        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(p2);

        zoo.makeAquaticSwim();
        System.out.println("profondeur max pingouins : " + zoo.getMaxPenguinDepth());
        zoo.afficherNombreParType();

        System.out.println("d1 et d2 identiques " + d1.equals(d2));
    }
}



    }
}
