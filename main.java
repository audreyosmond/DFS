import java.io.*;
import java.util.*;

public class main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(new File("dfsgraph.txt"));
        int nodes = input.nextInt();

        HashMap<Integer, ArrayList<Integer>> list = new HashMap<>();
        while (input.hasNext()) {
            int a = input.nextInt();
            int b = input.nextInt();
            if (list.containsKey(a)) {
                list.get(a).add(b);
            } else {
                ArrayList<Integer> arr = new ArrayList<>();
                arr.add(b);
                list.put(a, arr);
            }
            if (list.containsKey(b)) {
                list.get(b).add(a);
            } else {
                ArrayList<Integer> arr = new ArrayList<>();
                arr.add(a);
                list.put(b, arr);
            }
        }
        System.out.println(list);

        Stack<Integer> S = new Stack();
        int[] visited = new int[nodes];
        Scanner userInput = new Scanner(System.in);
        System.out.print("Starting number ");
        int start = userInput.nextInt();
        System.out.println();
        String ans = start + " ";

        visited[start] = 1;
        for (int i = 0; i < list.get(start).size(); ++i) {
            S.add(list.get(start).get(i));
        }
        while (!S.isEmpty()) {
            int spot = S.pop();
            if (visited[spot] != 1&&!S.contains(spot)) {
                visited[spot] = 1;
                ans += spot + " ";
                for (int i = 0; i < list.get(spot).size(); ++i) {
                    if (visited[list.get(spot).get(i)] != 1 && !S.contains(list.get(spot).get(i))) {
                        S.add(list.get(spot).get(i));
                    }
                }
            }
        }
        System.out.println(ans);
    }
}