class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] m = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

        Set<String> set = new HashSet<>();

        for(String word : words){
            StringBuilder sb = new StringBuilder();
            for(char c: word.toCharArray()){
                sb.append(m[c-'a']);
            }
            set.add(sb.toString());
        }
        return set.size();
    }
}