import java.util.Scanner;
public class DroneSimulator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ударные дроны: \n1.Герань.\n2.Шахед.\n3.Ланцет");
        System.out.print("Выберите: ");
        String choiceDrone = scan.nextLine();
        System.out.println("Вы выбрали: " + choiceDrone + " Дрон готов к запуску!🚀 \n");

        switch (choiceDrone) {
            case "Герань":
                System.out.println("🗺️Выберите по каким пунктам врага будете бить: \n1.Логистика.\n2.Дислокации\n3.Склады БК ");
                System.out.print("Выберите: ");
                int choiceplace = scan.nextInt();
                System.out.println("Отлично! нажмите кнопку <пуск🚀>");
                System.out.print("Нажать: ");
                String start = scan.nextLine();
                start = scan.nextLine();

                if (start.equals("пуск")) {
                    System.out.println("До запуска: \n--3--\n--2--\n--1--\nЗапуск!!!");
                    break;
                }

            case "Шахед":
                System.out.println("🗺️Выберите по каким пунктам врага будете бить: \n1.Порт.\n2.Суда.\n3.Танкер");
                System.out.print("Выберите: ");
                int choiceplace2 = scan.nextInt();
                System.out.println("Отлично! нажмите кнопку <пуск🚀>");
                System.out.print("Нажать: ");
                String start2 = scan.nextLine();
                start2 = scan.nextLine();

                if (start2.equals("пуск")) {
                    System.out.println("До запуска: \n--3--\n--2--\n--1--\nЗапуск!!!");
                    break;
                }

            case "Ланцет":
                System.out.println("🗺️Выберите по каким пунктам врага будете бить: \n1.Завод дронов.\n2.Нефти.\n3.Электростанциям");
                System.out.print("Выберите: ");
                int choiceplace3 = scan.nextInt();
                System.out.println("\nОтлично! нажмите кнопку <пуск🚀> ");
                System.out.print("Нажать: ");
                String start3 = scan.nextLine();
                start3 = scan.nextLine();

                if (start3.equals("пуск")) {
                    System.out.println("До запуска: \n--3--\n--2--\n--1--\nЗапуск!!!");
                    break;
                }

            default:
                System.out.println("Вы ввели что то не то!");
        }
    }
}