DataInputStream din = null;
try {
    FileInputStream fin = new FileInputStream("New.Dat");
    din = new DataInputStream(fin);
    while (true) {
        int theNumber = din.readInt();
        System.out.println(theNumber);
    }
} catch (EOFException ex) {
    din.close();
} catch (EOFException ex) { // <-- Error: Duplicate catch block
    System.out.println(ex);
}
