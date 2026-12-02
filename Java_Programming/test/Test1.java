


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


class Marvellou implements Cloneable
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;
        this.j = b;
    }

    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}


class Test1
{
    public static void main(String A[]) throws Exception
    {
        Marvellou  mobj = new Marvellou(34, 45);        
        Marvellou  mobj1 = (Marvellou )mobj.clone();
        

        System.out.println(mobj.i + " : " + mobj.j);
        System.out.println(mobj1.i + " : " + mobj1.j);

    }
}