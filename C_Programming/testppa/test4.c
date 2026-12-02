

#include<stdio.h>
#include<stdlib.h>

#pragma pack(1)
struct Hello
{
    int i;
    float f;
    char ch;
};

int main()
{
    struct Hello hobj;

    printf("Size of structure is: ", (sizeof(hobj)));

    return EXIT_SUCCESS;
}