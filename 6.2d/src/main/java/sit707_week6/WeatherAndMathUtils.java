package sit707_week6;

public class WeatherAndMathUtils {

    public static final double DANGEROUS_WINDSPEED = 70.0;
    public static final double DANGEROUS_RAINFALL = 6.0;
    public static final double CONCERNING_WINDSPEED = 45.0;
    public static final double CONCERNING_RAINFALL = 4.0;

    /**
     * Gives weather advice based on wind speed and rainfall.
     *
     * @param windSpeed wind speed value
     * @param precipitation rainfall value
     * @return CANCEL, WARN, or ALL CLEAR
     */
    public static String weatherAdvice(double windSpeed, double precipitation) {

        if (windSpeed < 0 || precipitation < 0) {
            throw new IllegalArgumentException("Wind speed and precipitation cannot be negative.");
        }

        if (windSpeed > DANGEROUS_WINDSPEED || precipitation > DANGEROUS_RAINFALL
                || (windSpeed > CONCERNING_WINDSPEED && precipitation > CONCERNING_RAINFALL)) {
            return "CANCEL";
        }

        if (windSpeed > CONCERNING_WINDSPEED || precipitation > CONCERNING_RAINFALL) {
            return "WARN";
        }

        return "ALL CLEAR";
    }

    /**
     * Checks whether a number is even.
     *
     * @param a integer value
     * @return true if even, otherwise false
     */
    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    /**
     * Checks whether a number is prime.
     *
     * @param n integer value
     * @return true if prime, otherwise false
     */
    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        if (n == 2) {
            return true;
        }

        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}