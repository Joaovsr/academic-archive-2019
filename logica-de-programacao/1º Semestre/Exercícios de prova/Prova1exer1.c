#include <stdio.h>
int main (){
float freq, nota;

    printf ("Foneça nota: ");
    scanf ("%f",&nota);
    printf ("Forneça a frequência: ");
    scanf ("%f", &freq);
      if (freq >= 75){
        if (nota >= 3){
            if (nota >= 7){
                    if (nota <= 10){
                        printf ("Aprovado");
                    }
                    else{
                        printf ("Inválido");
                    }

            }
            else{
                printf ("Exame");
            }
        }
        else{
            printf("Reprovado");
        }
      }
      else{
        if ("freq <= 100"){
          printf ("Reprovado");
        }
        else{
          printf ("Inválido");
        }
      }
return 0;
}
