import java.util.*;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        int[] data = new int[10000];

        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100000);
        }

        SplayTree tree = new SplayTree();

        long totalInsertTime = 0;
        long totalInsertOps = 0;

        // INSERT
        for (int value : data) {

            tree.operations = 0;

            long start = System.nanoTime();

            tree.insert(value);

            long end = System.nanoTime();

            totalInsertTime += (end - start);
            totalInsertOps += tree.operations;
        }

        // SEARCH
        long totalSearchTime = 0;
        long totalSearchOps = 0;

        for (int i = 0; i < 100; i++) {

            int value = data[random.nextInt(data.length)];

            tree.operations = 0;

            long start = System.nanoTime();

            tree.search(value);

            long end = System.nanoTime();

            totalSearchTime += (end - start);
            totalSearchOps += tree.operations;
        }

        // DELETE
        long totalDeleteTime = 0;
        long totalDeleteOps = 0;

        for (int i = 0; i < 1000; i++) {

            int value = data[random.nextInt(data.length)];

            tree.operations = 0;

            long start = System.nanoTime();

            tree.delete(value);

            long end = System.nanoTime();

            totalDeleteTime += (end - start);
            totalDeleteOps += tree.operations;
        }

        System.out.println("AVERAGES:");

        System.out.println("Insert time: "
                + totalInsertTime / 10000.0 + " ns");

        System.out.println("Insert ops: "
                + totalInsertOps / 10000.0);

        System.out.println("Search time: "
                + totalSearchTime / 100.0 + " ns");

        System.out.println("Search ops: "
                + totalSearchOps / 100.0);

        System.out.println("Delete time: "
                + totalDeleteTime / 1000.0 + " ns");

        System.out.println("Delete ops: "
                + totalDeleteOps / 1000.0);
    }
}