
// class Demo
// {
//     public Demo()
//     {
//         System.out.println("Inside default constructor...");
//     }

//     public Demo(int i, int j)
//     {
//         System.out.println("Inside parameterized constructor...");
//     }
// }


// class Test1
// {
//     public static void main(String A[])
//     {
//         Demo demo = new Demo();
//         Demo demo2 = new Demo(23,34);
//     }
// }


// class Marvellou implements Cloneable
// {
//     public int i, j;

//     public Marvellou(int a, int b)
//     {
//         this.i = a;
//         this.j = b;
//     }

//     public Object clone() throws CloneNotSupportedException
//     {
//         return super.clone();
//     }
// }


// class JavaTest2
// {
//     public static void main(String A[]) throws Exception
//     {
//         Marvellou  mobj = new Marvellou(34, 45);        
//         Marvellou  mobj1 = (Marvellou )mobj.clone();
        

//         System.out.println(mobj.i + " : " + mobj.j);
//         System.out.println(mobj1.i + " : " + mobj1.j);

//     }
// }



// DemoEquals.java  file 

// class Marvellous
// {
//     public int i, j;

//     public Marvellous(int a, int b)
//     {
//         this.i = a;
//         this.j = b;
//     }
// }


// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Marvellous mobj1 = new Marvellous(12, 23);
//         Marvellous mobj2 = new Marvellous(34, 45);


//         if(mobj1.equals(mobj2))
//         {
//             System.out.println("Objects are equal");
//         }
//         else
//         {
//             System.out.println("Objects are not equal");
//         }
//     }
// }



// file DemoEqualsX.java    

// class Marvellous
// {
//     public int i, j;

//     public Marvellous(int a, int b)
//     {
//         this.i = a;
//         this.j = b;
//     }
// }

// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Marvellous mobj = new Marvellous(23, 34);
//         Marvellous mobj1 = mobj;

//         if(mobj.equals(mobj1))
//         {
//             System.out.println("Objects are equal");
//         }
//         else
//         {
//             System.out.println("Objects are not equal");
//         }
//     }
// }



// class Marvellous
// {
//     public int i, j;

//     public Marvellous(int a, int b)
//     {
//         this.i = a;
//         this.j = b;
//     }

//     public boolean equal(Object obj2)
//     {
//         Marvellous temp = (Marvellous)obj2;

//         if((this.i == temp.i) && (this.j == temp.j))
//         {
//             return true;
//         }
//         else
//         {
//             return false;
//         }
//     }
// }
// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Marvellous mobj1 = new Marvellous(23, 34); 
//         Marvellous mobj2 = new Marvellous(23, 34); 

//         if(mobj1.equals(mobj2))
//         {
//             System.out.println("Objects are equal..");
//         }
//         else
//         {
//             System.out.println("Objects are not equal..");
//         }
//     }
// }




// DemoFinalize.java file


// class Marvellous
// {
//     public int i, j;

//     public void finalize()
//     {
//         System.out.println("Inside finalize abstract method");
//     }
// }

// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Marvellous mobj1 = new Marvellous(11, 23);
//         Marvellous mobj2 = new Marvellous(11, 23);
    
//         mobj1 = null;
//         mobj2 = null;

//         System.gc();
//         System.out.println("End of main");
//     }
// }




// ExceptionDemo1.java
// import java.util.*;


// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Scanner scanner = new Scanner(System.in);

//         int No1 = 0, No2 = 0, Ans = 0;

//         System.out.println("Enter 1st Number");
//         No1 = scanner.nextInt();

//         System.out.println("Enter 2st Number");
//         No2 = scanner.nextInt();

//         Ans = No1 + No2;
//         System.out.println("Addition is: "+Ans);
//     }
// }


// import java.util.Scanner;

// class JavaTest2
// {
//     public static void main(String A[])
//     {
//         Scanner scanner = new Scanner(System.in);

//         int Arr[] = {11, 21, 41, 51, 101};

//         int index = 0;

//         System.out.println("Enter Index Number");
//         index = scanner.nextInt();

//         System.out.println("Element of that index: "+Arr[index]);
//     }
// }




// ExceptionDemo3.java
import java.util.*;

class Demo
{
    public static int Division(int No1, int No2)
    {
        return No1 / No2;
    }
}

class JavaTest2
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int No1 = 0, No2 = 0;
        float Ans = 0.0f;

        System.out.println("Enter 1st Number");
        No1 = scanner.nextInt();

        System.out.println("Enter 2st Number");
        No2 = scanner.nextInt();

        Demo demo = new Demo();

        Ans = demo.Division(No1, No2);

        System.out.println("Division is: "+Ans);
    }
}

