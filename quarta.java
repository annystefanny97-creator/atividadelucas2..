import java.util.Scanner;

public class quarta {

public static void main(String[] args) {

Scanner entry = new Scanner(System.in);

        String conf;

        int num = 0;
        System.out.println("Telefonou para a vitima ?");
        conf = entry.nextLine();

        if (conf.equals("Sim")) {

            num += 3;

        }

        System.out.println("Esteve no local?");
        conf = entry.nextLine();

        if (conf.equals("Sim")) {

        }

        System.out.println("Mora perto?: ");

conf = entry.nextLine();

        if (conf.equals("Sim")) {

            num++;

        }

        System.out.println("Devia para a vitima?: ");

        conf = entry.nextLine();

        if (conf.equals("Sim")) {

            num += 3;

        }

        System.out.println("Já trabalhou pra ela?: ");

        conf = entry.nextLine();

        if (conf.equals("Sim")) {

        }
        if (num >= 5) {

            System.out.println("Você é culpado");

        } else if (num == 3 || num == 4) {

            System.out.println("Você é suspeito");

        } else {

            System.out.println("Você é inocente");

        }

        System.out.println("For vista nas proximidades?: ");

        conf = entry.nextLine();

        if (conf.equals("Sim")) {

            num++;

        }   

        System.out.println("Possui algum objeto dela?: ");

        conf = entry.nextLine();

        if (conf.equals("Sim")) {

            num++;

        }

        System.out.println("Tentou fugir após o crime?: ");

        conf = entry.nextLine();

if (conf.equals("Sim")) {

            num += 3;

        }

        System.out.println("Já trabalhou pra ela?: ");

        conf = entry.nextLine();
        if (conf.equals("Sim")) {

            num++;

        }

        if (num == 2) {

            System.out.println("Suspeito.");

        } else if (num <= 4) {

            System.out.println("Cumplice");

        } else if (num >= 5) {

            System.out.println("Assassino");

        } else {

            System.out.println("Inocente");

        }

if (num == 2){

    System.out.println("Suspeito.");

} else if (num <= 4) {

    System.out.println("Cumplice");

} else if (num >= 5) {

    System.out.println("Assassino");

} else {

    System.out.println("Inocente");

    entry.close();

}
    }
}