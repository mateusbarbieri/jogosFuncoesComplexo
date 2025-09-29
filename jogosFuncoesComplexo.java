import java.util.Scanner;
import java.util.Random;

public class jogosFuncoesComplexo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int vidaHeroi = 60;
        int vidaMonstro = 50;
        int pocao = 2;
        int xp = 0;
        boolean especialDisponivel = true;
        boolean defendendo = false ;


        // História inicial
        System.out.println("Era uma vez em um reino distante...");
        System.out.println("Um jovem herói chamado Taffeson foi escolhido para enfrentar um terrível monstro.");
        System.out.println("O destino do vilarejo depende de sua coragem e de suas escolhas!");
        System.out.println("Prepare-se para a batalha! \n");

        System.out.println("Bem-vindo ao RPG das Funções!");
        System.out.println("Ajude Taffeson a derrotar o monstro para salvar o vilarejo.\n");

        while (vidaHeroi > 0 && vidaMonstro > 0) {
            System.out.println("\n❤ Vida de Taffeson: " + vidaHeroi + " | 🐉 Vida do Monstro: " + vidaMonstro);
            System.out.println("🎒 Poções restantes: " + pocao);
            System.out.println("Escolha sua ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar Poção");
            System.out.println("3 - Defender");
            System.out.println("4 - Poder Especial");
            System.out.println("5 - Fugir");

            int escolha = sc.nextInt();

            if (escolha == 1) {
                // TODO: chamar a função atacar()

                vidaMonstro = atacar(vidaMonstro, rand);
            } else if (escolha == 2) {
                // TODO: chamar a função usarPocao()
                vidaHeroi = usarPocao(vidaHeroi, pocao);
                if (pocao > 0) pocao--; // só gasta se tinha

            } else if (escolha == 3) {
                defendendo = defender();

            } else if (escolha == 4) {
                // TODO: chamar a função poderEspecial()
                if (especialDisponivel) {
                    vidaMonstro = poderEspecial(vidaMonstro);
                    especialDisponivel = false;
                } else {
                    System.out.println("❌ O poder especial já foi usado!");
                }
            } else if (escolha == 5) {
                // TODO: chamar a função fugir()
                fugir();
                return;
            } else {
                System.out.println("Opção inválida!");
                continue;
            }

            // Turno do monstro
            //TODO leve essa logica para uma função chamada Ataque de Mostro()
            int ataqueMonstro = rand.nextInt(10) + 5; // dano entre 5 e 15
            boolean critico = rand.nextInt(100) < 15; // 15% de chance crítico
            if (critico) {
                ataqueMonstro *= 2;
                System.out.println("💥 O monstro acertou um CRÍTICO!");
            }

            if (defendendo){
                ataqueMonstro /= 2;
                defendendo = false;
            }
            vidaHeroi -= ataqueMonstro;
            System.out.println("🐉 O monstro atacou e causou " + ataqueMonstro + " de dano!");
        }




        if (vidaMonstro <= 0) {
            // TODO: chamar a função ganharXP()
            xp = ganharXP(rand);
            System.out.println("🎉 Taffeson derrotou o monstro e ganhou " + xp + " XP!");
            System.out.println("🏆 O vilarejo foi salvo graças à bravura de Taffeson!");
        } else {
            System.out.println("💀 Taffeson foi derrotado... o vilarejo está em perigo!");
        }
    }

    public static int atacar (int vidaMonstro , Random rand){
        int dano =  rand.nextInt(5) + 8 ;
        boolean critico = rand.nextInt(100) < 20;

        if (critico) {
            dano *= 2;
            System.out.println("Ataque Critico");

        }
        System.out.println("Taffeson atacou o monstro e causou: " + dano + " de dano do monstro"  );
        return vidaMonstro - dano;
    }

    public static int usarPocao(int vidaHeroi, int pocao ){
        if (pocao > 0 ){

            vidaHeroi += 15;

            System.out.println("Você usou uma poção e recuperou 15 de vida do heroi" );
        }else {
            System.out.println("Você esta sem poçóes");
        }
        return vidaHeroi;
    }

    public static boolean defender (){
        System.out.println("Taffeson se defende! O proximo ataque sera reduzido!");
        return true;

    }

    public static int poderEspecial(int vidaMonstro){
        System.out.println("Taffeson usou seu poder especial");
        System.out.println("O poder especial causou 25 de dano no monstro");
        return vidaMonstro - 25;
    }

    public static void fugir(){
        System.out.println("O Taffeson fugiu da batalha");
        System.out.println("A vila contina em perigo");
        System.exit(0);
    }

    public static int ganharXP(Random rand){
        int xpGanho = rand.nextInt(21) + 10;
        System.out.println("Taffeson ganhou: " + xpGanho + " pontos de xp");
        return xpGanho;
    }

}
