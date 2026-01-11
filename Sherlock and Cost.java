public static int cost(List<Integer> B) {
    int n = B.size();
    
    int low = 0;   // A[i] = 1
    int high = 0;  // A[i] = B[i]
    
    for (int i = 1; i < n; i++) {
        int newLow = Math.max(
            low,
            high + Math.abs(1 - B.get(i - 1))
        );
        
        int newHigh = Math.max(
            low + Math.abs(B.get(i) - 1),
            high + Math.abs(B.get(i) - B.get(i - 1))
        );
        
        low = newLow;
        high = newHigh;
    }
    
    return Math.max(low, high);
}
