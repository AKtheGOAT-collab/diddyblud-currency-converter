import java.util.Scanner;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.io.IOException;

public class CurrencyExchange {
    public static void main(String[] args) {
        double YenRate = 0.0;
        double PesosRate = 0.0;
        double EurosRate = 0.0;
        double RupeesRate = 0.0;

        //61c8a8b43ca6a2e4ad77fb70 is API key//
        //If key changes replace it in the URL string below//
        String urlString = "https://v6.exchangerate-api.com/v6/61c8a8b43ca6a2e4ad77fb70/latest/USD"; 
        
        try {
            // Sends request to the URL and creates connection
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            
            // Checks if connection went thru
            if (connection.getResponseCode() == 200) {
                // Makes response string
                StringBuilder connectionString = new StringBuilder();
                Scanner scannerforapi = new Scanner(url.openStream());
                // Scanner processes API response
                while (scannerforapi.hasNext()) {
                    connectionString.append(scannerforapi.nextLine());
                }
                scannerforapi.close();

                JSONObject currencydata = new JSONObject(connectionString.toString());
                JSONObject currencyrates = currencydata.getJSONObject("conversion_rates");
                
                YenRate = currencyrates.getDouble("JPY"); 
                PesosRate = currencyrates.getDouble("MXN"); 
                EurosRate = currencyrates.getDouble("EUR"); 
                RupeesRate = currencyrates.getDouble("INR"); 
            } else {
                throw new IOException("HTTP error code: " + connection.getResponseCode());
            }
        } catch (IOException e) {
            System.out.println("Error connecting to API to get current rates" + e.getMessage());
            
           //If API doesnt respond, it will go back to these values//
            YenRate = 157.42; 
            PesosRate = 18.0; 
            EurosRate = 0.85; 
            RupeesRate = 89.55; 
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Are you converting from USD, or to USD?");
        System.out.println("Type Y for converting from USD, and N for converting to USD");

        String answer = scanner.nextLine().toLowerCase();

        if (answer.equals("y")) {
            System.out.println("Enter your amount in USD:");
            float usdAmount = scanner.nextFloat();
            scanner.nextLine(); // Clear buffer//

            System.out.println("What currency do you want to convert to?");
            System.out.println("(Yen, Pesos, Euros, or Rupees)");
            String conversionCurrency = scanner.nextLine().toLowerCase();

            switch (conversionCurrency) {
                case "yen":
                    System.out.println("If you have $" + usdAmount + ", you have " + (usdAmount * YenRate) + " Yen.");
                    break;
                case "pesos":
                    System.out.println("If you have $" + usdAmount + ", you have " + (usdAmount * PesosRate) + " Pesos.");
                    break;
                case "euros":
                    System.out.println("If you have $" + usdAmount + ", you have " + (usdAmount * EurosRate) + " Euros.");
                    break;
                case "rupees":
                    System.out.println("If you have $" + usdAmount + ", you have " + (usdAmount * RupeesRate) + " Rupees.");
                    break;
                default:
                    System.out.println("That is not a valid option.");
                    break;
            }
        } 
        else if (answer.equals("n")) {
            System.out.println("What currency are you converting?");
            System.out.println("(Yen, Pesos, Euros, or Rupees)");
            String currency = scanner.nextLine().toLowerCase();

            switch (currency) {
                case "yen":
                    System.out.println("Enter your amount in Yen:");
                    float yenAmount = scanner.nextFloat();
                    System.out.println("If you have " + yenAmount + " Yen, you have " + (yenAmount / YenRate) + " USD");
                    break;
                case "pesos":
                    System.out.println("Enter your amount in Pesos:");
                    float pesosAmount = scanner.nextFloat();
                    System.out.println("If you have " + pesosAmount + " Pesos, you have " + (pesosAmount / PesosRate) + " USD");
                    break;
                case "euros":
                    System.out.println("Enter your amount in Euros:");
                    float eurosAmount = scanner.nextFloat();
                    System.out.println("If you have " + eurosAmount + " Euros, you have " + (eurosAmount / EurosRate) + " USD");
                    break;
                case "rupees":
                    System.out.println("Enter your amount in Rupees:");
                    float rupeesAmount = scanner.nextFloat();
                    System.out.println("If you have " + rupeesAmount + " Rupees, you have " + (rupeesAmount / RupeesRate) + " USD");
                    break;
                default:
                    System.out.println("That is not a valid option.");
                    break;
            }
        }

        scanner.close();
        System.exit(0);
    }
}