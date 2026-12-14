
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {

        for(int i = triangle.size()-2; i>=0; i--){
            for(int j = 0; j<triangle.get(i).size(); j++){

                int bel = triangle.get(i+1).get(j);
                int belright = triangle.get(i+1).get(j+1);

                triangle.get(i).set(j,
                    triangle.get(i).get(j) + Math.min(bel, belright));
            }
        }

        return triangle.get(0).get(0);
    }
}
