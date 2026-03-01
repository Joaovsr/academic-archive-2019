#include <math.h>
#include "biblioteca.h"
int calculaRaizes(float a,float b ,float c ,float *r1,float *r2){
    float delta;
    if (a!=0){/*if(a)*/
        delta= b*b-4*a*c;
        if (delta>=0){
            *r1=(-b+sqrt(delta))/(2*a);
            *r2=(-b-sqrt(delta))/(2*a);
            return 1;
        }else
            return 0;
    }else
        return 0;

}
