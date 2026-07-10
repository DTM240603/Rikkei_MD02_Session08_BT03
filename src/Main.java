import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tỷ giá hiện hành (VND/USD): ");
        double inputRate = Double.parseDouble(scanner.nextLine());
        CurrencyConverter.setRate(inputRate);

        System.out.println("Tỷ giá hiện tại: " + CurrencyConverter.getRate());

        System.out.print("Nhập số tiền VND cần đổi: ");
        long vnd = Long.parseLong(scanner.nextLine());

        double usd = CurrencyConverter.toUSD(vnd);
        System.out.println("Số tiền quy đổi: " + CurrencyConverter.formatUSD(usd));

        scanner.close();
    }
}
