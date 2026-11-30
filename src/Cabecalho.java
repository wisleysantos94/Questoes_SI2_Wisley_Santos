public class Cabecalho {
    private String faculdade = "";
    private String aluno = "";
    private String professor = "";
    private String tema = "";

    public Cabecalho(String faculdade, String aluno, String professor, String tema) {
        this.faculdade = faculdade;
        this.aluno = aluno;
        this.professor = professor;
        this.tema = tema;
    }

    public String getFaculdade() {
        return faculdade;
    }

    public void setFaculdade(String faculdade) {
        this.faculdade = faculdade;
    }

    public String getAluno() {
        return aluno;
    }

    public void setAluno(String aluno) {
        this.aluno = aluno;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void escrevaCabecalho() {
        System.out.println("========================================");
        System.out.println(this.faculdade);
        System.out.println("Aluno: " + this.aluno);
        System.out.println("Professor: " + this.professor);
        System.out.println("Tema: " + this.tema);
        System.out.println("========================================");
        System.out.println();
    }
}
