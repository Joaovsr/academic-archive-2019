#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>
#include <locale.h>
/**--------------------------STRUCTS----------------------*/
typedef struct
{
  long int id,id_departamento;
  int numero;
  char matricula[10],nome[60],data_nascimento[11],CPF[12],rua[40],bairro[30],complemento[30],cidade[40],uf[3],CEP[9],email[40];
  float salario;
}funcionario;
typedef struct
{
  long int id_funcionario,id_departamento;
  char data[11];
}historico_funcionario;
typedef struct
{
  long int id,id_gerente;
  char nome[40],sigla[10];
  unsigned short int ramal;
}departamento;
typedef struct
{
  long int id_departamento,id_gerente;
  char data[11];
}historico_departamento;
typedef struct
{
  long int id_funcionario;
  float salario;
  unsigned short int mes,ano;
}historico_salario;
/**-------------------------------------------------------*/
/**------------------FUNÇOES COMPLEMENTARES---------------*/
void retirar_enter(char s[])
{
  if(s[strlen(s)-1]=='\n')
    s[strlen(s)-1]='\0';
}
int verificar_data(char *data)
{
  /*return 0; Caso data inválido*/
  /*return 1; Caso data válido*/
  int d[3],i;
  char *tokens;
  if(strlen(data)!=10)
    return 0;
  for(i=0;data[i]!='\0';i++)
  {
    if(i==2 || i==5)
    {
      if(data[i]!='/')
        return 0;
    }
    else
      if(data[i]<'0' || data[i]>'9')
        return 0;
  }
  tokens = strtok(data,"/");
  i=0;
  while(tokens!=NULL)
  {
    d[i]=atoi(tokens);
    i++;
    tokens = strtok(NULL,"/");
  }
  if(d[2]<=1960 && d[1]<=6 && d[0]<=20)
    return 0;
  if(d[0]==0)
    return 0;
  switch(d[1]){
    case 1:;
    case 3:;
    case 5:;
    case 7:;
    case 8:;
    case 10:;
    case 12:
      if(d[0]>31)
        return 0;
      else
        return 1;
    case 4:;
    case 6:;
    case 9:;
    case 11:
      if(d[0]>30)
        return 0;
      else
        return 1;
    case 2:
       /*verificando se o ano é bissexto*/
       if(((d[2]%4==0) && (d[2]%100!=0))||(d[2]%400==0))
       {
         if(d[0]>29)
           return 0;
         else
           return 1;
       }
       else
       {
         if(d[0]>28)
           return 0;
         else
           return 1;
       }
    default:
        return 0;
  }

}
int validar_ramal (char ramal[])
{
  /*return 1; Caso Ramal inválido*/
  /*return -1; Caso Ramal válido*/
  int i;
    for(i=0;ramal[i]!='\n';i++)
      if (isdigit (ramal[i])==0)
        return 1;
    return -1;
}
int validar_cpf(char cpf[])
{
  int i, j, digito1 = 0, digito2 = 0;
    if(strlen(cpf) != 11)
        return 0;
    else if((strcmp(cpf,"00000000000") == 0) || (strcmp(cpf,"11111111111") == 0) || (strcmp(cpf,"22222222222") == 0) ||
            (strcmp(cpf,"33333333333") == 0) || (strcmp(cpf,"44444444444") == 0) || (strcmp(cpf,"55555555555") == 0) ||
            (strcmp(cpf,"66666666666") == 0) || (strcmp(cpf,"77777777777") == 0) || (strcmp(cpf,"88888888888") == 0) ||
            (strcmp(cpf,"99999999999") == 0))
        return 0; //se o CPF tiver todos os números iguais ele é inválido.
    else
    {
        //digito 1---------------------------------------------------
        for(i = 0, j = 10; i < strlen(cpf)-2; i++, j--) ///multiplica os números de 10 a 2 e soma os resultados dentro de digito1
            digito1 += (cpf[i]-48) * j;
        digito1 %= 11;
        if(digito1 < 2)
            digito1 = 0;
        else
            digito1 = 11 - digito1;
        if((cpf[9]-48) != digito1)
            return 0; ///se o digito 1 não for o mesmo que o da validação CPF é inválido
        else
        //digito 2--------------------------------------------------
        {
            for(i = 0, j = 11; i < strlen(cpf)-1; i++, j--) ///multiplica os números de 11 a 2 e soma os resultados dentro de digito2
                    digito2 += (cpf[i]-48) * j;
        digito2 %= 11;
        if(digito2 < 2)
            digito2 = 0;
        else
            digito2 = 11 - digito2;
        if((cpf[10]-48) != digito2)
            return 0; ///se o digito 2 não for o mesmo que o da validação CPF é inválido
        }
    }
    return 1;
}
int verificar_nome(char nome[])
{
  /*return 1; Caso campo inválido*/
  /*return 0; Caso campo válido*/
  if ((strlen(nome)==0) || (strcmp(nome,"0")==0))
    return 1;
  else
    return 0;
}
void clsBuffer(void)
{
    char valor;
    while ((valor=getchar())!='\n' && valor !=EOF);
}
/**-------------------------------------------------------*/
/**-----------------------FUNÇÕES BASE--------------------*/
int pesquisar_departamento(FILE *a, int id)
{
  int posicao=0;
  departamento rd;
  fseek(a,0,SEEK_SET);
  /*rewind(a);*/
  while(fread(&rd,sizeof(departamento),1,a)==1)
  {
    if(rd.id==id)
      return posicao;
    else
      posicao++;
  }
  return -1;
}
int pesquisar_funcionario(FILE *a, char mat[])
{
  int posicao=0;
  funcionario rf;
  fseek(a,0,SEEK_SET);
  /*rewind(a);*/
  while(fread(&rf,sizeof(funcionario),1,a)==1)
  {
    if(strcmp(rf.matricula,mat)==0)
      return posicao;
    else
      posicao++;
  }
  return -1;
}
int pesquisar_id_funcionario(FILE *a, long id)
{
  int posicao=0;
  funcionario rf;
  fseek(a,0,SEEK_SET);
  /*rewind(a);*/
  while(fread(&rf,sizeof(funcionario),1,a)==1)
  {
    if(rf.id==id)
      return posicao;
    else
      posicao++;
  }
  return -1;
}
void cadastrar_departamento(FILE *a,FILE *b,FILE *c)
{
  int sair,achou,ger,teste;
  long id;
  /*unsigned short int ramal;*/
  char ramal[10],data[15];
  departamento rd;
  funcionario rf;
  historico_departamento hd;
  do
  {
    printf("\n***********CADASTRO DEPARTAMENTO************\n");

    fseek(b,0,SEEK_END);
    rd.id=ftell(b)/sizeof(departamento)+1;
    printf("\nDepartamento código %ld",rd.id+1);

    do
    {
      printf("\nNome do Departamento :");
      setbuf(stdin,NULL);
      fgets(rd.nome,40,stdin);
      retirar_enter(rd.nome);
      if (verificar_nome(rd.nome)==1)
        printf("\nCampo nome não pode estar vazio");
    }while(verificar_nome(rd.nome)==1);

    fseek(a,0,SEEK_END);
    /* ftell retorna o número de bytes do início do arquivo
    até a posição corrente. Com o ponteiro do arquivo no final do mesmo,
    a expressão ftell(ad)/sizeof(departamento) representa o
    nímero de registros do arquivo*/
    if(ftell(a)/sizeof(funcionario)!=0)
    {
      printf("\nFuncionários Cadastrados\n");
      printf("----------------------------------------\n");
      printf("Código\tNome");
      rewind(a);
      while(fread(&rf,sizeof(funcionario),1,a)==1)
        printf("\n%ld\t%s",rf.id,rf.nome);

      printf("\n\nForneça o id do gerente :");
      scanf("%ld",&rd.id_gerente);
      while(pesquisar_id_funcionario(a,rd.id_gerente)==-1)
      {
        printf("\nFuncionário não cadastrado !!!");
        printf("\nForneça o ID de um funcionário previamente cadastrado :");
        scanf("%ld",&rd.id_gerente);
      }
      fseek(c,0,SEEK_END);
      hd.id_departamento=rd.id;
      hd.id_gerente=rd.id_gerente;
    }
    else
      printf("\nNenhum funcionário cadastrado no momento para ocupar o cargo de gerente !");

    printf("\nSigla do departamento : ");
    setbuf(stdin,NULL);
    fgets(rd.sigla,10,stdin);
    retirar_enter(rd.sigla);
      /*validar ramal*/
      do
      {
        printf("\nNúmero do ramal : ");
        setbuf(stdin,NULL);
        fgets(ramal,10,stdin);
        if(validar_ramal(ramal)==1)
          printf("\nDigite somente números");
      }while(validar_ramal(ramal)==1);
      rd.ramal = atoi(ramal);
      printf("\nRamal número %hu",rd.ramal);
      setbuf(stdin,NULL);

      printf("\n\nInforme a data de criação do departamento: ");
      setbuf(stdin,NULL);
      fgets(data,15,stdin);
      retirar_enter(data);
      while(verificar_data(data)!=1)
      {
        printf("\nData Inválida !!!");
        printf("\nInforme uma data válida : ");
        setbuf(stdin,NULL);
        fgets(data,15,stdin);
        retirar_enter(data);
      }
      strcpy(hd.data,data);

      fseek(c,0,SEEK_END);
      fwrite(&hd,sizeof(historico_departamento),1,c);
      fflush(c);
      fseek(b,0,SEEK_END);
      fwrite(&rd,sizeof(departamento),1,b);
      fflush(b);

      printf("\n*****************************************\n");
      printf("\nCadastrar novo departamento\n1- Continuar 2- Sair : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
  }while(sair !=1);
}
void cadastrar_funcionario(FILE *a,FILE *b)
{
  int sair,achou,posicao;
  long id;
  char mat[10],cpf[20],aux[10],data[15],numero[20],nome[60];
  funcionario rf;
  departamento rd;
  /*verificando se o arquivo está vazio*/
  fseek(b,0,SEEK_END);
  /* ftell retorna o número de bytes do início do arquivo
  até a posição corrente. Com o ponteiro do arquivo no final do mesmo,
  a expressão ftell(ad)/sizeof(departamento) representa o
  nímero de registros do arquivo*/
  if(ftell(b)/sizeof(departamento)==0)
    printf("\n\nNão há nenhum departamento cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\t******************CADASTRO DE FUNCIONÁRIO********************\n");
      fseek(a,0,SEEK_END);
      rd.id=ftell(a)/sizeof(funcionario)+1;
      printf("\nFuncionário código %ld",rd.id);
      do
      {
        printf("\nMatrícula:");
        setbuf(stdin,NULL);
        fgets(mat,10,stdin);
        retirar_enter(mat);
        if(pesquisar_funcionario(a,mat)!=-1)
          printf("\nMatrícula repetida !!!");
      }while (pesquisar_funcionario(a,mat)!=-1);
      strcpy(rf.matricula,mat);

      do
      {
        printf("\nNome do funcionário:");
        setbuf(stdin,NULL);
        fgets(nome,60,stdin);
        retirar_enter(nome);
      }while(verificar_nome(nome)==1);
      strcpy (rf.nome,nome);


      printf("\n\nInforme a data de nascimento: ");
      setbuf(stdin,NULL);
      fgets(data,15,stdin);
      retirar_enter(data);
      while(verificar_data(data)!=1)
      {
        printf("\nData Inválida !!!");
        printf("\nInforme uma data válida : ");
        setbuf(stdin,NULL);
        fgets(data,15,stdin);
        retirar_enter(data);
      }
      strcpy(rf.data_nascimento,data);

      fflush(stdin);
      printf("\nCPF :");
      setbuf(stdin,NULL);
      fgets(cpf,20,stdin);
      retirar_enter(cpf);
      while(validar_cpf(cpf)==0)
      {
        printf("\nCPF INVÁLIDO !!!");
        printf("\nForneça o CPF corretamente:");
        setbuf(stdin,NULL);
        fgets(cpf,20,stdin);
        retirar_enter(cpf);
      }
      strcpy(rf.CPF,cpf);
      do
      {
        printf("\nDepartamentos Cadastrados\n");
        printf("----------------------------------------\n");
        printf("Código\tNome");
        rewind(b);/*posicionando no início do arquivo*/
        while(fread(&rd,sizeof(departamento),1,b)==1)
          printf("\n%ld\t%s",rd.id,rd.nome);
        printf("\n\nCódigo do departamento:");
        scanf("%ld",&rf.id_departamento);
        achou=pesquisar_departamento(b,rf.id_departamento);
        if(achou==-1)
          printf("\nCódigo de Departamento Inexistente!!");
      }while(achou==-1);
      do {
        printf("\nSalário : ");
        scanf("%f",&rf.salario);
        if(rf.salario<=0)
          printf("\nValor inválido");
      } while(rf.salario<=0);

      printf("\n------------------ENDEREÇO-----------------\n");
      printf("\nRua : ");
      setbuf(stdin,NULL);
      fgets(rf.rua,40,stdin);
      retirar_enter(rf.rua);
      printf("\nBairro : ");
      setbuf(stdin,NULL);
      fgets(rf.bairro,30,stdin);
      retirar_enter(rf.bairro);
      do
      {
        printf("\nNúmero : ");
        setbuf(stdin,NULL);
        fgets(numero,20,stdin);
        retirar_enter(numero);
        if (validar_ramal(numero)!=1)
          printf("\nForneça apenas números");
      }while(validar_ramal(numero)!=1);
      rf.numero=atoi(numero);

      printf("\nComplemento : ");
      setbuf(stdin,NULL);
      fgets(rf.complemento,30,stdin);
      retirar_enter(rf.complemento);
      printf("\nCidade :");
      setbuf(stdin,NULL);
      fgets(rf.cidade,40,stdin);
      retirar_enter(rf.cidade);

      do{
      printf("\nSigla do estado :");
      setbuf(stdin,NULL);
      fgets(aux,10,stdin);
      retirar_enter(aux);
        if (strlen(aux)!=2)
            printf("\nSigla inválida");
      }while(strlen(aux)!=2);
      strcpy(rf.uf,aux);

      do{
      printf("\nCEP :");
      setbuf(stdin,NULL);
      fgets(aux,10,stdin);
      retirar_enter(aux);
        if (strlen(aux)!=8)
          printf("\nCep inválido");
      }while(strlen(aux)!=8);
      strcpy(rf.CEP,aux);

      printf("\nEmail :");
      setbuf(stdin,NULL);
      fgets(rf.email,40,stdin);
      //----------------------------------------------------------------------

      fseek(a,0,SEEK_END);
      fwrite(&rf,sizeof(funcionario),1,a);
      fflush(a);
      printf("\n*************************************************************\n");
      printf("\nDeseja Sair? 1-Sim  2-Não : ");
      scanf("%d",&sair);
      if(sair!=1)
      system("clear||cls");
    }while(sair!=1);
  }
}
void alterar_funcionario(FILE *a,FILE *ad, FILE *hfun)
{
  int sair,posicao,achou,cod,int_aux;
  char cpf[11],mat[10],aux[20],data[15],nome[60],numero[20];
  funcionario rf;
  departamento rd;
  historico_funcionario hf;
  /*verificando se o arquivo está vazio*/
  fseek(a,0,SEEK_END);
  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\n**********************Alterar Dados do Funcionario***********************");
      printf("\nForneça a matricula:");
      setbuf(stdin,NULL);
      fgets(mat,10,stdin);
      retirar_enter(mat);
      posicao=pesquisar_funcionario(a,mat);
      if(posicao!=-1)
      {
        fseek(a,0,SEEK_SET);
        while(fread(&rf,sizeof(funcionario),1,a)==1)
          if(strcmp(rf.matricula,mat)==0)
          {
            int_aux=rf.id;
            printf("\nFuncionario %s",rf.nome);
            cod=rf.id_departamento;
            strcpy(nome,rf.nome);
          }
          rf.id=int_aux;
          strcpy(rf.nome,nome);
          strcpy(rf.matricula,mat);

          printf("\nData de nascimento:");
          setbuf(stdin,NULL);
          fgets(data,15,stdin);
          retirar_enter(data);
          while(verificar_data(data)!=1)
          {
            printf("\nData Inválida !!!");
            printf("\nForneça uma data válida :");
            setbuf(stdin,NULL);
            fgets(data,15,stdin);
            retirar_enter(data);
          }
          strcpy(rf.data_nascimento,data);


          fflush(stdin);
          printf("\nCPF :");
          setbuf(stdin,NULL);
          fgets(cpf,20,stdin);
          retirar_enter(cpf);
          while(validar_cpf(cpf)==0)
          {
            printf("\nCPF INVÁLIDO !!!");
            printf("\nForneça o CPF corretamente:");
            setbuf(stdin,NULL);
            fgets(cpf,20,stdin);
            retirar_enter(cpf);
          }
          strcpy(rf.CPF,cpf);
          do
          {
            printf("\nDepartamentos Cadastrados\n");
            printf("----------------------------------------\n");
            printf("Código\tNome");
            rewind(ad);/*posicionando no início do arquivo*/
            while(fread(&rd,sizeof(departamento),1,ad)==1)
              printf("\n%ld\t%s",rd.id,rd.nome);
            printf("\n\nCódigo do departamento:");
            scanf("%ld",&rf.id_departamento);
            achou=pesquisar_departamento(ad,rf.id_departamento);
            if(achou==-1)
              printf("\nCódigo de Departamento Inexistente!!");
          }while(achou==-1);
          do {
            printf("\nSalário : ");
            scanf("%f",&rf.salario);
            if(rf.salario<=0)
              printf("\nValor inválido");
          } while(rf.salario<=0);

          printf("\n------------------ENDEREÇO-----------------\n");
          printf("\nRua : ");
          setbuf(stdin,NULL);
          fgets(rf.rua,40,stdin);
          retirar_enter(rf.rua);
          printf("\nBairro : ");
          setbuf(stdin,NULL);
          fgets(rf.bairro,30,stdin);
          retirar_enter(rf.bairro);
          do
          {
            printf("\nNúmero : ");
            setbuf(stdin,NULL);
            fgets(numero,20,stdin);
            retirar_enter(numero);
            if (validar_ramal(numero)!=1)
              printf("\nForneça apenas números");
          }while(validar_ramal(numero)!=1);
          rf.numero=atoi(numero);

          printf("\nComplemento : ");
          setbuf(stdin,NULL);
          fgets(rf.complemento,30,stdin);
          retirar_enter(rf.complemento);
          printf("\nCidade :");
          setbuf(stdin,NULL);
          fgets(rf.cidade,40,stdin);
          retirar_enter(rf.cidade);

          do{
          printf("\nSigla do estado :");
          setbuf(stdin,NULL);
          fgets(aux,10,stdin);
          retirar_enter(aux);
            if (strlen(aux)!=2)
                printf("\nSigla inválida");
          }while(strlen(aux)!=2);
          strcpy(rf.uf,aux);

          do{
          printf("\nCEP :");
          setbuf(stdin,NULL);
          fgets(aux,10,stdin);
          retirar_enter(aux);
            if (strlen(aux)!=8)
              printf("\nCep inválido");
          }while(strlen(aux)!=8);
          strcpy(rf.CEP,aux);

          printf("\nEmail :");
          setbuf(stdin,NULL);
          fgets(rf.email,40,stdin);
          //----------------------------------------------------------------------

          fseek(a,0,SEEK_END);
          fwrite(&rf,sizeof(funcionario),1,a);
          fflush(a);
      }
      else
        printf("\nMatricula inexistente!!!");

      printf("\n***************************************");
      printf("\n\nDeseja sair? 1-Sim 2-Não : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void alterar_departamento(FILE *a,FILE *b,FILE *c)
{
  int sair,posicao;
  long id;
  char mat[10],data[15];
  funcionario rf;
  departamento rd;
  historico_funcionario hf;
  fseek(a,0,SEEK_END);
  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\nForneça a matricula do funcionário :");
      setbuf(stdin,NULL);
      fgets(mat,10,stdin);
      retirar_enter(mat);
      posicao=pesquisar_funcionario(a,mat);
      if(posicao!=-1)
      {
        printf("********************MUDANÇA DE DEPARTAMENTO*************************");
        printf("\nDepartamentos Cadastrados\n\n");
        printf("Código\tNome");
        rewind(b);/*posicionando no início do arquivo*/
        while(fread(&rd,sizeof(departamento),1,b)==1)
        printf("\n%ld\t%s",rd.id,rd.nome);
        rewind(a);
        while(fread(&rf,sizeof(funcionario),1,a)==1)
        {
          if(strcmp(rf.matricula,mat)==0)
          {
            printf("\n\n%s está cadastrado no departamento %ld",rf.nome,rf.id_departamento);
            printf("\n\n\nForneça o novo departamento do funcionário %s :",rf.nome);
            scanf("%ld",&id);
            while(pesquisar_departamento(b,id)==-1)
            {
              printf("\nDepartamento Inexistente !!!\nInforme um departamento válido :");
              scanf("%ld",&id);
            }
            rf.id_departamento=id;
            fseek(c,0,SEEK_END);
            hf.id_funcionario=rf.id;
            hf.id_departamento=rf.id_departamento;
            do
            {
            printf("\nInforme a data da mudança : ");
            setbuf(stdin,NULL);
            fgets(data,15,stdin);
            retirar_enter(data);
              if (verificar_data(data)!=1)
                printf("\nData incorreta");
            }while(verificar_data(data)!=1);

            strcpy(hf.data,data);
            fwrite(&hf,sizeof(historico_funcionario),1,c);
            fflush(c);
            fseek(a,sizeof(funcionario)*(posicao),SEEK_SET);
            fwrite(&rf,sizeof(funcionario),1,a);
            fflush(a);
            printf("\n\n\t\tAlteração realizada com sucesso !");
            printf("\n****************************************************************\n");
          }
        }
      }
      else
        printf("\nMatrícula inexistente!!!");
      printf("\n***************************************");
      printf("\nDeseja sair ? 1 - Sim   2 - Não : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void alterar_gerente(FILE *a,FILE *b,FILE *c)
{
  int sair,posicao;
  long id,cod;
  char mat[10];
  funcionario rf;
  departamento rd;
  historico_departamento hd;
  fseek(a,0,SEEK_END);
  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNão há nenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\n**********************ALTERAÇÃO DE GERENTE**********************");
      printf("\n-----DEPARTAMENTOS CADASTRADOS-----\n");
      rewind(b);
      while(fread(&rd,sizeof(departamento),1,b)==1)
        printf("\n%ld\t%s",rd.id,rd.nome);

      printf("\n\nForneça o ID do departamento:");
      scanf("%ld",&id);
      posicao=pesquisar_departamento(b,id);
        if(posicao!=-1)
        {
          fseek(b,0,SEEK_SET);
          while(fread(&rd,sizeof(departamento),1,b)==1)
          {
            if(rd.id==id)
            {
              rewind(a);
              printf("\nFuncionários Cadastrados\n");
              while(fread(&rf,sizeof(funcionario),1,a)==1)
                printf("\n%ld\t%s",rf.id,rf.nome);
              do{
                printf("\n\nID do novo gerente do departamento %s :",rd.nome);
                scanf("%ld",&cod);
                if (pesquisar_id_funcionario(a,cod)==-1)
                  printf("Funcionario Inexistente");
              }while(pesquisar_id_funcionario(a,cod)==-1);
              rd.id_gerente=cod;

              fseek(c,0,SEEK_END);
              hd.id_departamento=rd.id;
              hd.id_gerente=rd.id_gerente;

              printf("\nInforme a data da mudança : ");
              setbuf(stdin,NULL);
              fgets(hd.data,11,stdin);
              retirar_enter(hd.data);
              while(verificar_data(hd.data)!=1)
              {
                printf("\nData inválida ! \nForneça novamente : ");
                setbuf(stdin,NULL);
                fgets(hd.data,11,stdin);
                retirar_enter(hd.data);
              }
            }
          }

          fwrite(&hd,sizeof(historico_departamento),1,c);
          fflush(c);
        }
        else
          printf("\nDepartamento inexistente!!!");

      printf("\n---------------------------------------");
      printf("\n\nDeseja sair ? 1-Sim 2-Não : ");
      scanf("%d",&sair);
      if(sair!=1);
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void consultar_funcionario(FILE *a, FILE *b)
{
  int sair,posicao;
  char mat[10];
  funcionario rf;
  departamento rd;
  fseek(a,0,SEEK_END);
  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNão há nenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\n*****************CONSULTA FUNCIONÁRIO******************");
      printf("\nForneça a matricula :");
      setbuf(stdin,NULL);
      fgets(mat,10,stdin);
      retirar_enter(mat);
      posicao=pesquisar_funcionario(a,mat);
      if(posicao!=-1)
      {
        fseek(a,0,SEEK_SET);
        /*rewind(a);*/
        while(fread(&rf,sizeof(funcionario),1,a)==1)
        {
          if(strcmp(rf.matricula,mat)==0)
          {
            printf("\n------ DADOS DO FUNCIONÀRIO ------\n");
            printf("\nCódigo %ld",rf.id);
            printf("\nMatricula : %s",rf.matricula);
            printf("\nNome : %s",rf.nome);
            printf("\nData de Nascimento : %s",rf.data_nascimento);
            printf("\nCPF : %s",rf.CPF);
            printf("\nId Departamento : %ld",rf.id_departamento);
            rewind(b);
            while(fread(&rd,sizeof(departamento),1,b)==1)
              if(rd.id==rf.id_departamento)
                printf("\nDepartamento %s",rd.nome);
            printf("\nSalário : %.2f",rf.salario);
            printf("\nRua : %s",rf.rua);
            printf("\nBairro : %s",rf.bairro);
            printf("\nNumero : %d",rf.numero);
            printf("\nComplemento : %s",rf.complemento);
            printf("\nCidade : %s",rf.cidade);
            printf("\nEstado : %s",rf.uf);
            printf("\nCEP : %s",rf.CEP);
            printf("\nEmail : %s",rf.email);
          }
        }
      }
      else
        printf("\nMatricula inexistente!!!");
      printf("\n**************************************");
      printf("\nDeseja sair ? 1-Sim   2-Não : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void folha_pagamento(FILE *a)
{
  int i;
  funcionario rf;
  printf("**************************************FOLHA DE PAGAMENTO****************************************");
  printf("\nMatricula\t\tNome\t\t\t\t\tSalario");
  fseek(a,0,SEEK_SET);
  while(fread(&rf,sizeof(funcionario),1,a)==1)
    printf("\n\n%s\t\t\t%s\t\t\t\t\t%.2f",rf.matricula,rf.nome,rf.salario);
  printf("\n\n\n*********************************************************************************************\n\n");
}
void alterar_salario(FILE *a ,FILE *b)
{
  int posicao,sair,x;
  long id;
  unsigned short int mes,ano;
  char mat[10],aux[20];
  float novo_salario;
  funcionario rf;
  historico_salario hs;
  fseek(a,0,SEEK_END);
  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNão há nenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      printf("\n******************ALTERAÇÃO DE SALÁRIO********************");
      printf("\nForneça a matricula do(a) funcionario(a) :");
      setbuf(stdin,NULL);
      fgets(mat,10,stdin);
      retirar_enter(mat);
      posicao=pesquisar_funcionario(a,mat);
      if(pesquisar_funcionario(a,mat)!=-1)
      {
        fseek(a,sizeof(funcionario)*posicao,SEEK_SET);
        while(fread(&rf,sizeof(funcionario),1,a)==1)
          if(strcmp(rf.matricula,mat)==0)
          {
            printf("\nNovo salário do funcionário(a) %s:",rf.nome);
            scanf("%f",&rf.salario);
            novo_salario=rf.salario;
            id=rf.id;
            fseek(b,sizeof(historico_salario),SEEK_END);
            do
            {
              x=0;
              printf("\nMês do aumento :");
              setbuf(stdin,NULL);
              fgets(aux,20,stdin);
              retirar_enter(aux);
              mes=atoi(aux);
              if(strlen(aux)<1 || strlen(aux)>2 || mes<1 || mes>12)
              {
                  printf("\nMês Inválido !!!");
                  x=1;
              }
            }while(x==1);
            hs.mes=mes;
            do
            {
              x=0;
              printf("\nAno do aumento :");
              setbuf(stdin,NULL);
              fgets(aux,15,stdin);
              retirar_enter(aux);
              ano=atoi(aux);
              if(strlen(aux)!=4 || ano<1960)
              {
                printf("\nAno Inválido !!!");
                x=1;
              }
            }while(x==1);
            hs.id_funcionario=id;
            hs.ano=ano;
            hs.salario=rf.salario;
            fseek(b,0,SEEK_END);
            fwrite(&hs,sizeof(historico_salario),1,b);
            fflush(b);
            fseek(a,sizeof(funcionario)*(posicao),SEEK_SET);
            fwrite(&rf,sizeof(funcionario),1,a);
            fflush(a);
            printf("\nSalário modificado com sucesso !!!");
          }
      }
      else
        printf("\nMatrícula Inexistente !!!");


      printf("\n*******************************************");
      printf("\nDeseja sair ? 1-Sim 2-Não : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void relatorio_funcionarios_departamento(FILE *a,FILE *b)
{
  int sair;
  long cod;
  float soma;
  funcionario rf;
  departamento rd;

  fseek(a,0,SEEK_END);

  if(ftell(a)/sizeof(funcionario)==0)
    printf("\n\nNão há nenhum funcionário cadastrado!!\n\n");
  else
  {
    do
    {
      fseek(b,0,SEEK_SET);
      while(fread(&rd,sizeof(departamento),1,b)==1)
      {
        cod=rd.id;
        printf("\n*********************************************************\n");
        printf("\n           Código do departamento : %ld",rd.id);
        printf("\n           Nome do departamento : %s",rd.nome);
        printf("\n*********************************************************\n");
        printf("\nMatricula\tNome\t\t\tSalário\n");
        fseek(a,0,SEEK_SET);
        soma=0;
        while(fread(&rf,sizeof(funcionario),1,a)==1)
          if(rf.id_departamento==cod)
          {
            printf("\n%s",rf.matricula);
            printf("\t\t%s",rf.nome);
            printf("\t\t\t%.2f",rf.salario);
            soma+=rf.salario;
          }
        printf("\n\n\nTotal da folha do departamento %s : %.2f",rd.nome,soma);
        printf("\n\n*********************************************************\n");
      }
      printf("\n***************************************");
      printf("\nDeseja sair ?  1-Sim 2-Não : ");
      scanf("%d",&sair);
      if(sair!=1)
        system("clear||cls");
    }while(sair!=1);
  }
  system("clear||cls");
}
void historico_salario_periodo(FILE *a,FILE *b)
{
  int sair;
  long id;
  unsigned short int mes_inicio,mes_final,ano_inicio,ano_final;
  char mat[10],nome[60];
  funcionario rf;
  historico_salario hs;
  do
  {
    printf("\nForneça a matricula do funcionário : ");
    setbuf(stdin,NULL);
    fgets(mat,10,stdin);
    retirar_enter(mat);
    while(pesquisar_funcionario(a,mat)==-1)
    {
      printf("\nMatricula Inexistente !!!\nForneça uma matricula : ");
      setbuf(stdin,NULL);
      fgets(mat,10,stdin);
      retirar_enter(mat);
    }
    printf("\n********************* HISTÓRICO DE SALÁRIO ************************");

    printf("\nMês início : ");
    scanf("%hu",&mes_inicio);
    while(mes_inicio<1 || mes_inicio >12)
    {
        printf("\nMÊS INVÁLIDO !");
        printf("\nMês início : ");
        scanf("%hu",&mes_inicio);
    }
    printf("\nMês Final : ");
    scanf("%hu",&mes_final);
    while(mes_final<1 || mes_final >12)
    {
        printf("\nMÊS INVÁLIDO !");
        printf("\nMês Final : ");
        scanf("%hu",&mes_final);
    }
    printf("\nAno início : ");
    scanf("%hu",&ano_inicio);
    while(ano_inicio<1960)
    {
      printf("\nANO INVÁLIDO !");
      printf("\nAno início : ");
      scanf("%hu",&ano_inicio);
    }
    printf("\nAno Final : ");
    scanf("%hu",&ano_final);
    rewind(a);
    while(fread(&rf,sizeof(funcionario),1,a)==1)
      if(strcmp(rf.matricula,mat)==0)
      {
        id=rf.id;
        strcpy(nome,rf.nome);
      }
    printf("\n***********************************************************************************\n");
    printf("\n\tHISTÓRICO SALÁRIO ENTRE %hu/%hu E %hu/%hu",mes_inicio,ano_inicio,mes_final,ano_final);
    printf("\n\t\tFuncionário(a) %s \n",nome);
    printf("\n***********************************************************************************\n");
    printf("\n\tMês   Ano\tSalário");
    rewind(b);
    while(fread(&hs,sizeof(historico_salario),1,b)==1)
    {
      if(hs.id_funcionario==id)
      {
        if(hs.ano>=ano_inicio && hs.ano<=ano_final)
        {
          if(hs.ano==ano_inicio && hs.mes>=mes_inicio || hs.ano==ano_final && hs.mes<=mes_final || hs.ano>ano_inicio && hs.ano<ano_final )
            printf("\n\t%hu / %hu\t%.2f",hs.mes,hs.ano,hs.salario);
        }
      }
    }
    printf("\n*************************************************************************\n");
    printf("\n\n\n***********************************");
    printf("\nDeseja sair ? 1-Sim  2-Não : ");
    scanf("%d",&sair);
    if(sair!=1)
      system("clear||cls");
  }while(sair!=1);
  system("clear||cls");
}
void gerente_departamento(FILE *a,FILE *b,FILE *c)
{
    int sair,achou;
    long cod,id;
    funcionario rf;
    departamento rd;
    historico_departamento hd;
    do
    {
      do
      {
        printf("\nDepartamentos Cadastrados\n");
        printf("Código\tNome");
        rewind(b);/*posicionando no início do arquivo*/
        while(fread(&rd,sizeof(departamento),1,b)==1)
          printf("\n%ld\t%s",rd.id,rd.nome);
        printf("\nForneça o código do departamento:");
        scanf("%ld",&cod);
        achou=pesquisar_departamento(b,cod);
        if(achou==-1)
          printf("\nCódigo de Departamento Inexistente!!");
        else
        {
          fseek(b,sizeof(departamento)*achou,SEEK_SET);/*posicionando no início do arquivo*/
          fread(&rd,sizeof(departamento),1,b);
          printf("\n-----------------------------------------------------------------------\n");
          printf("\tHistórico Gerentes do departamento %s",rd.nome);
          printf("\n-----------------------------------------------------------------------\n");
          rewind(c);/*posicionando no início do arquivo*/
          while(fread(&hd,sizeof(historico_departamento),1,c)==1)
            if(hd.id_departamento==cod)
            {
              id=hd.id_gerente;
              rewind(a);/*posicionando no início do arquivo*/
              while(fread(&rf,sizeof(funcionario),1,a)==1)
                if(rf.id==id)
                {
                  printf("\n\nMatrícula : %s",rf.matricula);
                  printf("\nNome : %s",rf.nome);
                  printf("\nData de Nascimento : %s",rf.data_nascimento);
                  printf("\nCPF : %s",rf.CPF);
                  printf("\nId Departamento : %ld",rf.id_departamento);
                  printf("\nSalário : %.2f",rf.salario);
                  printf("\nRua : %s",rf.rua);
                  printf("\nBairro : %s",rf.bairro);
                  printf("\nNúmero : %d",rf.numero);
                  printf("\nComplemento : %s",rf.complemento);
                  printf("\nCidade : %s",rf.cidade);
                  printf("\nUF : %s",rf.uf);
                  printf("\nCEP : %s",rf.CEP);
                  printf("\nEmail : %s",rf.email);
                  printf("\n****************************************************************\n");
                }
            }
        }
      }while(achou==-1);
      printf("\n***************************************");
      printf("\n\nDeseja sair ?  1-Sim  2-Não :");
      scanf("%d",&sair);
      if(sair!=1)
      system("clear||cls");

    }while(sair!=1);
  system("clear||cls");
}

/**-------------------------------------------------------*/
int main()
{
  FILE *af;
  FILE *ad;
  FILE *hfun;
  FILE *hdep;
  FILE *hsal;
  int opcao,upDep=-1;
  setlocale(LC_ALL,"portuguese");
  af = fopen("funcionario.dat","rb+");
  ad = fopen("departamento.dat","rb+");
  hfun = fopen("hfun.dat","rb+");
  hdep = fopen("hdep.dat","rb+");
  hsal = fopen("hsal.dat","rb+");
  if (ad==NULL)
    ad=fopen("departamento.dat","wb+");
  if (ad==NULL)
    printf("\nErro na abertura do arquivo");
  else
    af=fopen("funcionario.dat","rb+");
  if(af==NULL)
    af=fopen("funcionario.dat","wb+");
  if(af==NULL)
    printf("\nErro na abertura do arquivo");
  else
    hfun=fopen("hfun.dat","rb+");
  if(hfun==NULL)
    hfun=fopen("hfun.dat","wb+");
  if(hfun==NULL)
    printf("\nErro na abertura do arquivo");
  else
    hdep=fopen("hdep.dat","rb+");
  if(hdep==NULL)
    hdep=fopen("hdep.dat","wb+");
  if(hdep==NULL)
    printf("\nErro na abetura do arquivo");
  else
    hsal=fopen("hsal.dat","rb+");
  if(hsal==NULL)
    hsal=fopen("hsal.dat","wb+");
  if(hsal==NULL)
    printf("\nErro na abertura do arquivo");
  else
    do
    {
      printf("*************CONTROLE DE FUNCIONÁRIOS*************");
      printf("\n 1 - Cadastro de Departamento");
      printf("\n 2 - Cadastro de Funcionário");
      printf("\n 3 - Alterar Funcionário");
      printf("\n 4 - Alterar Departamento Funcionário");
      printf("\n 5 - Alterar o Gerente de um Funcionário");
      printf("\n 6 - Consulta Funcionário Matrícula");
      printf("\n 7 - Gerar Folha de Pagamento");
      printf("\n 8 - Alterar o Salário de um Funcionário");
      printf("\n 9 - Relatório de funcionários por departamento");
      printf("\n 10 - Histórico salário em um período");
      printf("\n 11 - Gerente de um departamento");
      printf("\n 12 - Fechar");
      printf("\n**************************************************");
      printf("\n Informe sua opção: ");

      scanf("%d",&opcao);

      system("clear||cls");

      switch(opcao)
      {
        case 1:
          cadastrar_departamento(af,ad,hdep);
          break;
        case 2:
          cadastrar_funcionario(af,ad);
          break;
        case 3:
          alterar_funcionario(af,ad,hfun);
          break;
        case 4:
          alterar_departamento(af,ad,hfun);
          break;
        case 5:
          alterar_gerente(af,ad,hdep);
          break;
        case 6:
          consultar_funcionario(af,ad);
          break;
        case 7:
          folha_pagamento(af);
          break;
        case 8:
          alterar_salario(af,hsal);
          break;
        case 9:
          relatorio_funcionarios_departamento(af,ad);
          break;
        case 10:
          historico_salario_periodo(af,hsal);
          break;
        case 11:
          gerente_departamento(af,ad,hdep);
          break;
      }
    }while(opcao!=12);
    printf("\n****** PARA CONTINUAR CADASTRADANDO INCIE NOVAMENTE O PROGRAMA ******\n\n");
  fclose(af);
  fclose(ad);
  fclose(hfun);
  fclose(hdep);
  fclose(hsal);
return 0;
}

