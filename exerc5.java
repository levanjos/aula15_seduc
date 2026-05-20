import static java.lang.IO.*;
void main() {
    float soma = 0f;
    float media = 0f;
    float maior = Integer.MIN_VALUE;
    float menor = Integer.MAX_VALUE;
    float soma_pares = 0;
    float soma_impares = 0;

    for(int i = 1; i <= 10; i++){
        int num = Integer.parseInt(readln("Digite um número: "));
        soma = soma + num;
        if(num > maior){
            maior = num;
        }
        if(num < menor){
            menor = num;
        }
        if(num % 2 == 0){
            soma_pares += num;
        }else {
            soma_impares += num;
        }
        if(i % 2 == 0){
        }
    }
    media = soma / 10;
    println("Soma = " + soma);
    println("Média = " + media);
    println("Maior = " + maior);
    println("Menor = " + menor);
    println("Soma dos pares: " + soma_pares);
    println("Soma dos impares: " + soma_impares);
}