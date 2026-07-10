public class CurrencyConverter {

    private static double rate = 25000; // tỷ giá mặc định: 1 USD = 25000 VND

    public static void setRate(double r) {
        if (r <= 0) {
            System.out.println("Tỷ giá không hợp lệ, phải lớn hơn 0.");
            return;
        }
        rate = r;
    }

    public static double getRate() {
        return rate;
    }

    public static double toUSD(long vnd) {
        if (vnd < 0) {
            System.out.println("Số tiền VND không hợp lệ.");
            return 0;
        }
        return vnd / rate;
    }

    public static String formatUSD(double usd) {
        return String.format("$%,.2f", usd);
    }
}
