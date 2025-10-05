import java.util.*;
import java.util.concurrent.*;

public class Main {

    public static String[] texts = new String[25];
    public static int nextTextIndex = 0;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("aab", 30_000);
        }

        final ExecutorService threadPool = Executors.newFixedThreadPool(25);
        List<Future<Integer>> maxLens = new ArrayList<>();

        for (int i = 0; i < 25; i++) {
            Future<Integer> task = threadPool.submit(new FindLenOfMaxTitleCallable());
            maxLens.add(task);
        }

        int maxLen = 0;
        for (Future<Integer> t : maxLens) {
            int len = t.get();
            if (len > maxLen) {
                maxLen = len;
            }
        }

        System.out.println("Max len: " + maxLen);

        threadPool.shutdown();
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}