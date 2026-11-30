import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cabecalho cabecalho = new Cabecalho(
                "Faculdade Alfredo Nasser (UNIFAN)",
                "Wisley Santos Araujo",
                "Breno",
                "QUIZ DE JAVA E ALGORITMOS ");
        cabecalho.escrevaCabecalho();

        List<Questao> questoes = criarQuestoes();
        int acertos = 0;
        
        System.out.println("Responda cada questão digitando uma letra de A a E.");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);

            System.out.printf("Questão %d de %d%n%n", i + 1, questoes.size());
            questao.escrevaQuestao();

            String resposta = questao.leiaResposta(scanner);
            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        double percentual = (acertos * 100.0) / questoes.size();

        System.out.println("========================================");
        System.out.println("                 RESULTADO              ");
        System.out.println("========================================");

        System.out.printf("Você acertou %d de %d questões.%n",
                acertos, questoes.size());

        System.out.printf("Média de acertos: %.2f%%%n", percentual);

        System.out.println();
        System.out.println("Obrigado por participar do nosso questionário!");
        System.out.println("Sua participação foi muito importante.");
        System.out.println("========================================");
    }

    private static List<Questao> criarQuestoes() {
        List<Questao> questoes = new ArrayList<>();

        questoes.add(new Questao(
                "1. O que é um algoritmo?",
                "A) Um conjunto ordenado de passos para resolver um problema",
                "B) Um tipo de variável",
                "C) Um erro de compilação",
                "D) Um componente físico do computador",
                "E) Um arquivo de imagem",
                "A"));

        questoes.add(new Questao(
                "2. Qual método é o ponto de entrada de uma aplicação Java?",
                "A) start()",
                "B) execute()",
                "C) main()",
                "D) run()",
                "E) begin()",
                "C"));

        questoes.add(new Questao(
                "3. Qual tipo primitivo deve ser usado para armazenar números inteiros?",
                "A) boolean",
                "B) int",
                "C) char",
                "D) double",
                "E) String",
                "B"));

        questoes.add(new Questao(
                "4. Qual estrutura é usada para executar um bloco quando uma condição é verdadeira?",
                "A) if",
                "B) import",
                "C) package",
                "D) class",
                "E) new",
                "A"));

        questoes.add(new Questao(
                "5. Qual estrutura é mais apropriada para repetir um bloco um número conhecido de vezes?",
                "A) try",
                "B) switch",
                "C) for",
                "D) catch",
                "E) return",
                "C"));

        questoes.add(new Questao(
                "6. Em Java, qual é o índice do primeiro elemento de um array?",
                "A) 0",
                "B) 1",
                "C) -1",
                "D) 2",
                "E) Depende do tamanho do array",
                "A"));

        questoes.add(new Questao(
                "7. Qual palavra-chave cria uma nova instância de uma classe?",
                "A) this",
                "B) class",
                "C) static",
                "D) new",
                "E) instance",
                "D"));

        questoes.add(new Questao(
                "8. Qual método é recomendado para comparar o conteúdo de duas Strings?",
                "A) ==",
                "B) compareMemory()",
                "C) equals()",
                "D) same()",
                "E) compareType()",
                "C"));

        questoes.add(new Questao(
                "9. Qual valor uma variável do tipo boolean pode armazenar?",
                "A) Apenas números inteiros",
                "B) true ou false",
                "C) Textos de qualquer tamanho",
                "D) Caracteres Unicode",
                "E) Números decimais",
                "B"));

        questoes.add(new Questao(
                "10. Qual estrutura é indicada para selecionar um bloco com base em diferentes casos?",
                "A) switch",
                "B) while",
                "C) package",
                "D) extends",
                "E) finally",
                "A"));

        questoes.add(new Questao(
                "11. O que significa declarar um método com retorno void?",
                "A) O método retorna um número inteiro",
                "B) O método não pode receber parâmetros",
                "C) O método retorna sempre true",
                "D) O método não retorna um valor",
                "E) O método só pode ser chamado uma vez",
                "D"));

        questoes.add(new Questao(
                "12. Qual coleção permite armazenar elementos em uma lista redimensionável?",
                "A) ArrayList",
                "B) Integer",
                "C) Scanner",
                "D) Math",
                "E) Thread",
                "A"));

        questoes.add(new Questao(
                "13. Como é chamada uma função que chama a si mesma?",
                "A) Iterativa",
                "B) Recursiva",
                "C) Estática",
                "D) Abstrata",
                "E) Sobrescrita",
                "B"));

        questoes.add(new Questao(
                "14. Qual operador lógico representa a operação E (AND) em Java?",
                "A) ||",
                "B) !",
                "C) &&",
                "D) ==",
                "E) =>",
                "C"));

        questoes.add(new Questao(
                "15. Qual ferramenta transforma o código-fonte Java em bytecode?",
                "A) Interpretador de HTML",
                "B) Compilador Java",
                "C) Editor de texto",
                "D) Sistema operacional",
                "E) Navegador web",
                "B"));

        return questoes;
    }
}
