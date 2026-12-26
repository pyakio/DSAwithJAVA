class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> on_bulbs = new HashSet<>();
        for(int bulb : bulbs) {
            if (on_bulbs.contains(bulb)){
                on_bulbs.remove(bulb);
            } else {
                on_bulbs.add(bulb);
            }
        }

        List<Integer> res = new ArrayList<>();
        Iterator<Integer> it = on_bulbs.iterator();
        while (it.hasNext()) {
            res.add(it.next());
        }
        Collections.sort(res);
        return res;
    }
}