public class Fish {
    private String name;
    private String species;
    private int[] feedings;

    public Fish(String name, String species) {
        this.name = name;
        this.species = species;
        this.feedings = new int[7];
    }

    // REQ 04
    public Fish(String name) {
        this(name, "Unknown");
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int[] getFeedings() {
        return feedings;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setFeedings(int[] feedings) {
        this.feedings = feedings;
    }

    // REQ 05
    public void feed(int day, int grams) {
        feedings[day] += grams;
    }

    // REQ 06
    public int totalFed() {
        int total = 0;

        for (int i = 0; i < feedings.length; i++) {
            total += feedings[i];
        }

        return total;
    }

    // REQ 07
    public int busiestDay() { // FIX
        int busiest = 0;
        for (int i = 1; i < feedings.length; i++) {
            if (feedings[i] > feedings[busiest]) {
                busiest = i;
            }
        }
        return busiest;
    }

    // REQ 08
    public int[] copyFeedings() {
        int[] copy = new int[7];
        for (int i = 0; i < feedings.length; i++) {
            copy[i] = feedings[i];
        }
        return copy;
    }

    // REQ 09
    public Integer lastFeeding() {
        Integer highest = null;

        for (int i = 0; i < feedings.length; i++) {
            if (feedings[i] > 0) {
                highest = feedings[i];
            }
        }

        return highest;
    }

    // REQ 10
    public String toString() {
        return name + " (" + species + ")";
    }

    // REQ 11
    public boolean equals(Fish other) {
        return other != null && name.equals(other.name) && species.equals(other.species);
    }
}