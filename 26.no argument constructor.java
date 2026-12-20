class Box {
    double width, height, depth;

    // No-argument constructor
    Box() {
        width = 10;
        height = 10;
        depth = 10;
    }

    double volume() {
        return width * height * depth;
    }
}

class BoxDemo {
    public static void main(String args[]) {
        double vol;

        // Creating two Box objects using the no-argument constructor
        Box mybox1 = new Box();
        Box mybox2 = new Box();

        // Get volume of first box
        vol = mybox1.volume();
        System.out.println("Volume is :- " + vol);

        // Get volume of second box
        vol = mybox2.volume();
        System.out.println("Volume is :- " + vol);
    }
}
