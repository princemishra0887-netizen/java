import java.util.*;

public class ListOfList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<List<Integer>> masterList = new ArrayList<>();
        System.out.println("Enter row size ");
        int row = sc.nextInt();
        for (int i = 0; i < row; i++) {
            List<Integer> list = new ArrayList<>();
            System.out.println("Enter column size ");
            int col = sc.nextInt();
            for (int j = 0; j < col; j++) {
                list.add(sc.nextInt());
                masterList.add(list);
            }
            for (int k= 0; k < row; k++) {
                 System.out.println("Result");
                System.out.println(masterList.get(i));
               
            }
        }
    }
}
