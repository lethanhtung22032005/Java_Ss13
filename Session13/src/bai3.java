import java.util.ArrayList;
import java.util.List;

public class bai3 {

    public static <T> List<T> findCommonPatients(List<T> A, List<T> B) {
        List<T> result = new ArrayList<>();

        for (T item : A) {
            if (B.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Test Case 1 — Integer
        List<Integer> list1 = List.of(101, 102, 105);
        List<Integer> list2 = List.of(102, 105, 108);

        List<Integer> common1 = findCommonPatients(list1, list2);
        System.out.println("Test Case 1 Output: " + common1);

        // Test Case 2 — String
        List<String> list3 = List.of("DN01", "DN02", "DN03");
        List<String> list4 = List.of("DN02", "DN04");

        List<String> common2 = findCommonPatients(list3, list4);
        System.out.println("Test Case 2 Output: " + common2);
    }
}