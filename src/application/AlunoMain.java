package application;

import java.util.Scanner;

import service.AlunoService;

public class AlunoMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AlunoService service = new AlunoService(sc);

		service.exibirMenu();
		sc.close();
	}

}
