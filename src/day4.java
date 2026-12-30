import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day4 {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner s = new Scanner(new File("src/input4.txt"));

        int ans = 0;

        while (s.hasNext()) {

            String barcode = s.nextLine();

            for (int i = 1; i <= barcode.length(); i++) {

                String pattern = barcode.substring(0, i);
                boolean working = true;

                for (int k = 0; k < barcode.length(); k++) {

                    String current = String.valueOf(barcode.charAt(k));

                    int index = (k % pattern.length());
                    String currentP = String.valueOf(pattern.charAt(index));

                    //check four cases for when we compare the current pattern with the barcode
                    if (current.equals("?") && currentP.equals("?")) {
                        continue;
                    }
                    else if (!current.equals("?") && currentP.equals("?")) {
                        pattern = pattern.substring(0, index) + current.charAt(0) + pattern.substring(index + 1);
                    }
                    else if (current.equals("?") && !currentP.equals("?")) {
                        continue;
                    }
                    else if (!current.equals(currentP)) {
                        working = false;
                        break;
                    }

                }

                if (working) {
                   System.out.println("mix size is: " + i + " and pattern is: " + pattern);
                   ans += i;
                   break;
                }

            }

        }
        System.out.println(ans);


    }
}
