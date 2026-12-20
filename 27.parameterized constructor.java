class Box {
    double width, height, depth;

    // Parameterized Constructor
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    // Method to compute and return volume
    double volume() {
        return width * height * depth; // Fixed typo: 'with' -> 'width'
    }
}

class BoxDemo { // Class names cannot contain spaces
    public static void main(String args[]) {
        double vol;

        // Creating objects and passing values to the parameterized constructor
        Box mybox1 = new Box(10, 20, 15);
        Box mybox2 = new Box(3, 5, 7);

        // Getting volume of first box
        vol = mybox1.volume();
        System.out.println("Volume is:- " + vol);

        // Getting volume of second box
        vol = mybox2.volume();
        System.out.println("Volume is:- " + vol);
    }
}
