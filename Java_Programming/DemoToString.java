
class Marvellous
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;                 // "this" is the reference in java and self
        this.j = b;                 // same "this" is use java as pointer 
    }
}
class DemoToString
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        System.out.println(mobj1);
        System.out.println(mobj2);
        
    }
}

// OutPut is: Objects are not equal becouse they are comparing hashCode which is not the same 