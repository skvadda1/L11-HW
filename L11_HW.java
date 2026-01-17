import java.util.ArrayList;
import java.util.Scanner;

class L11_HW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        names.add(sc.nextLine());
        names.add(sc.nextLine());
        names.add(sc.nextLine());
        names.add(sc.nextLine());
        names.forEach(x -> System.out.println(x));
        names.forEach(n -> {
            if (n.equals("Alex")) {
                System.out.println("FOUND ALEX");
            }
        });
        sc.close();
    }
}
