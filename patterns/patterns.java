import java.util.*;
class patterns{
public static void pattern7(int n){
    System.out.println("Pattern 7:");
    for(int i=1;i<=n;i++)
        {
            for(int j=1;j<i;j++)
            {
                System.out.print("  ");
            }
            for(int j=1;j<=n*2-(i*2-1);j++){
                System.out.print("* " );  
            }
            System.out.println();   
        }
}
public static void pattern8(int n){
      System.out.println("Pattern 8:");
    for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("  ");
            }
            for(int j=1;j<=i*2-1;j++){
                System.out.print("* " );  
            }
            System.out.println();   
        }
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<i;j++)
            {
                System.out.print("  ");
            }
            for(int j=1;j<=n*2-(i*2-1);j++){
                System.out.print("* " );  
            }
            System.out.println();   
        }
}
public static void pattern9(int n){
    System.out.println("Pattern 9:");
    for(int i=1;i<=n*2-1;i++)
    {
        int star=i;
        if(i>n)
        {
            star=2*n-i;
        }
        for(int j=1;j<=star;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }
}
public static void pattern10(int n){
    System.out.println("Pattern 10:");
    int star;
    for(int i=1;i<=n;i++)
    {
        star=i%2==0?0:1;
        for(int j=1;j<=i;j++)
        {
            System.out.print(star+" ");
            star=1-star;
        }
        System.out.println();   
    }
}
public static void pattern11(int n){
    System.out.println("Pattern 11:");
     int space=(n*2)-2;
    for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=i;j++)
        {
            System.out.print(j);
        }
        for(int j=1;j<=space;j++)
        {
            System.out.print(" ");
        }
        for(int j=i;j>0;j--)
        {
            System.out.print(j);
        }
        space-=2;
            System.out.println();
    }
}
public static void pattern12(int n){
    System.out.println("Pattern 12:");
    int num=1;
    for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=i;j++)
        {
            System.out.print(num+" ");
            num++;
        }
        System.out.println();
    }
}
public static void pattern13(int n){
    System.out.println("Pattern 13:");
    // int num=65;
    // char ch=(char)num;
    // for(int i=1;i<=n;i++)
    // {
    //     num=65;
    //     for(int j=1;j<=i;j++)
    //     {
    //         ch=(char)num;
    //         System.out.print(ch+" ");
    //         num++;
    //     }
    //     System.out.println();
    // }
    for(int i=1;i<=n;i++)
    {
        for(char ch='A';ch<'A'+i;ch++)
        {
            System.out.print(ch+" ");
        }
        System.out.println();
        
    }
}
public static void pattern14(int n){
    System.out.println("Pattern 14:");
    // int num=65;
    // char ch=(char)num;
    // for(int i=1;i<=n;i++)
    // {
    //     num=65;
    //     for(int j=1;j<=n-i+1;j++)
    //     {
    //         ch=(char)num;
    //         System.out.print(ch+" ");
    //         num++;
    //     }
    //     System.out.println();
    // }
    for(int i=0;i<n;i++){
        for(char ch='A';ch<'A'+n-i;ch++){
            System.out.print(ch+" ");
        }
        System.out.println();
    }
}
public static void pattern15(int n){
    System.out.println("Pattern 15:");
    // int num=65;
    // char ch=(char)num;
    // for(int i=1;i<=n;i++)
    // {
    //     for(int j=1;j<=i;j++)
    //     {
    //         ch=(char)num;
    //         System.out.print(ch+" ");
           
    //     }
    //      num++;
    //     System.out.println();
    // }
    for(int i=0;i<n;i++){
        char ch=(char)('A'+i);
        for(int j=0;j<=i;j++){
            System.out.print(ch+" ");

        }
        System.out.println();
    }
}
public static void pattern16(int n){
    System.out.println("Pattern 16:");
    char ch='A';
    for(int i=1;i<=n;i++){
        ch='A';
       for(int j=1;j<=n-i+1;j++){
        System.out.print(" ");
       }
       int bi=(2*i-1)/2;
       for(int j=1;j<=2*i-1;j++)
       {
            System.out.print(ch);
            if(j<=bi)
            ch=(char)(ch+1);
            else
            ch=(char)(ch-1);
       }
       for(int j=1;j<=n-i+1;j++){
        System.out.print(" ");
       }
       System.out.println();   
       
    }
}
public static void pattern17(int n){
  System.out.println("Pattern 17:");
    char ch;
   for(int i=0;i<n;i++)
   {
    ch=(char)('A'+n-i-1);
    for(int j=0;j<=i;j++)
    {
        System.out.print(ch);
        ch=(char)(ch+1);
    }
    System.out.println();
   } 
  
}
public static void pattern18(int n){
  System.out.println("Pattern 18:");
  int space=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n-i;j++)
        System.out.print("*");
        for(int j=0;j<space;j++)
        System.out.print(" ");
        for(int j=0;j<n-i;j++)
        System.out.print("*");
        space+=2;
        System.out.println();    
    }
    space=n*2-2;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<=i;j++)
        System.out.print("*");
        for(int j=0;j<space;j++)
        System.out.print(" ");
        for(int j=0;j<=i;j++)
        System.out.print("*");
        space-=2;
        System.out.println();    
    }
}
public static void pattern19(int n){
  System.out.println("Pattern 19:");
  int spaces=n*2-2;
  for(int i=1;i<=n*2-1;i++)
  {
   int stars=i;
    if(i>n)
    {
        stars=n*2-i;
    }
    
    for(int j=1;j<=stars;j++)
    {
        System.out.print("*");
    }
    for(int j=1;j<=spaces;j++)
    {
        System.out.print(" ");
    }
    for(int j=1;j<=stars;j++)
    {
        System.out.print("*");
    }
    System.out.println();
    if(i<n){
        spaces-=2;
    }
    else{
    spaces+=2;
    }

  }
}
public static void pattern20(int n){
  System.out.println("Pattern 20:");
//   int r=n*2-1;
//   int c=n*2-1;
//  int[][] ar=new int[r][c];
//   for(int i=0;i<n;i++)
//   {
//     for(int j=i;j<r-i;j++)
//     {
//      ar[i][j]=n-i; 
//      ar[j][i]=n-i;
//      ar[r-i-1][j]=n-i;
//      ar[j][c-i-1]=n-i;      
//     }
//   }

//   for(int i=0;i<n*2-1;i++)
//   {
//     for(int j=0;j<n*2-1;j++)
//     {
//  System.out.print(ar[i][j]);
//   }
//   System.out.println();
//   }
for(int i=0;i<n*2-1;i++)
{
    for(int j=0;j<n*2-1;j++)
    {
        int t=i;
        int r=(2*n-2)-j;
        int l=j;
        int d=(2*n-2)-i;
        System.out.print(n-Math.min(Math.min(l,r),Math.min(t,d))+" ");
    }
    System.out.println();

}
}

    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n=in.nextInt();
          pattern20(n);
    }
}