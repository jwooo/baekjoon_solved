class Solution {

    static class Pair implements Comparable<Pair> {
        String name;
        int sum;

        public Pair(String name, int sum) {
            this.name = name;
            this.sum = sum;
        }

        public int compareTo(Pair o) {
            if (this.sum == o.sum) {
                return o.name.compareTo(this.name);
            }

            return this.sum - o.sum;
        }
    }

    public String[] findRestaurant(String[] list1, String[] list2) {
        int min = Integer.MAX_VALUE;
        List<Pair> minIndexSum = new ArrayList<>();

        for (int i = 0; i < list1.length; i++) {
            for (int j = 0; j < list2.length; j++) {
                if (list1[i].equals(list2[j])) {
                    minIndexSum.add(new Pair(list1[i], i + j));
                }
            }
        }

        Collections.sort(minIndexSum);

        int m = minIndexSum.get(0).sum;
        int count = 0;

        for (int i = 0; i < minIndexSum.size(); i++) {
            if (minIndexSum.get(i).sum != m) break;
            else count++; 
        }

        String[] answer = new String[count];
        for (int i = 0; i < count; i++) {
            answer[i] = minIndexSum.get(i).name;
        }

        return answer;
    }
}