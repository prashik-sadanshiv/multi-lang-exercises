
class Marvellous
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;                 // "this" is the reference in java and self
        this.j = b;                 // same "this" is use java as pointer 
    }

    protected void finalize()
    {
        System.out.println("Insied finalize abstract Method..");
    }
}


class DemoFinalize
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        mobj1 = null;                   // mobj1 objects work is completed specifically we want to call 
        mobj2 = null;                    // garbage collector
        
        System.gc();
        System.out.println("End of main");
    }
}

// OutPut is: Objects are not equal becouse they are comparing hashCode which is not the same 