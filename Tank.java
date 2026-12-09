public class Tank {
    private String tankName;
    private Fish[] residents;

    public Tank(String tankName, Fish[] residents) {
        this.tankName = tankName;
        this.residents = residents;
    }

    public String getTankName() {
        return tankName;
    }

    public Fish[] getResidents() {
        return residents;
    }

    public void setTankName(String tankName) {
        this.tankName = tankName;
    }

    public void setResidents(Fish[] residents) {
        this.residents = residents;
    }

    // REQ 14
    public Fish findByName(String name) {
        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != (null) && residents[i].getName().equals(name)) {
                return residents[i];
            }
        }
        return null;
    }

    // REQ 15
    public int countSpecies(String species) {
        int count = 0;

        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != (null) && residents[i].getSpecies().equals(species)) {
                count++;
            }
        }

        return count;
    }

    // REQ 16
    public String toString() {
        String result = "";
        boolean first = true;

        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != null && i != residents.length - 1) {
                if (!first) {
                    result += ", ";
                }
                result += residents[i].getName();
                first = false;
            }
        }

        return tankName + " " + "[" + result + "]";
    }

    // Stretch
    public Fish[] ofSpecies(String species) {
        Fish[] matches = new Fish[countSpecies(species)];
        int index = 0;

        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != null && residents[i].getSpecies().equals(species)) {
                matches[index] = residents[i];
                index++;
            }
        }
        return matches;
    }
}