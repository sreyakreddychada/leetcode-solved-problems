class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {

            int c = 0;

            for (int j = 0; j < bulbs.size(); j++) {
                if (bulbs.get(i).equals(bulbs.get(j))) {
                    c++;
                }
            }

            if (c % 2 != 0 && !result.contains(bulbs.get(i))) {
                result.add(bulbs.get(i));
            }
        }
          Collections.sort(result);
        return result;
    }
}