class Demo {
    public static void main(String[] args) {
        int n = 123;
        boolean hasZero = false;

        while (n != 0) {
            if (n % 10 == 0) {
                hasZero = true;
                break;
            }
            n = n / 10;
        }

        if (hasZero)
            System.out.println("number is Duck");
        else
            System.out.println("number is not Duck");
    }
}
