package estruturacondicional;

import java.util.Scanner;

public class EstruturasCondicionais {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite dois numeros inteiros");

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        if(x > y) {

                System.out.println("O maior número é:");
                System.out.println(x);
        }

        else if(x < y) {

            System.out.println("O maior número é:");
            System.out.println(y);

        }

        else if(x == y) {

            System.out.println("Os números são iguais!");

        }
    }

}
