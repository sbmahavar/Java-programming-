class PrintStr {
    static void print(String s1, String s2) {
        System.out.print(s1 + " ");
        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println(s2);
    }
}

class StrThread implements Runnable {
    Thread t;
    String s1, s2;

    StrThread(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        t = new Thread(this, "My Thread");
        t.start();
    }

    public void run() {
        PrintStr.print(s1, s2);
    }
}

class NonSynchronized {
    public static void main(String args[]) {
        System.out.println("Non Synchronized Ex");
        new StrThread("1", "One");
        new StrThread("2", "Two");
        new StrThread("3", "Three");
    }
}
