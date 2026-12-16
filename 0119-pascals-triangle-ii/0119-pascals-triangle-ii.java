class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> list = new ArrayList<>();
        long num = 1;
        list.add(1);
        for(int i=1;i<=rowIndex;i++){
            num = num * (rowIndex - i + 1) / i;
            list.add((int)num);
        }
        return list;
    }
}