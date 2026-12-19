class Box
{
    double width, height, depth;
    void volume()
    {
        System.out.println("Volume is :- " + width * height * depth);
    }
}

class BoxDemo
{
    static void main(String args[])
    {
        Box mybox1 = new Box();
        Box mybox2 = new Box();
        mybox1.width = 10;
        mybox1.height = 20;
        mybox1.depth = 30;
        mybox2.width = 10;
        mybox2.height = 15;
        mybox2.depth = 25;
        mybox1.volume();
        mybox2.volume();
    }
}