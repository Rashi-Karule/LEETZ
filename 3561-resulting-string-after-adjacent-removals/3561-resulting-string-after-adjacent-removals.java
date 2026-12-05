// consecutive do letters ko eliminate karo. bache hue hue consecutive walo ko eliminate karo. 

//adcb
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            
            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                int diff = Math.abs(top - ch);
                
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            
            sb.append(ch);
        }
        
        return sb.toString();
    }
}