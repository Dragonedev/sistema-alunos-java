package service;

import java.util.ArrayList;
import java.util.Scanner;

import entity.Aluno;

public class AlunoService {

	private Scanner sc;
	private ArrayList<Aluno> alunos = new ArrayList<>();

	public AlunoService(Scanner sc) {
		this.sc = sc;
	}

	public void exibirMenu() {

		int codigo = 0;
		do {
			System.out.println("[1] Cadastrar Aluno");
			System.out.println("[2] Exibir Alunos");
			System.out.println("[3] Buscar Aluno");
			System.out.println("[4] Remover Aluno");
			System.out.println("[5] Listar Aprovados");
			System.out.println("[6] Listar Reprovados");
			System.out.println("[0] Sair");
			System.out.print("Digite o código: ");
			codigo = sc.nextInt();
			sc.nextLine();
			switch (codigo) {
			case 1:
				cadastrarAluno();
				break;
			case 2:
				exibirAluno();
				break;
			case 3:
				buscarAluno();
				break;
			case 4:
				removerAluno();
				break;
			case 5:
				listarAprovados();
				break;
			case 6:
				listarReprovados();
				break;
			case 0:
				System.out.println("Encerrando programa...");
				break;
			default:
				System.out.println("Código inválido.");
				break;
			}
		} while (codigo != 0);
	}

	public void cadastrarAluno() {
		System.out.print("\nQuantos alunos serão cadastrados: ");

		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			sc.nextLine();
			System.out.print("\nDigite o nome: ");
			String nome = sc.nextLine();

			double primeiraNota;
			do {
				System.out.print("Digite a primeira nota: ");
				primeiraNota = sc.nextDouble();
			} while (primeiraNota < 0 || primeiraNota > 10);

			double segundaNota;
			do {
				System.out.print("Digite a segunda nota: ");
				segundaNota = sc.nextDouble();
			} while (segundaNota < 0 || segundaNota > 10);

			alunos.add(new Aluno(nome, primeiraNota, segundaNota));
			System.out.println("\nAluno CADASTRADO!");

		}
		System.out.println();
	}

	public void exibirAluno() {
		if (alunos.isEmpty()) {
			System.out.println("\nNenhum aluno cadastrado.\n");
			return;
		}

		System.out.println("\n<| ALUNOS |>");
		for (Aluno a : alunos) {
			System.out.println(a);
		}
		System.out.println();
	}

	public void buscarAluno() {

		if (alunos.isEmpty()) {
			System.out.println("\nNenhum aluno cadastrado.\n");
			return;
		}
		System.out.print("\nDigite o nome do aluno: ");
		String nome = sc.nextLine();
		System.out.println();

		boolean encontrado = false;
		for (int i = 0; i < alunos.size(); i++) {
			if (nome.equalsIgnoreCase(alunos.get(i).getNome())) {
				System.out.println(alunos.get(i));
				System.out.println();
				encontrado = true;
				return;
			}
		}
		if (!encontrado) {
			System.out.println("Aluno não encontrado.\n");
		}
	}

	public void removerAluno() {
		if (alunos.isEmpty()) {
			System.out.println("\nNenhum aluno cadastrado.\n");
			return;
		}
		System.out.print("\nDigite o nome do aluno: ");
		String nome = sc.nextLine();
		System.out.println();

		boolean encontrado = false;
		for (int i = 0; i < alunos.size(); i++) {
			if (nome.equalsIgnoreCase(alunos.get(i).getNome())) {
				alunos.remove(i);
				encontrado = true;
				System.out.println("Aluno REMOVIDO!\n");
				return;
			}
		}

		if (!encontrado) {
			System.out.println("Aluno não encontrado.\n");
		}

	}

	public void listarAprovados() {
		if (alunos.isEmpty()) {
			System.out.println("\nNenhum aluno cadastrado.\n");
			return;
		}

		System.out.println("\n<| APROVADOS |>");
		boolean encontrouAprovado = false;
		for (Aluno a : alunos) {
			if (a.isApproved()) {
				System.out.println(a);
				encontrouAprovado = true;
			}
		}

		if (!encontrouAprovado) {
			System.out.println("\nNenhum aluno APROVADO");
		}
		System.out.println();
	}

	public void listarReprovados() {
		if (alunos.isEmpty()) {
			System.out.println("\nNenhum aluno cadastrado.\n");
			return;
		}

		System.out.println("\n<| REPROVADOS |>");
		boolean encontrouReprovado = false;
		for (Aluno a : alunos) {
			if (!a.isApproved()) {
				System.out.println(a);
				encontrouReprovado = true;
			}
		}

		if (!encontrouReprovado) {
			System.out.println("\nNenhum aluno REPROVADO");
		}
		System.out.println();
	}
}
