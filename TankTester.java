public class TankTester {

    public static void main(String[] args) {
        Fish coral = new Fish("Coral", "Clownfish");
        Fish finn = new Fish("Finn", "Blue Tang");
        Fish pip = new Fish("Pip", "Clownfish");
        Tank tank = new Tank("Reef Room", new Fish[] { coral, null, finn, pip });

        // TEST 02
        System.out.println("isSafeTemp(25.5): "
                + WaterUtils.isSafeTemp(25.5));

        // TEST 03
        System.out.println("isSafeTemp(\"23.5\"): "
                + WaterUtils.isSafeTemp("23.5"));

        // TEST 04
        Fish mystery = new Fish("Dot");
        System.out.println("mystery.getSpecies(): "
                + mystery.getSpecies());

        // TEST 05
        coral.feed(1, 15);
        coral.feed(3, 20);
        coral.feed(3, 5);
        System.out.println("coral.getFeedings()[3]: "
                + coral.getFeedings()[3]);

        // TEST 06
        System.out.println("coral.totalFed(): "
                + coral.totalFed());

        // TEST 07
        System.out.println("coral.busiestDay(): "
                + coral.busiestDay());

        // TEST 08
        int[] copy = coral.copyFeedings();
        copy[1] = 99;
        System.out.println("coral.getFeedings()[1] after changing the copy: "
                + coral.getFeedings()[1]);

        // TEST 09
        System.out.println("coral.lastFeeding(): "
                + coral.lastFeeding());
        System.out.println("finn.lastFeeding(): "
                + finn.lastFeeding());

        // TEST 10
        System.out.println("coral: " + coral);

        // TEST 11
        System.out.println("coral.equals(pip): "
                + coral.equals(pip));

        // TEST 12
        RareFish sunny = new RareFish("Sunny", "Mandarin Dragonet", "Fiji");
        System.out.println("sunny.getOrigin(): "
                + sunny.getOrigin());

        // TEST 13
        System.out.println("sunny: " + sunny);

        // TEST 14
        System.out.println("tank.findByName(\"Pip\"): " + tank.findByName("Pip"));

        // TEST 15
        System.out.println("tank.countSpecies(\"Clownfish\"): "
                + tank.countSpecies("Clownfish"));

        // TEST 16
        System.out.println("tank: " + tank);
    }
}