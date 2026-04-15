 class Demo{
    int a=10;
    int b=20;
    static int p=23;
    public static void main(String[] args){
        Demo num = new Demo();
        int c = 10;
        int d = 10;
        System.out.println(c==d);
        System.out.println(num.a==num.b);
        System.out.println(num.a==c);
         System.out.println(num.a==d);
         System.out.println(Demo.p);
       //  System.out.println(num.a);

    }
}
    