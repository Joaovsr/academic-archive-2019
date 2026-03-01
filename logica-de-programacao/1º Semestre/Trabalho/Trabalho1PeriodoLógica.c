/*Trabalho Lógica de Programação 1º Periodo*/
/*Professor Wender Cota*/
/*Feito por João Vinicius Rodrigues em 26/06/2019*/
#include <stdio.h>
#define NA 10           /*Número de Cidades pré estabelecidas*/
 int main (){
   int cont[NA], i, cod;
   float renda, vrenda[NA],soma, maior=0, media, rmcidade,numturista=0;
   char cidades[NA][30]={"Ouro Preto","Mariana","Tiradentes","Diamantina","Sabará","São João Del Rei", "São Tomas das letras","Santa Sabará","Caeté","Congonhas"};
   for (i=0;i<NA;i++){        /*percorrendo os vetores cont e vrenda*/
    cont[i]=0;
    vrenda[i]=0;
   }

    for (i=0;i<NA;i++)                             /*Printando as cidades para escolha*/
        printf ("\n%d- %s", i+1,cidades[i]);
        printf("\n0- Cancelar");
        printf ("\nEscolha a cidade pelo código:");


       scanf ("\n%d", &cod);                       /*Entrada primeira escolha*/
       while (cod<0 || cod>10){                   /*Validando o código fornecido*/
       printf("\nCódigo Inválido!!");
       printf ("\nDigite um código válido: ");
       scanf ("%d", &cod);
       }
    while (cod > 0 && cod <= 10){              /*Entradas escolha*/
       printf ("Forneça renda:");
       scanf ("%f", &renda);
       cod--;                               /*decremento em código para entrar em índice dos vetores*/
       cont[cod]++;
       vrenda[cod]+= renda;
       numturista++;
       soma+=renda;                         /*Para realizar média total*/
        for (i=0;i<NA;i++)
        printf ("\n%d- %s", i+1,cidades[i]);
        printf("\n0- Para ver resultados");
        printf ("\nEscolha a cidade pelo código:");

        scanf ("\n%d", &cod);
        while (cod<0 || cod>10){            /*Validando a escolha*/
        printf("\nCódigo Inválido!!");
        printf ("\nDigite um código válido: ");
        scanf ("%d", &cod);
        }

     }

    if (numturista > 0){                  /*Verificação se foi fornecido ao menos 1 turista*/


        for (i=0;i<NA;i++){            /*[A] cidade com maior número de turista*/
            if (cont[i] > maior)
	        maior = cont[i];
        }
        printf("\nCidade(s) com maior número de turistas:");
        for (i=0;i<NA;i++){
  	        if(cont[i] == maior){
	        printf ("\t%s", cidades[i],"\t");
         }
        }

        media = soma/numturista;                                /*[B] Média mensal de todos os turistas*/
        printf ("\nMédia renda mensal dos turistas: R$%.2f", media);

        printf ("\nNúmero de turista e renda média por cidade de preferência :");/*[C] Por cidade de preferência*/
        for(i=0;i<NA;i++){
        rmcidade =vrenda[i]/cont[i];                /*Calculando a média de cada cidade*/
          if (cont[i]>0){
              printf ("\n%d- %s", i+1,cidades[i]);
              printf ("\nNúmero de turistas: %d", cont[i]);
              printf  ("\t Renda média: R$%.2f", rmcidade);
          }else{                                    /*caso não haja turistas printar "Sem Registros"*/
              printf ("\n%d- %s", i+1,cidades[i]);
              printf("\nSem registros");
          }
      }
     }else{printf ("Cancelado!! Nenhum turista foi registrado.");}        /*Caso não haja tutistas*/
return 0;
}
