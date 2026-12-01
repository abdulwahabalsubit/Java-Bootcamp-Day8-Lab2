void main() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the number of Fibonacci terms to generate:");
    int limit = input.nextInt();
    System.out.println("Fibonacci sequence with "+limit+" terms:");
    printFibonacci(limit);
}


public static void printFibonacci(int limit) {
    long firstNum = 0, secondNum = 1;

    for (int i = 0; i < limit; i++) {
        System.out.print(firstNum + " ");
        long nextNum = firstNum + secondNum;
        firstNum = secondNum;
        secondNum = nextNum;
    }
}