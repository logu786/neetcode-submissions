class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 1) {
            return Arrays.asList(Arrays.asList(strs));
        }
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] sch = str.toCharArray();
            Arrays.sort(sch);
            String key = new String(sch);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
