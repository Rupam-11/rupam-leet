import java.util.*;

class Solution {
    public int kSimilarity(String s1, String s2) {
        if (s1.equals(s2)) {
            return 0;
        }
        
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        
        queue.offer(s1);
        visited.add(s1);
        
        int steps = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;
            
            for (int k = 0; k < size; k++) {
                String current = queue.poll();
                
                for (String next : getNeighbors(current, s2)) {
                    if (next.equals(s2)) {
                        return steps;
                    }
                    if (!visited.contains(next)) {
                        visited.add(next);
                        queue.offer(next);
                    }
                }
            }
        }
        
        return -1;
    }
    
    private List<String> getNeighbors(String s, String target) {
        List<String> neighbors = new ArrayList<>();
        char[] arr = s.toCharArray();
        
        int i = 0;
        while (i < arr.length && arr[i] == target.charAt(i)) {
            i++;
        }
        
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] == target.charAt(i) && arr[j] != target.charAt(j)) {
                swap(arr, i, j);
                neighbors.add(new String(arr));
                swap(arr, i, j);
            }
        }
        
        return neighbors;
    }
    
    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}