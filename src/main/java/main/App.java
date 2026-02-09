import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Anna tehtaalle nimi:");
        String factoryName = sc.nextLine();
        
        Factory factory = new Factory(factoryName);

        while (true) {
            System.out.println("1) Lisää kone");
            System.out.println("2) Listaa kaikki koneet");
            System.out.println("0) Lopeta ohjelma");

            String input = sc.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                choice = -1;
            }

            if (choice == 0) {
                System.out.println("Kiitos ohjelman käytöstä.");
                break;
            } else if (choice == 1) {
                System.out.println("Anna koneen tyyppi:");
                String type = sc.nextLine();

                System.out.println("Anna koneen malli:");
                String model = sc.nextLine();

                System.out.println("Anna työntekijän nimi:");
                String wName = sc.nextLine();

                System.out.println("Anna työntekijän ammattinimike:");
                String wRole = sc.nextLine();

                Worker newWorker = new Worker(wName, wRole);
                Machine newMachine = new Machine(type, model, newWorker);
                
                factory.addMachine(newMachine);
                System.out.println("Kone lisätty!");

            } else if (choice == 2) {
                System.out.println("Tehtaasta " + factory.getName() + " löytyy seuraavat koneet:");
                
                ArrayList<Machine> machines = factory.getMachines();
                
                for (Machine machine : machines) {
                    System.out.println(machine.getMachineDetails());
                    System.out.println();
                }
            }
        }
        sc.close();
    }
}