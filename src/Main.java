import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Escola escola = new Escola();

        int opcao = 0;

        while (opcao != 6) {

            System.out.println("");
            System.out.println(" ============ ESCOLA ============");
            System.out.println("");
            System.out.println(" 1 - Cadastrar aluno ");
            System.out.println(" 2 - Listar alunos");
            System.out.println(" 3 - Buscar aluno");
            System.out.println(" 4 - Remover aluno");
            System.out.println(" 5 - Verificar se o aluno foi aprovado");
            System.out.println(" 6 - Sair");
            System.out.println("");
            System.out.println("============ ------- ============");
            System.out.println("");
            System.out.print(" Escolha uma opção: ");
            opcao = scan.nextInt();


            switch (opcao) {

                case 1:
                    scan.nextLine();
                    System.out.print("Digite o nome do aluno: ");
                    String nome = scan.nextLine();

                    System.out.print("Digite a matricula do aluno: ");
                    int matricula = scan.nextInt();

                    scan.nextLine();

                    System.out.print("Curso do aluno: ");
                    String curso = scan.nextLine();

                    System.out.print("Nota Final do aluno: ");
                    double notaFinal = scan.nextDouble();

                    Aluno alunos = new Aluno(nome, matricula, curso, notaFinal);
                    escola.cadastrarAluno(alunos);

                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                case 2:

                    scan.nextLine();
                    escola.listarAlunos();
                    break;

                case 3:

                    scan.nextLine();
                    System.out.print("Digite a matricula do aluno: ");
                    int buscarMatricula = scan.nextInt();

                    Aluno aluno = escola.buscarAluno(buscarMatricula);

                    if (aluno != null) {

                        System.out.println(aluno);
                    } else {
                        System.out.println("Aluno não encontrado");
                    }
                    break;

                case 4:
                    scan.nextLine();
                    System.out.print("Digite o matricula do aluno: ");
                    int removerMatricula = scan.nextInt();

                    escola.removerAluno(removerMatricula);
                    break;

                case 5:
                    scan.nextLine();
                    System.out.print("Digite o matricula do aluno: ");
                    int aprovarrMatricula = scan.nextInt();

                    Aluno aprovaAluno = escola.buscarAluno(aprovarrMatricula);

                    if (aprovaAluno != null) {

                        System.out.println(aprovaAluno);
                        aprovaAluno.aprovarAluno();
                    }
                    else {
                        System.out.println("Aluno não encontrado");
                    }
                    break;


                case 6:

                    System.out.println("Saindo do sistema.....");
                    break;

                default:
                    System.out.println(" Numeros Invalidos no sistema! ");
                    break;

            }
        }
    }
}