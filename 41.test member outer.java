class TestMemberOuter {
    private int data = 30;

    class Inner {
        int data = 20;

        void msg() {
            System.out.println("data is " + this.data);
        }
    }

    public static void main(String[] args) {
        TestMemberOuter obj = new TestMemberOuter();
        TestMemberOuter.Inner in = obj.new Inner();
        System.out.println(obj.data);
        in.msg();
    }
}
