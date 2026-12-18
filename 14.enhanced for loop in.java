public class Test
{
    public static void main(String args[])
    {
        int[] number = {10, 20, 30, 40, 50};
        for (int x : number)
        {
            System.out.print(x);
            System.out.print(" ");
        }
        System.out.print("\n");

        String[] names = {"NO", "DAVE", "NIKHIL", "DAVE"};
        for (String name : names)
        {
            System.out.print(name);
            System.out.print(" ");
        }
    }
}