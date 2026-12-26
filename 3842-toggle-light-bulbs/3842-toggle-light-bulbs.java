class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new ArrayList<>();
        boolean s[]=new boolean[101];
        for(int x:bulbs){
            s[x]=!s[x];
        }
        for(int i=1;i<101;i++){
            if(s[i]) l.add(i);
        }
        return l;
    }
}