import java.io.*;

class RandomIO {
    public static void main(String args[]) {
        RandomAccessFile file = null;
        try {
            file = new RandomAccessFile("Test.txt", "rw");

            // Writing data to the file
            file.writeChar('x');       // Takes 2 bytes (index 0, 1)
            file.writeInt(555);        // Takes 4 bytes (index 2, 3, 4, 5)
            file.writeDouble(3.1412);  // Takes 8 bytes (index 6 to 13)

            // Move pointer to the beginning (index 0) and read all values
            file.seek(0);
            System.out.println(file.readChar());
            System.out.println(file.readInt());
            System.out.println(file.readDouble());

            // Move pointer to index 2 (where the integer 555 starts)
            file.seek(2);
            System.out.println(file.readInt());

            file.close();
        } catch (IOException e) {
            System.out.println("Exception: " + e);
        }
    }
}
