class Solution {
    public List<Integer> findWordsContaining(String[] arr, char x) {
        List<Integer> list = new ArrayList<>();
        for (int i=0; i<arr.length; i++){
            String s=arr[i];
            int count=0;
            for(int j=0; j<s.length(); j++){
                if(s.charAt(j)==x){
                    list.add(i);
                    break;
                }
            }
        }
        return list;
    }
}