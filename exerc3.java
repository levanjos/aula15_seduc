import static java.lang.IO.*;
void main() {

    float valor = 0;
    float opcao = 1;

    while (opcao != 0){
        opcao = Float.parseFloat(readln("Digite o valor do produto (ou 0 pra finalizar): "));
        valor += opcao;
    }
    println("Compra finalizada!");
    println("Valor total da compra: R$ " + valor);
}