import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class day1 {



    public static void main(String[] args) throws FileNotFoundException {

        //Scanner s = new Scanner(new File("src/text.txt"));
        Scanner s = new Scanner(new File("src/input.txt"));

        HashMap<String, Integer> map = new HashMap<>();

        while (s.hasNext()) {
            String current = s.nextLine();

            map.putIfAbsent(current, 0);
            map.put(current, map.get(current) + 1);

        }

        s.close();

        System.out.println(map.toString());

        ArrayList<String> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> map.get(a).compareTo(map.get(b)));

        System.out.println(Integer.parseInt(list.get(0)) * Integer.parseInt(list.get(1)) * Integer.parseInt(list.get(2)));





    }


}
