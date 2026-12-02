
class Marvellous
{
    public int i, j;
    public Marvellous(int a, int b)
    {
        this.i = a;                 // "this" is the reference in java and self
        this.j = b;                 // same "this" is use java as pointer 
    }

    public String toString()
    {
        return "Value of i: " + this.i + " Value of j : "+ this.j;
    }

}
class DemoToStringXX
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(51, 101);

        System.out.println(mobj1);          // When we display the object that time toStrig() abstract method get's called 2 time
        System.out.println(mobj2);          // mobj1.toString() and mobj2.toString()
        
    }
}

// OutPut is: Objects are not equal becouse they are comparing hashCode which is not the same 