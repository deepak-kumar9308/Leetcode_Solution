class Solution {
    public String toGoatLatin(String sentence) {
        String vowels = "aeiouAEIOU";
        StringBuilder sb = new StringBuilder();
        String[] words = sentence.split(" ");
        
        for (int i = 0; i < words.length; i++) {
            if (i > 0) sb.append(" ");
            
            String word = words[i];
            if (vowels.indexOf(word.charAt(0)) != -1) {
                sb.append(word);
            } else {
                sb.append(word.substring(1)).append(word.charAt(0));
            }
            
            sb.append("ma").append("a".repeat(i + 1));
        }
        
        return sb.toString();
    }
}
