package util;

import java.util.Scanner;

public class ReaderService {
    private Scanner scanner;

    public ReaderService() {
        this.scanner = new Scanner(System.in);
    }

    public String readLine() {
        return scanner.nextLine();
    }

    public int readInt() {
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public void close() {
        scanner.close();
    }
}