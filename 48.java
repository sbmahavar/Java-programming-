import java.io.*;

class Test {
    void method() throws IOException {
        throw new IOException("device error");
    }
}

public class Testthrow {
    public static void main(String args[]) {
        try {
            Test obj = new Test();
            obj.method();
        } catch (Exception e) {
            System.out.println("exception handled" + e);
        }
        System.out.println("normal flow...");
    }
}
