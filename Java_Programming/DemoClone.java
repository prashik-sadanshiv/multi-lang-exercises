
class Marvellous implements  Cloneable
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;                 // "this" is the reference in java and "self" is keyword use as reference in python
        this.j = b;                 // same "this" is use java as pointer 
    }

    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}



class DemoClone
{
    public static void main(String A[]) throws Exception
    {
        Marvellous mobj1 = new Marvellous(11, 21);

        Marvellous mobj2 = (Marvellous)mobj1.clone();

        System.out.println(mobj1.i + " : " + mobj1.j);
        System.out.println(mobj2.i + " : " + mobj2.j);
    }
}

// OutPut is: Objects are not equal becouse they are comparing hashCode which is not the same



