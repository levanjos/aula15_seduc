import static java.lang.IO.*;
void main() {
    int votosJoao = 0;
    int votosMaria = 0;
    int votosNulos = 0;

    for (int i = 1; i <= 10; i++){
        println("Eleição - n° " + i);
        println("1 - João | 2 - Maria | Qualquer outro - Nulo");

        int voto = Integer.parseInt(readln("Digite o seu voto: "));

        if (voto == 1){
            votosJoao ++;
        }else if (voto == 2){
            votosMaria ++;
        }else {
            votosNulos ++;
        }

    }
    println("-----Resultado da Eleição-----");
    println("Votos de João: " + votosJoao);
    println("Votos de Maria: " + votosMaria);
    println("Votos nulos: " + votosNulos);

    if(votosJoao > votosMaria){
        println("João venceu!");
    }else if (votosMaria > votosJoao){
        println("Maria venceu!");
    }else {
        println("Empate!");
    }
}