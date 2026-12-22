class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        if (list.size() <= k) {
            return 0;
        }
        Collections.sort(list);
        int count = 0;
        int remove = list.size() - k;
        for (int i = 0; i < remove; i++) {
            count += list.get(i);
        }
        return count;
    }
}