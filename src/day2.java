import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day2 {
    public static void main(String[] args) throws FileNotFoundException {

        enum colors {
            r(1),
            o(2),
            y(3),
            g(4),
            b(5),
            v(6);

            final int value;

            colors(int value) {
                this.value = value;
            }
        }

        //Scanner s = new Scanner(new File("src/test2.txt"));
        Scanner s = new Scanner(new File("src/input2.txt"));

        String instructions = s.nextLine();

        int location = 1;

        int total = 0;

        for (int i = 0; i < instructions.length(); i++) {

            int current = colors.valueOf(String.valueOf(instructions.charAt(i))).value;
            System.out.println("current = " + current);

            int sum = 0;

            if (location == current) {
               sum = 6;
               System.out.println(sum);
               total += sum;
               continue;
            }

            while (location != current) {
                location++;
                sum++;
                if (location >= 7) {
                   location = 1;
                }
            }

            System.out.println(sum);
            total += sum;

        }

        System.out.println(total);

    }
}
