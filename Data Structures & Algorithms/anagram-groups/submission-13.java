class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        var result = new ArrayList<List<String>>();
        var group = new HashMap<String, List<String>>();

        for (var str : strs) {
            var bytes = str.toCharArray();
            Arrays.sort(bytes);

            var key = new String(bytes);

            group.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        for (var value : group.values()) {
            result.add(value);
        }

        return result;
    }
}
