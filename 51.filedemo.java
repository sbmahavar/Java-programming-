import java.io.*;

public class FileDemo {
    public static void main(String[] args) {
        try {
            File file = new File("d:\\java-ex\\test.txt");
            if (file.isFile()) {
                System.out.println("File Exists");
            } else {
                System.out.println("File not exists !!!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
