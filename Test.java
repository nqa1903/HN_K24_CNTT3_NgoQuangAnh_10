import java.util.*;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cau 1 :
        int n = sc.nextInt();

        if(n <= 0){
            System.out.println("Loi : So luong sinh vien khong hop le");
            return;
        }

        List<Double> scores = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            scores.add(sc.nextDouble());
        }

        double max = scores.get(0);

        for(double s : scores){
            if(s > max){
                max = s;
            }
        }

        for(int i = 0 ; i < scores.size() - 1; i++){
            for(int j = i + 1 ; j < scores.size() ; j++){
                if(scores.get(i) > scores.get(j)){
                    double temp = scores.get(i);
                    scores.set(i , scores.get(j));
                    scores.set(j , temp);
                }
            }
        }

        double sum = 0;
        int pass = 0;
        int fail = 0;

        for(double s : scores){
            sum += s;
            if(s >= 5){
                pass++;
            }else{
                fail++;
            }
        }

        double avg = sum / n;

        System.out.println("Max score : " + max);
        System.out.print("Sorted list : ");
        for(double s : scores){
            System.out.print(s + " ");
        }
        System.out.println();
        System.out.println("Average : " +avg);
        System.out.println("Pass : " + pass);
        System.out.println("Fail : " + fail);

        // Cau 2 :
//        String input = sc.nextLine();
//
//        if(input.trim().isEmpty()){
//            System.out.println("Loi : Chuoi khong hop le");
//        }

        // Cau 3 :
        String input2 = sc.nextLine();

        if(input2.trim().isEmpty()){
            System.out.println("Loi : Chuoi khong hop le");
            return;
        }

        Stack<Character> stack = new Stack<>();

        for(int i = 0 ; i < input2.length() ; i++){
            stack.push(input2.charAt(i));
        }

        String reversed = "";

        while(!stack.isEmpty()){
            reversed = reversed + stack.pop();
        }

        if(input2.equals(reversed)){
            System.out.println("Palindrome : true");
        }else{
            System.out.println("Palindrome : false");
        }
    }
}
