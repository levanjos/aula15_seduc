import static java.lang.IO.readln;

void main() {
    int alunos = 1; //valor inicial
    while(alunos <= 4){
        IO.print("Digite o nome do " + alunos + "º aluno: ");
        String nome = readln();

        float soma_notas = 0;;
        int notas =  1;
        while (notas <= 4){
            IO.println("\n Digite a " + notas + "º nota: ");
            float nota_bimestral = Float.parseFloat(readln());

            soma_notas = soma_notas + nota_bimestral;
            notas = notas + 1;
        }
        float media = soma_notas / 4;
        alunos = alunos + 1;

        if(media >= 7){
            IO.print("Média: " + media + ", Situação = Aprovado\n");
        }else if (media <= 5){
            IO.print("Média: " + media + ", Situação = Reprovado\n");
        }else {
            IO.print("Média: " + media + ", Situação = Recuperação\n");
        }
    }
}
