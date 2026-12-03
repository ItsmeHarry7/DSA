package String.Frequency;

import java.util.Arrays;

public class StringFrequency {
    public static void main(String[] args) {
        String str = "i love java java is easy java is high level programmin language java is faster ";
        String[] words = str.split(" ");
        System.out.println(Arrays.toString(words));
        frequency(words);
        
}
 public static void frequency(String[] words) {
        boolean[] trace = new boolean[words.length];
        for (int i = 0; i < words.length; i++) {
            if (trace[i])
                continue;
            int cnt = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    cnt++;
                    trace[j] = true;
                }

            }
            System.out.println(words[i] + " : " +cnt);
        }
    }
}
