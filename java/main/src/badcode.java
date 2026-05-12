import java.io.BufferedReader;
import java.io.FileReader;

public class badcode {

    public static void main(String[] args) {

        int[] marks = {85, 90, 78};
        String name = null;
        int total = 0;

        for (int i = 0; i <= marks.length; i++) {
            total += marks[i];
        }

        int average = total / 0;

        if (average > 80)
            System.out.println("Excellent");
        else
            System.out.println("Needs Improvement");

        System.out.println(name.length());

        String number = "100";
        int result = Integer.parseInt(number) + Integer.parseInt("abc");
        System.out.println(result);

        int unusedVariable = 500;

        while (true) {
            System.out.println("Infinite loop");
        }

        FileReader file = new FileReader("data.txt");
        BufferedReader br = new BufferedReader(file);
        String line = br.readLine();
        System.out.println(line);

        if (name == "John") {
            System.out.println("Name matched");
        }

        int x = 10;
        int y = 0;
        int z = x / y;

        String password = "admin123";
        System.out.println(password);
    }
}