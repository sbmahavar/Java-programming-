import java.io.*;

public class BufferedDemo {
    public static void main(String args[]) {
        try {
            // Writing to the file
            FileWriter writer = new FileWriter("D:\\testout.txt");
            BufferedWriter buffer = new BufferedWriter(writer);
            buffer.write("Welcome to world of Java.");
            buffer.close();

            // Reading from the file
            FileReader fr = new FileReader("D:\\testout.txt");
            BufferedReader br = new BufferedReader(fr);
            
            String ln = null;
            while ((ln = br.readLine()) != null) {
                System.out.println(ln);
            }
            br.close();
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
