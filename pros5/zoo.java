public class Zoo {
    Aquatic[] aquaticAnimals;
    int nbAquatic;

    public Zoo() {
        aquaticAnimals = new Aquatic[10];
        nbAquatic = 0;
    }

    public void addAquaticAnimal(Aquatic a) {
        if (nbAquatic < 10) {
            aquaticAnimals[nbAquatic] = a;
            nbAquatic++;
        }
    }

    public void makeAquaticSwim() {
        for (int i = 0; i < nbAquatic; i++) {
            aquaticAnimals[i].swim();
        }
    }

    public double getMaxPenguinDepth() {
        double max = 0;
        for (int i = 0; i < nbAquatic; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getDivingDepth() > max) max = p.getDivingDepth();
            }
        }
        return max;
    }

    public void afficherNombreParType() {
        int nbD = 0, nbP = 0;
        for (int i = 0; i < nbAquatic; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) nbD++;
            else if (aquaticAnimals[i] instanceof Penguin) nbP++;
        }
        System.out.println("Nombre de dauphins : " + nbD);
        System.out.println("Nombre de pingouins : " + nbP);
    }
}
