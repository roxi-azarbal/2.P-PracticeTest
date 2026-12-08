public class WaterUtils {

    // REQ 02
    public static boolean isSafeTemp(double celsius) {
        return celsius >= 24.0 && celsius <= 27.0;
    }

    // REQ 03
    public static boolean isSafeTemp(String reading) {
        return isSafeTemp(Double.parseDouble(reading));
    }
}