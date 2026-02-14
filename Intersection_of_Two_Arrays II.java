

public int[] intersect(int[] nums1, int[] nums2) {
    // Optimization: Ensure nums1 is the smaller array to save space
    if (nums1.length > nums2.length) {
        return intersect(nums2, nums1);
    }

    Map<Integer, Integer> map = new HashMap<>();
    for (int num : nums1) {
        map.put(num, map.getOrDefault(num, 0) + 1);
    }

    List<Integer> resultList = new ArrayList<>();
    for (int num : nums2) {
        if (map.containsKey(num) && map.get(num) > 0) {
            resultList.add(num);
            map.put(num, map.get(num) - 1); // Decrease frequency
        }
    }

    // Convert List to the required int[] array
    int[] result = new int[resultList.size()];
    for (int i = 0; i < resultList.size(); i++) {
        result[i] = resultList.get(i);
    }
    
    return result;
}