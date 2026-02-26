import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class bai2 {

    public static List<String> uniqueAndSort(List<String> input) {
        List<String> result = new ArrayList<>();

        for (String drug : input) {
            if (!result.contains(drug)) {
                result.add(drug);
            }
        }

        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        List<String> drugs = new ArrayList<>();
        drugs.add("Paracetamol");
        drugs.add("Ibuprofen");
        drugs.add("Panadol");
        drugs.add("Paracetamol");
        drugs.add("Aspirin");
        drugs.add("Ibuprofen");

        System.out.println("Input: " + drugs);

        List<String> output = uniqueAndSort(drugs);
        System.out.println("Output: " + output);
    }
}