#include <stdio.h>
typedef struct {
    int matricula;
    char nome[60];
    float salario;
}TFuncionario;

void ler(TFuncionario *fun){
    printf ("\nForneça a Matrícula: ");
    scanf ("%d",&fun->matricula);
    setbuf(stdin,NULL);
    printf("\nForneça o nome:");
    fgets(fun->nome, 60, stdin);
    setbuf(stdin,NULL);
    printf ("\nForneça o salário: ");
    //scanf ("%f", &(*fun).salario);
    scanf ("%f", &fun->salario);
}
int main (){
    TFuncionario rf;
    ler(&rf);
    printf ("\nMatricula= %d", rf.matricula);
    printf ("\nNome= %s", rf.nome);
    printf ("\nSalario= %.2f", rf.salario);
return 0;
}
