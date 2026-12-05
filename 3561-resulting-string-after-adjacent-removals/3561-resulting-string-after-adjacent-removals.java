class Solution {
    public String resultingString(String s) {
        int n=s.length();
        if(n<=1) return s;
        StringBuilder sb=new StringBuilder();
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int val=ch-'a';
            if(!st.isEmpty() && (Math.abs(st.peek()-val)==1 || Math.abs(st.peek()-val)==25 ) ){
                st.pop();
            }
            else st.push(val);
        }
        
        while(!st.isEmpty()){
            int v=st.pop();
            char ch=(char)('a'+v);
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}