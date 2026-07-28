class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder("");
        for (String str : strs) {
            if (str.length() > 0) {
                encoded.append(str.length()).append("/");
                for (char ch : str.toCharArray()){
                    encoded.append((int) ch).append("/");
                }
                encoded.append("#");
            } else {
                encoded.append(str.length()).append("/").append("#");
            }
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        if (str.length() == 0) {
            return new ArrayList<>();
        }
        List<String> fstrs = new ArrayList<>();
        String[] strs = str.split("#");
        for (String sstr : strs) {
            String[] arrs = sstr.split("/");
            int length = Integer.valueOf(arrs[0]);
            if (length > 0) {
                char[] chst = new char[length];
                for (int i=1;i< arrs.length;i++) {
                    chst[i-1] = (char) Integer.parseInt(arrs[i]);
                }
                System.out.println(new String(chst));
                fstrs.add(new String(chst));
            } else {
                fstrs.add("");
            }
        }
        return fstrs;
    }
}
