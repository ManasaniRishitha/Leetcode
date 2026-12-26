class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      boolean[] light=new boolean[101];
        for(int b:bulbs){
            light[b]=!light[b];
        }
        List<Integer> res=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(light[i]){
                res.add(i);
            }
        }
        return res;
    }
}