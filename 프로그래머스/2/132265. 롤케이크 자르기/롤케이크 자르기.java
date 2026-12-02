import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        int[] toppings = new int[10_001];
        
        for (int t : topping) {
            toppings[t]++;
        }
        
        int topping_cnt = 0;
        for (int i = 1; i < toppings.length; i++) {
            if (toppings[i] > 0) {
                topping_cnt++;
            }
        }
        
        Set<Integer> set = new HashSet<>();
        
        for (int i = 0; i < topping.length - 1; i++) {
            set.add(topping[i]);
            int size = set.size();
            toppings[topping[i]]--;
            
            if (toppings[topping[i]] == 0) {
                topping_cnt--;
            }
            
            if (size == topping_cnt) {
                answer++;
            }
        }
        
        
        return answer;
    }
}