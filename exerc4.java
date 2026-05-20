import static java.lang.IO.*;
void main() {
    int soma = 0;

    for(int i = 3; i <= 100; i += 3){
        println("Multiplos: " + i);
        soma += i;
    }
    println("Soma total: " + soma);
}