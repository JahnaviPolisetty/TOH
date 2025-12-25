class Main{
    static void TOH(int n , char source, char helper, char destination){
        if(n==1){
            System.out.println("Move 1 from "+source+ "to "+destination);
            return;
        }
        TOH(n-1,source,destination,helper);
        System.out.println("Move "+n+"from "+source+ "to "+destination);
        TOH(n-1,helper,source,destination);
    }
        public static void main(String args[])
        {
             int n=3;
             TOH(n,'A','B','C');
        }
}