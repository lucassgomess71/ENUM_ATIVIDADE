public class Main {
    public static void main(String[] args) {
        String nome = "Lucas";
        Cargo cargo = Cargo.GERENTE;

        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);

        if (cargo == Cargo.GERENTE) {
            System.out.println("Tem acesso total");
        }

        if (cargo == Cargo.DESENVOLVEDOR) {
            System.out.println("Trabalha com código");
        }

        if (cargo == Cargo.ESTAGIARIO) {
            System.out.println("Está aprendendo");
        }
    }
}