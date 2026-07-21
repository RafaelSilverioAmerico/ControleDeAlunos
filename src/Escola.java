import java.util.*;

public class Escola {

    private ArrayList<Aluno> alunos = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) {

        alunos.add(aluno);
    }

    public void listarAlunos() {

        for (Aluno aluno : alunos) {

            System.out.println(aluno);
        }
    }

    public Aluno buscarAluno(int matricula) {

        for (Aluno aluno : alunos) {

            if (aluno.getMatricula() == matricula) {

                return aluno;
            }
        }
        return null;
    }

    public void removerAluno(int matricula) {

        for(Aluno aluno : alunos) {

            if (aluno.getMatricula() == matricula) {

                alunos.remove(aluno);
                System.out.println("Alunos removido com sucesso");
                return;
            }
        }
        System.out.println("Alunos não encontrados");
    }
}
