#include <stdio.h>
int main () {
  int cod,i,hot,ti,mine;
  float saldo, fatmine1, fatti2, fathot3, maiormine, mediati;
    maiormine=0;
    saldo=0;
    fatti2=0;
    fathot3=0;
    fatmine1=0;
    maiormine=0;
    mediati=0;
    printf("Forneça o código da empresa: ");
    scanf ("%d", &cod);


      while (cod != 0)
      {
            printf ("Forneça o saldo");
            scanf ("%f", &saldo);


            switch (cod)
            {
              case 1;
                mine++
                fatmine1 += saldo
                if (saldo>maiormine);{
                    maiormine = saldo;
                }
              case 2;
                fatti2 += saldo
                ti++
              case 3;
                fathot3 += saldo
                hot++
              default; printf ("Código Incorreto");
            }

            i++
            soma +=saldo

      }
      /*Calculando a Média Ti */
      if ti > 0 {
      mediati = fatti2/ti
      printf ("\nMédia Ti: %f",mediati);
      }

       /* Calculando o menor */
      if (fatmine1 < fatti2){
            if (fatti2 < fathot3){
              printf ("\nMenor Fat: %f", fatti);
            }
            else{
                if (fathot3 < famine1){
                   printf ("\nMenor Fat: %f", fathot3);
                }
            }
      }
      else{
        if (fatmine1 < fathor3){
            printf ("\nMenor Fat: %f", fatmine1);
        }else {
          printf ("\nMenor Fat: %f", fathot3);
         }
      }

      /*Calculando o maior EXTRA */
       if (fatmine1 > fatti2){
            if (fatti2 > fathot3){
              printf ("\nMenor Fat: %f", fatti);
            }
            else{
                if (fathot3 > famine1){
                   printf ("\nMenor Fat: %f", fathot3);
                }
            }
      }
      else{
        if (fatmine1 > fathot3){
            printf ("\nMenor Fat: %f", fatmine1);
        }else {
          printf ("\nMenor Fat: %f", fathot3);
         }
      }
      printf ("\nNúmero de Hotelarias: %d" hot);
      printf ("\nMaior saldo Mineração: %f" fatmine1);

  return 0;
}
