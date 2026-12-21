class Calculation {
    void sum(int a, int b) {
        System.out.println(a + b);
    }

    void sum(double a, double b) {
        System.out.println(a + b);
    }

    void sum(float a, float b) {
        System.out.println(a + b);
    }
}

class CalDemo {
    public static void main(String args[]) {
        Calculation c = new Calculation();
        c.sum(10, 20);          // Calls sum(int, int)
        c.sum(20.5, 30.5);      // Calls sum(double, double)
        c.sum(10.5f, 20.6f);    // Calls sum(float, float) - added 'f' to 20.6
    }
}
