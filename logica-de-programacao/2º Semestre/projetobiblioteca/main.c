#include <stdio.h>
#include "biblioteca.h"

int main()
{
float raiz1, raiz2,a,b,c;
    printf ("\nForneça A:");
    scanf("%f", &a);
    printf ("\nForneça B:");
    scanf("%f", &b);
    printf ("\nForneça b:");
    scanf("%f", &a);
    if (calculaRaizes(a,b,c, &raiz, &raiz2)==1)
        printf("\nRaízes %.2f e %.2f", raiz1, raiz2);
    else
        printf("\nNão foi possivel calcular raízes");
    return 0;
}
