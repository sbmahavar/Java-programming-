import java.io.*;

public class Data_INOUT {
    public static void main(String args[]) throws Exception {
        FileOutputStream f = new FileOutputStream("New_Data");
        DataOutputStream d = new DataOutputStream(f);

        try {
            d.writeInt(10);
            d.writeInt(20);
            d.writeInt(30);
            d.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
