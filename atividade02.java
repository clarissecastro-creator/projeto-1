void main() {

    import java.util.Scanner;

    public class ConversaoTemperatura {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = entrada.nextDouble();

            // Conversões
            double fahrenheit = (celsius * 9 / 5) + 32;
            double kelvin = celsius + 273.15;

            // Exibição dos resultados
            System.out.println("\nTemperatura em Celsius: " + celsius + " °C");
            System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
            System.out.println("Temperatura em Kelvin: " + kelvin + " K");

            entrada.close();
        }
    }
