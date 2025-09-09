package blockchain;

import java.util.Scanner;

public class Main {
    private static final String NUMBEROFZEROSQUERY = "Enter how many zeros the hash must start with: ";


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(NUMBEROFZEROSQUERY);
        String input = scanner.nextLine();

        try {
            int numberOfZeros = Integer.parseInt(input);
            if (numberOfZeros < 0) {
                throw new NumberFormatException();
            }
            Blockchain blockchain = new Blockchain(numberOfZeros);
            for (int i = 0; i < 4; i++) {
                blockchain.addBlock();
            }

            System.out.println(blockchain);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }


    }
}
