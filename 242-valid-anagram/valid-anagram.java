class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())return false;
        char[]arr1=s.toCharArray();
        char[]arr2=t.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
       String x= Arrays.toString(arr1); 
       String y= Arrays.toString(arr2); 
        if(x.equals(y)) return true;
        else return false;
    }
}