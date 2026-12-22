class Solution {
    public void solve(String pair,int open,int close,int n,List<String> res){
             if(pair.length()==2*n){
                res.add(pair);
                return;
             }
             if(open<n){
                solve(pair+"(",open+1,close,n,res);
             }
             if(close<open){
                solve(pair+")",open,close+1,n,res);
             }
    }
    public List<String> generateParenthesis(int n) {
        List <String> res=new ArrayList<>();
        solve("",0,0,n,res);
        return res;
    }
}