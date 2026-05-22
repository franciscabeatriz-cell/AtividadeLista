package projeto;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n1 - Cadastrar");
            System.out.println("2 - Editar");
            System.out.println("3 - Listar");
            System.out.println("4 - Remover");
            System.out.println("5 - Sair");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> cadastrar();
                case 2 -> editar();
                case 3 -> listar();
                case 4 -> remover();
                case 5 -> System.out.println("Encerrado.");
                default -> System.out.println("Opção inválida!");
            }
        } while (op != 5);
    }

    static void cadastrar() {
        System.out.println("1 - Aluno");
        System.out.println("2 - Professor");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Data de nascimento (ddMMyyyy): ");
        String entrada = sc.nextLine();
        String dataStr = entrada.substring(0,2) + "/" + entrada.substring(2,4) + "/" + entrada.substring(4);
        Date data = null;
        try {
            data = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
        } catch (Exception e) {
            System.out.println("Data inválida!");
        }

        if (tipo == 1) {
            aluno a = new aluno();
            a.setNome(nome);
            a.setCPF(cpf);
            a.setDataDeNascimento(data);
            System.out.print("Matrícula: ");
            a.setMatricula(sc.nextLong());
            System.out.print("CRE: ");
            a.setCre(sc.nextDouble());
            sc.nextLine();
            usuarios.add(a);
            System.out.println("Aluno cadastrado!");
        } else if (tipo == 2) {
            professor p = new professor();
            p.setNome(nome);
            p.setCPF(cpf);
            p.setDataDeNascimento(data);
            System.out.print("SIAPE: ");
            p.setSiape(sc.nextLong());
            System.out.print("Carga Horária: ");
            p.setCargaHoraria(sc.nextInt());
            sc.nextLine();
            usuarios.add(p);
            System.out.println("Professor cadastrado!");
        }
    }

    static void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            usuario u = usuarios.get(i);
            System.out.println(i + " - " + u.getNome() + " | CPF: " + u.getCPF());
            System.out.println("Data de Nascimento: " + u.getDataDeNascimento());
            if (u instanceof aluno a) {
                System.out.println("Tipo: Aluno | Matrícula: " + a.getMatricula() + " | CRE: " + a.getCre());
            } else if (u instanceof professor p) {
                System.out.println("Tipo: Professor | SIAPE: " + p.getSiape() + " | Carga Horária: " + p.getCargaHoraria());
            }
        }
    }

    static void editar() {
        listar();
        if (usuarios.isEmpty()) return;

        System.out.print("Informe o índice do usuário para editar: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx >= 0 && idx < usuarios.size()) {
            usuario u = usuarios.get(idx);
            System.out.print("Novo nome: ");
            u.setNome(sc.nextLine());
            System.out.print("Novo CPF: ");
            u.setCPF(sc.nextLine());

            System.out.print("Nova Data de Nascimento (ddMMyyyy): ");
            String entrada = sc.nextLine();
            String dataStr = entrada.substring(0,2) + "/" + entrada.substring(2,4) + "/" + entrada.substring(4);
            try {
                u.setDataDeNascimento(new SimpleDateFormat("dd/MM/yyyy").parse(dataStr));
            } catch (Exception e) {
                System.out.println("Data inválida!");
            }
            System.out.println("Usuário atualizado!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    static void remover() {
        listar();
        if (usuarios.isEmpty()) return;

        System.out.print("Informe o índice do usuário para remover: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx >= 0 && idx < usuarios.size()) {
            usuarios.remove(idx);
            System.out.println("Usuário removido!");
        } else {
            System.out.println("Índice inválido.");
        }
    }
}
