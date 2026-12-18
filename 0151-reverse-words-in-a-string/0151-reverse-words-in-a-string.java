class Solution {
    public String reverseWords(String s) {
        String[] li=s.trim().split("\\s+");
        StringBuilder res=new StringBuilder();
        for (int i=li.length-1;i>=0;i--){
            res.append(li[i]);
            if(i!=0){
                res.append(" ");
            }
        }
        return res.toString();
    }
}