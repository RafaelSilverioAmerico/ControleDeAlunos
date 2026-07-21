public class Aluno {

    private String nome;
    private int matricula;
    private String curso;
    private double notaFinal;

    public Aluno(String nome, int matricula, String curso, double notaFinal) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.notaFinal = notaFinal;
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public int getMatricula() {

        return matricula;
    }

    public void setMatricula(int matricula) {

        this.matricula = matricula;
    }

    public String getCurso() {

        return curso;
    }

    public void setCurso(String curso) {

        this.curso = curso;
    }

    public double getNotaFinal() {

        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {

        this.notaFinal = notaFinal;
    }

    public void aprovarAluno() {

         if(notaFinal >= 7) {

             System.out.println("Aluno aprovado");
         }
         else  {
             System.out.println("Aluno Reprovado");
         }

    }
    @Override
    public String toString() {

        return "\nNome: " + nome +
                "\nMatricula: " + matricula +
                "\nCurso: " + curso +
                "\nNota: " + notaFinal;
    }
}
