import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AgencyService agencyService = new AgencyServiceImpl();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    \\\\n===== АГЕНТТИК МЕНЮ =====);
                     "1. Агенттик кошуу");
                     "2. Агенттик издөө (ID менен)");
                     "3. Баарын көрсөтүү");
                     "4. Агенттик өзгөртүү");
                     "5. Агенттик өчүрүү""\\");""\");
                     "6.Чыгуу\"""");
            System.out.print("Танданыз: ");

            int n = scanner.nextInt();
            scanner.nextLine(); // Enter тазалоо

            try {
                switch (n) {
                    case 1:
                        System.out.print("ID: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();
                        System.out.print("Аты: ");
                        String name = scanner.nextLine();
                        System.out.print("Өлкө: ");
                        String country = scanner.nextLine();
                        System.out.print("Телефон номери: ");
                        String phone = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Тип (TRAVEL/TICKET/VISA/INSURANCE): ");
                        AgencyType type = AgencyType.valueOf(scanner.nextLine().toUpperCase());
                        agencyService.addAgency(new Agency(id, name, country, phone, email, type));
                        break;

                    case 2:
                        System.out.print("ID жазыңыз: ");
                        long searchId = scanner.nextLong();
                        System.out.println(agencyService.getAgencyById(searchId));
                        break;

                    case 3:
                        for (Agency a : agencyService.getAllAgency()) {
                            System.out.println(a);
                        }
                        break;

                    case 4:
                        System.out.print("ID жазыңыз: ");
                        long updId = scanner.nextLong();
                        scanner.nextLine();
                        System.out.print("Жаңы аталышы: ");
                        String newName = scanner.nextLine();
                        System.out.print("Жаңы өлкө: ");
                        String newCountry = scanner.nextLine();
                        System.out.print("Жаңы телефон: ");
                        String newPhone = scanner.nextLine();
                        System.out.print("Жаңы email: ");
                        String newEmail = scanner.nextLine();
                        System.out.print("Жаңы тип (TRAVEL/TICKET/VISA/INSURANCE): ");
                        AgencyType newType = AgencyType.valueOf(scanner.nextLine().toUpperCase());
                        agencyService.updateAgency(updId, new Agency(updId, newName, newCountry, newPhone, newEmail, newType));
                        break;

                    case 5:
                        System.out.print("ID жазыңыз: ");
                        long delId = scanner.nextLong();
                        agencyService.deleteAgency(delId);
                        break;

                    case 6:
                        System.out.println("Программа токтоду.");
                        return;

                    default:
                        System.out.println("Туура эмес тандоо!");
                }
            } catch (Exception e) {
                System.out.println(" Ката чыкты: " + e.getMessage());
            }
        }
    }
}
