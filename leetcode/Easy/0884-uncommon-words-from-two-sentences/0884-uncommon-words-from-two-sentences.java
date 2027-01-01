import java.util.*;

class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> map = new HashMap<>();

        for (String now : s1.split(" ")) {
            map.put(now, map.getOrDefault(now, 0) + 1);
        }

        for (String now : s2.split(" ")) {
            map.put(now, map.getOrDefault(now, 0) + 1);
        }

        List<String> answer = new ArrayList<>();
        for (String now : map.keySet()) {
            if (map.get(now) == 1) answer.add(now);
        }

        return answer.toArray(new String[0]);
    }
}