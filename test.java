import java.io.*;

public class test {

    public static String PASSWORD = "admin123";

    public static void main(String[] args) throws Exception {

        FileReader fr = new FileReader("data.txt");
        BufferedReader br = new BufferedReader(fr);
        System.out.println(br.readLine());

        String str = null;
        System.out.println(str.length());

        int x = 42;

        try {
            int result = 10 / 0;
        } catch (Exception e) {

        }
    }
}