class Demo {
    public static void main(String[] args) {

        int n = 789;    
        n = n / 10;
        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int div = 1;
        for (int i = 1; i < count; i++) {
            div = div * 10;
        }
        int middle = n % div;

        System.out.println(middle);
    }
}
