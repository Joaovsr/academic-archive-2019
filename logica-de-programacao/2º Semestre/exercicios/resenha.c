#include<stdio.h>
#include<string.h>
#define TAM 100

typedef struct{
    int numero,serie;
    float valor;
    char dataEmissao[11],dataRecepcao[11];
}TNota;

int pesquisa(TNota vn[],int numero,int ultimaposicao){
    int i=0;
    while(i<=ultimaposicao){
        if(vn[i].numero==numero)
            return i;
        else
            i++;
    }
    return -1;
}

void cadastro(TNota vn[],int tamanho,int *up){
    int numero,sair;
    if(*up==TAM-1)
        printf("\nTodas as notas já cadastradas!!!");
    else{
        do{
            printf("\nForneça o número da Nota Fical :");
            scanf("%d",&numero);
            if(pesquisa(vn,numero,*up)==-1){
              (*up)++;
              vn[*up].numero=numero;
              printf("\nForneça a série da nota:");
              scanf("%d",&vn[*up].serie);
              printf("\nValor da nota :");
              scanf("%f",&vn[*up].valor);
              setbuf(stdin,NULL);
              printf("\nData da Emissão :");
              fgets(vn[*up].dataEmissao,11,stdin);
              setbuf(stdin,NULL);
              printf("\nData da Recepção :");
              fgets(vn[*up].dataRecepcao,11,stdin);
              setbuf(stdin,NULL);
            }
            else{
                printf("\nNúmero Repetido !!!");
            }
            if(*up<TAM-1){
                printf("\nDeseja sair ?  1 - SIM  2 - Nao");
                scanf("%d",&sair);
            }
        }while(sair!=1 && *up<TAM-1);
    }
}
void consultaNumero(TNota vnotas[],int ultimaposicao){
    int numero,sair,posicao;

    if(ultimaposicao==-1)
        printf("\nNenhuma nota cadastrada!!!");
    else{
        do{
            printf("\nForneça o número da nota :");
            scanf("%d",&numero);
            posicao=pesquisa(vnotas,numero,ultimaposicao);
            if(posicao!=-1){
                printf("\nDados da nota :");
                printf("\nNúmero = %d",vnotas[posicao].numero);
                printf("\nSérie = %d",vnotas[posicao].serie);
                printf("\nValor = %.2f",vnotas[posicao].valor);
                printf("\nData Emissão = %s",vnotas[posicao].dataEmissao);
                printf("\nData Recepção = %s",vnotas[posicao].dataRecepcao);
            }
            else{
                printf("\nNumero inexistente!!");
                printf("\nDeseja sair ?");
                scanf("%d",&sair);
            }

        }while(sair!=1);
    }
}

void consultaData(TNota vnotas[],int ultimaposicao){
    int i,sair;
    char data[11];
    if(ultimaposicao==-1)
        printf("\nNenhuma nota cadastrada !!!");
    else
        do{
            setbuf(stdin,NULL);
            printf("\nForneça a data :");
            fgets(data,11,stdin);
            setbuf(stdin,NULL);
            for(i=0;i<=ultimaposicao;i++){
                if(strcmp(data,vnotas[i].dataEmissao)==0){
                    printf("\nNúmero = %d",vnotas[i].numero);
                    printf("\nSérie = %d",vnotas[i].serie);
                    printf("\nValor = %.2f",vnotas[i].valor);
                    printf("\nData Emissão = %s",vnotas[i].dataEmissao);
                    printf("\nData da Entrega = %s",vnotas[i].dataRecepcao);
                }
            }
            printf("\nDeseja sair ? 1-Sim  2-Não");
            scanf("%d",&sair);
    }while(sair!=1);

}
void consultaMes(TNota vnotas[],int ultimaposicao){
    int i,sair;
    float soma=0;
    char mes[3],mesNota[3];
    if(ultimaposicao==-1)
        printf("\nNenhuma Nota cadastrada !!!");
    else{
        do{
            printf("\nForneça o mês :");
            setbuf(stdin,NULL);
            fgets(mes,3,stdin);
            for(i=0;i<=ultimaposicao;i++){
                mesNota[0]=vnotas[i].dataEmissao[3];
                mesNota[1]=vnotas[i].dataEmissao[4];
                mesNota[2]='\0';
                if(strcmp(mes,mesNota)==0)
                    soma=soma+vnotas[i].valor;
            }
            if(soma>0)
                printf("\nTotal vendido no mes %s = %.2f",mes,soma);
            else
                printf("\nNenhuma venda realizada no mês %s",mes);
            printf("\nDeseja sair ? 1-Sim 2-Não");
            scanf("%d",&sair);
        }while(sair!=1);

    }
}
void mediaVendas(TNota vnotas[],int ultimaposicao){
    int i;
    float soma=0;
    if(ultimaposicao==-1)
        printf("\nNehnuma venda realizada!!!");
    else{
        for(i=0;i<=ultimaposicao;i++)
            soma=soma+vnotas[i].valor;
            printf("\nMédia das vendas = %.2f",soma/(ultimaposicao+1));
    }

}
int main(){
    TNota vnotas[TAM];
    int opcao,ultimaposicao=-1;
    do{
        printf("\n1 - Cadastro de Notas\n2 - Consulta Numero\n3 - Consulta Data");
        printf("\n6 - Fim");
        scanf("%d",&opcao);
        switch(opcao){
        case 1:
            cadastro(vnotas,TAM,&ultimaposicao);
            break;
        case 2:
            consultaNumero(vnotas,ultimaposicao);
            break;
        case 3:
            consultaData(vnotas,ultimaposicao);
            break;
        case 4:
            consultaMes(vnotas,ultimaposicao);
            break;
        case 5:
            mediaVendas(vnotas,ultimaposicao);
            break;
        }
    }while(opcao!=6);

return 0;
}
