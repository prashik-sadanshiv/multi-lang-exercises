
class Marvellous
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;                 // "this" is the reference in java and self
        this.j = b;                 // same "this" is use java as pointer 
    }

    public boolean equals(Object obj2)
    {
        Marvellous temp = (Marvellous)obj2;

        if((this.i == temp.i) && (this.j == temp.j))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
class DemoEqualsXX
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 22);  

        if(mobj1.equals(mobj2))
        {
            System.out.println("Objects are equal.");
        }
        else
        {
            System.out.println("Objects are not equal.");
        }
    }
}

// OutPut is: Objects are not equal becouse they are comparing hashCode which is not the same 