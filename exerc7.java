import static java.lang.IO.*;
void main() {
    float saldo = 500.00f;
    int opcao = -1;

    while (opcao != 0) {
        println("---Caixa Eletrônico---");
        println("1 - Saque");
        println("2 - Depósito");
        println("3 - Saldo");
        println("0 - Sair");

        opcao = Integer.parseInt(readln("Escolha uma opção: "));

        if (opcao == 1) {
            float valorSaque = Float.parseFloat(readln("Digite o valor do saque: R$"));

            if (valorSaque <= 0) {
                println("Valor de saque inválido!!");
            } else if (valorSaque > saldo) {
                println("Valor negado! Saldo insulficiente!  ");
                println("Saldo atual: R$ " + saldo);
            } else {
                saldo -= valorSaque;
                println("Saque de R$" + valorSaque + " Realizado com sucesso");
                println("Saque atual: R$ " + saldo);
            }
        } else if (opcao == 2) {
            float valorDeposito = Float.parseFloat(readln("Digite o valor do depósito: R$  "));

            if (valorDeposito <= 0) {
                println("Erro!! Nenhum valor encontrado para depósito");
                println("Saldo atual: R$ " + saldo);
            } else {
                saldo += valorDeposito;
                println("Depósito realizado com sucesso!!");
                println("Saldo atual: R$ " + saldo);
            }
        } else if (opcao == 3) {
            println("Saldo atual: R$ " + saldo);

        } else if (opcao == 0) {
            println("Sessão encerrada!!");
        } else {
            println("Opção inválida!! Por favor escolha uma opção do menu!!");
        }
    }
}