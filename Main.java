import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<String> uniqueCountries = new HashSet<>();


        Map<Address, Integer> costPerAddress = getAddressIntegerMap();

        System.out.println("Сервис доставки товаров");
        System.out.println("Введите 'end' для завершения работы\n");

        int totalCost = 0;
        while (true) {
            System.out.println("Заполнение нового заказа.");
            System.out.print("Введите страну: ");
            String country = scanner.nextLine().trim();
            if (country.equals("end")) {
                break;
            }
            System.out.print("Введите город: ");
            String city = scanner.nextLine().trim();

            System.out.print("Введите вес (кг): ");
            int weight;
            try {
                weight = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат" + "\n");
                continue;
            }
            Address search = new Address(country, city);
            Integer costPerKg = costPerAddress.get(search);
            int result;
            if (costPerKg == null) {
                System.out.println("Доставки по этому адресу нет" + "\n");
                continue;
            } else {
                result = (costPerKg * weight);
                totalCost += result;
                uniqueCountries.add(country);
            }
            System.out.println("Стоимость доставки составит: " + result);
            System.out.println("Общая стоимость всех доставок: " + totalCost);
            System.out.println();
        }
        System.out.println("Работа сервиса завершена. Итоговая сумма: " + totalCost + " руб.");
        System.out.println("Уникальных стран: " + uniqueCountries.size());
        System.out.println("Список уникальных стран: " +
                (uniqueCountries.isEmpty() ? "нет" : String.join(", ", uniqueCountries)));
        scanner.close();
    }

    private static Map<Address, Integer> getAddressIntegerMap() {
        Address moscow = new Address("Россия", "Москва");
        Address spb = new Address("Россия", "Санкт-Петербург");
        Address kazan = new Address("Россия", "Казань");
        Address novosibirsk = new Address("Россия", "Новосибирск");
        Address paris = new Address("Франция", "Париж");
        Address munchen = new Address("Германия", "Мюнхен");
        Address insbruk = new Address("Австрия", "Инсбрук");

        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(moscow, 200);
        costPerAddress.put(spb, 300);
        costPerAddress.put(kazan, 400);
        costPerAddress.put(novosibirsk, 500);
        costPerAddress.put(paris, 600);
        costPerAddress.put(munchen, 700);
        costPerAddress.put(insbruk, 800);
        return costPerAddress;
    }
}
