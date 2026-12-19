class Box
{
    double width, height, depth;
    double volume()
    {
        return width * height * depth;
    }
    void setDim(double w, double h, double d)
    {
        width = w;
        height = h;
        depth = d;
    }
}

class BoxDemo
{
    public static void main(String args[])
    {
        double vol;
        Box mybox1 = new Box();
        Box mybox2 = new Box();
        mybox1.setDim(10, 15, 25);
        mybox2.setDim(3, 5, 7);
        vol = mybox1.volume();
        System.out.println("Volume is :- " + vol);
        vol = mybox2.volume();
        System.out.println("Volume is :- " + vol);
    }
}