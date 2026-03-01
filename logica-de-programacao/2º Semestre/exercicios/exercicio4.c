#include <stdio.h>
#include <string.h>
#define NF 1000 /*número máximo de funcionários*/
#define ND 20  /*número máximo de departamentos*/
typedef struct{
  int codigo;
  char nome[40],sigla[6];
}TDepartamento;

typedef struct{
  int matricula;
  char nome[60];
  float salario;
  int codDep;
}TFuncionario;
/*função que verifica a existência de um departamento
com deteminado codigo. Retorna a posição se encontrar
ou -1 em caso contrário*/
int pesquisaDep(TDepartamento v[],int cod, int ultimaPosicao){
  int indice=0;
  while (indice<=ultimaPosicao){
    if(v[indice].codigo==cod )
       return indice;
    else
       indice++;
  }
  return -1;
}

int pesquisaFun(TFuncionario v[],int mat, int ultimaPosicao){
  int indice=0;
  while (indice<=ultimaPosicao){
    if(v[indice].matricula==mat )
       return indice;
    else
       indice++;
  }
  return -1;
}

void cadastroDep(TDepartamento v[],int *up,int tamanho){
   int cod,sair;
   do{
      printf("\nForneça a codigo:")  ;
      scanf("%d",&cod);
      if(pesquisaDep(v,cod,*up)==-1){
        (*up)++;
        v[*up].codigo = cod;
        setbuf(stdin,NULL);
        printf("Forneça o nome:");
        fgets(v[*up].nome,40,stdin);
        /*retirando o \n*/
        if(v[*up].nome[strlen(v[*up].nome)-1]=='\n')
            v[*up].nome[strlen(v[*up].nome)-1]='\0';
        setbuf(stdin,NULL);
        printf("Forneça a Sigla");
        fgets(v[*up].sigla,6,stdin);
        setbuf(stdin,NULL);
      }
      else
        printf("\nMatrícula Repetida!!!");
      if(*up<tamanho){
        printf("\nDeseja sair? 1-Sim 2-Não:");
        scanf("%d",&sair);
      }
   }while(sair!=1 && *up<tamanho-1);

}

void cadastroFun(TFuncionario vf[],int *ultimaPosF,int tamanho,
                 TDepartamento vd[],int ultimaPosD){
  int mat,cod,sair,i,posicao;

  if(ultimaPosD==-1){
    printf("Nenhum Departamento Cadastrado!!");
    return;
  }

  if(*ultimaPosF==tamanho-1){
    printf("Todos os Funcionários já Cadastrado!!");
    return;
  }

  do{
    printf("\nForneça a Matrícula:");
    scanf("%d",&mat);
    if(pesquisaFun(vf,mat,*ultimaPosF)==-1){
      (*ultimaPosF)++;
      vf[*ultimaPosF].matricula = mat;
      setbuf(stdin,NULL);
      printf("Forneça o Nome do Funcionário:");
      fgets(vf[*ultimaPosF].nome,60,stdin);
      setbuf(stdin,NULL);
      /*retirando o \n*/
      if(vf[*ultimaPosF].nome[strlen(vf[*ultimaPosF].nome)-1]=='\n')
        vf[*ultimaPosF].nome[strlen(vf[*ultimaPosF].nome)-1]='\0';
      printf("Forneça o Salaário:");
      scanf("%f",&vf[*ultimaPosF].salario);
      /*lendo e validando o departamento do funcionário*/
      do{
        printf("\nDepartamentos Cadastrados\n");
        printf("\nCódigo\tNome\n") ;
        for(i=0;i<=ultimaPosD;i++)
          printf("%d\t%s\n",vd[i].codigo,vd[i].nome);
        printf("Forneca o Código do Departamento:");  ;
        scanf("%d",&cod);
        posicao = pesquisaDep(vd,cod,ultimaPosD);
        if(posicao==-1)
          printf("\nCódigo de Departamento Inexistente!!!\n");
      }while(posicao==-1)  ;
      vf[*ultimaPosF].codDep=cod;
    }
    else
      printf("\nMatrícula já Cadastrada!!!\n");
    if(*ultimaPosF<tamanho-1) {
      printf("\nDeseja Sair? 1-Sim  2- Nao");
      scanf("%d",&sair);
    }
  }while(sair!=1 && *ultimaPosF < tamanho-1);
}

/*void consulta(TFuncionario vf[], int ultimaPos){
    int mat, sair,posicao;

    if(ultimaPos==-1)
        printf ("\nNenhum Funcionário cadastrado!\n");
    else
    do {
        printf("\nForneça a matrícula: ");
        scanf("%d",&mat);
        posicao=pesquisa(vf,mat,ultimaPos);
        if (posicao!=-1){
            printf("\nDados do Funcionário\n");
            printf("Matrícula = %d",vf[posicao].matricula);
            printf("\nNome =%s", vf[posicao].nome);
            printf("\nSalário = %.2f", vf[posicao].salario);

        }
        else
            printf ("\nMatrícula Inexistente");

        printf ("\nDeseja Sair 1-Sim 2 Não");
        scanf ("%d",&sair);
    }while (sair!=-1);
}*/


int main(){
  TDepartamento vd[ND];
  TFuncionario vf[NF];
  int ultimaPosD=-1,/*última posição preenchida do vetor de departamentos*/
      ultimaPosF=-1,/*última posição preenchida do vetor de funcionários*/
      opcao;
  do{
    printf("\n1-Cadastro de Departamento\n2-Cadastro de Funcionário");
    printf("\n7-Fim");
    printf("Forneça sua opção:");
    scanf("%d",&opcao);
    switch(opcao){
    case 1:
      cadastroDep(vd,&ultimaPosD,ND);
      break;
    case 2:
      cadastroFun(vf,&ultimaPosF,NF,vd,ultimaPosD);
      break;
    }
    case 3:
        consulta (TFuncionario vf [1])
    break;
  }while(opcao!=7);

  return 0;
}
