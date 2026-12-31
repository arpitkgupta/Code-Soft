import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;

public class CurrencyConverter {

    private static final String API_URL = "https://open.er-api.com/v6/latest/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CURRENCY CONVERTER ===");

        // Step 1: Get Base Currency
        String baseCurrency = getCurrencyInput(scanner, "Enter base currency code (e.g., USD, EUR, JPY): ");

        // Step 2: Get Target Currency
        String targetCurrency = getCurrencyInput(scanner, "Enter target currency code (e.g., USD, EUR, JPY): ");

        // Step 3: Get Amount to Convert
        double amount = getAmountInput(scanner, "Enter amount to convert: ");

        // Step 4: Fetch Exchange Rate
        double rate = fetchExchangeRate(baseCurrency, targetCurrency);
        if (rate == -1) {
            System.out.println("Failed to fetch exchange rate. Please check your internet connection or currency codes.");
            scanner.close();
            return;
        }

        // Step 5: Convert Amount
        double convertedAmount = amount * rate;

        // Step 6: Display Result
        System.out.printf("\n%.2f %s = %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);

        scanner.close();
    }

    private static String getCurrencyInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.matches("[A-Z]{3}")) {
                return input;
            } else {
                System.out.println("Invalid currency code. Please enter a 3-letter ISO code (e.g., USD).");
            }
        }
    }

    private static double getAmountInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                if (amount > 0 && Double.isFinite(amount)) {
                    return amount;
                } else {
                    System.out.println("Amount must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid positive number.");
            }
        }
    }

    private static double fetchExchangeRate(String base, String target) {
        try {
            HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
            HttpRequest request = HttpRequest.newBuilder(URI.create(API_URL + base)).timeout(Duration.ofSeconds(10)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                return -1;
            }

            // Find the rate in the JSON by hand, so no library is needed
            String json = response.body();
            int startIndex = json.indexOf("\"" + target + "\":");
            if (startIndex == -1) {
                return -1;
            }

            startIndex += target.length() + 3; // skip `"XXX":`
            int endIndex = json.indexOf(',', startIndex);
            if (endIndex == -1) {
                endIndex = json.indexOf('}', startIndex);
            }

            String rateStr = json.substring(startIndex, endIndex).trim();
            return Double.parseDouble(rateStr);

        } catch (Exception e) {
            return -1;
        }
    }
}
