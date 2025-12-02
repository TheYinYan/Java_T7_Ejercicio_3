public class App {
    public static void main(String[] args) throws Exception {
        int[] num = new int[10];

        for (int i = 0; i < 10; i++) {
            num[i] = Integer.parseInt(System.console().readLine());
        }
        System.out.println();
        for (int i = num.length - 1; i >= 0; i--) {
            System.out.println(num[i]);
        }
    }
}
