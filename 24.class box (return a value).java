class Box
{
    double width, height, depth;
    double volume()
    {
        return width * height * depth;
    }
}

class BoxDemo
{
    public static void main(String args[])
    {
        Box mybox1 = new Box();
        Box mybox2 = new Box();
        double vol;
        mybox1.width = 10;
        mybox1.height = 20;
        mybox1.depth = 25;
        mybox2.width = 2;
        mybox2.height = 3;
        mybox2.depth = 5;
        vol = mybox1.volume();
        System.out.println("Volume is :- " + vol);
        vol = mybox2.volume();
        System.out.println("Volume is :- " + vol);
    }
}