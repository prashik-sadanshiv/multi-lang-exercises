//POPXX.cpp

// #include<iostream>
// using namespace std;

// struct Arithematic
// {
//     int No1;
//     int No2;
// };

// int main()
// {
//     Arithematic aobj1;
//     Arithematic aobj2;

//     aobj1.No1 = 0;
//     aobj2.No2 = 0;

//     aobj2.No1 = 10;
//     aobj2.No2 = 11;

//     return 0;
// }



// #include<iostream>
// using namespace std;

// class Demo
// {
//     public:
//         int i;
//         char ch;

//     private:
//         float f;

// };

// int main()
// {
//     Demo dobj;

//     dobj.i = 11;
//     dobj.ch = 'A';
//     dobj.f = 3.42;

//     cout<<dobj.i<<"\n";
//     cout<<dobj.ch<<"\n";
//     cout<<dobj.f<<"\n";

//     cout<<sizeof(dobj.i)<<"\n";
//     cout<<sizeof(dobj.ch)<<"\n";
//     cout<<sizeof(dobj.f)<<"\n";

//     return 0;
// }



// #include<iostream>
// using namespace std;

// class Demo
// {
//     public:
//         int i;
//         char ch;
//         float f;
// };

// int main()
// {
//     Demo dobj;

//     dobj.i = 11;
//     dobj.ch = 'A';
//     dobj.f = 3.14;

//     cout<<sizeof(dobj.i)<<"\n";
//     cout<<sizeof(dobj.ch)<<"\n";
//     cout<<sizeof(dobj.f)<<"\n";

//     return 0;
// }



// #include<iostream>
// using namespace std;

// class PPA
// {
//     public:
//         int No1;
//         int No2;

//     void Display()
//     {
//         cout<<"Inside Display...\n";
//     }
// };

// int main()
// {
//     PPA pobj;

//     cout<<sizeof(pobj)<<"\n";

//     return 0;
// }




// #include<iostream>
// using namespace std;

// class PPA
// {
//     public:
//         int No1;
//         int No2;

//     void Display()
//     {
//         cout<<"Inside Display...\n";
//     }
// };


// int main()
// {
//     PPA aobj;

//     aobj.No1 = 10;
//     aobj.No2 = 11;

//     aobj.Display();

//     cout<<aobj.No1<<"\n";
//     cout<<aobj.No2<<"\n";
 
//     return 0;
// }




// #include<iostream>
// using namespace std;

// class PPA
// {
//     public:
//         int No1;
//         int No2;

//     PPA()
//     {
//         cout<<"Inside constructor...\n";
//     }

//     ~PPA()
//     {
//         cout<<"Inside Destructor...\n"; 
//     }
// };

// int main()
// {
//     PPA pobj;
//     PPA pobj1;

//     return 0;
// }



// #include<iostream>
// using namespace std;

// class PPA
// {
//     public:
//         int No1;
//         int No2;

//     PPA(int iNo1, int iNo2)
//     {
//         cout<<"Inside parameterized constructor..\n";
//     }

//     ~PPA()
//     {
//         cout<<"Inside destructor...\n";
//     }
// };

// int main()
// {

//     PPA pobj1();
//     PPA pobj2(11, 21);

//     return 0;
// }



#include<iostream>
using namespace std;

class PPA
{
    public: 
        int No1;
        int No2;

    PPA()
    {
        cout<<"Inside Default Constructor...\n";
    }

    PPA(int a, int b)
    {
        this->No1 = a;
        this->No2 = b;
        cout<<"Inside parameterized Constructor...\n";
    }

    PPA(PPA &obj)
    {
        cout<<"Inside copy constructor...\n";
    }
};

int main()
{
    PPA pobj1;
    PPA pobj2(10, 11);

    cout<<pobj2.No1<<endl;
    cout<<pobj2.No2<<endl;

    return 0;
}   

