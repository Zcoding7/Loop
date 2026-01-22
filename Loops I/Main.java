class Main {
    public static void main(String[] args) {
      for(int i=1; i <= 30 ;i++)
      {
       if (i%2==0)
       {
          System.out.println(i);
       }
    }
    Scanner sc-new Scanner(System.in);
   System.out.print("Enter N: ");
   int n=sc.nextInt();
   int sum=0;
   for(int i = 1; i <= n ;i++)
   {
   sum-sum+1;
   }
   System.out.println("Sum of Series: "+sum);
  }
}

