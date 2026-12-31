// max of two numbers using ternary operator
class max_ternary{
    public static void main(String[] args){
        int a=10;
        int b=34;
        int result=(a>b)?a:b;
        System.out.println("Maximum of two numbers is: "+result);
    }
    
}

//max of three numbers using ternary operator
class max_ternary{
    public static void main(String[] args){
        int a=24;
        int b=56;
        int c=10;
        int result= (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
        System.out.println("Maximum of three numbers is: "+result);
    }
}

//max of four numbers using ternary operator
class max_ternary{
    public static void main(String[] args){
        int a=24;
        int b=56;
        int c=10;
        int d=78;
        int result= (a > b) ? ((a > c) ? ((a > d) ? a : d) : ((c > d) ? c : d)) : ((b > c) ? ((b > d) ? b : d) : ((c > d) ? c : d));
        System.out.println("Maximum of four numbers is: "+result);
    }
}
