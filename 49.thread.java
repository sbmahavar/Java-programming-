class A extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("From Thread A: i = " + i);
        }
        System.out.println("Exit from A");
    }
}

class B extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("From Thread B: i = " + i);
        }
        System.out.println("Exit from B");
    }
}

class MultiThread {
    public static void main(String args[]) {
        A a = new A();
        B b = new B();
        a.start();
        b.start();
    }
}
