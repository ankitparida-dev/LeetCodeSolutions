class Solution {
   public void solve(List <String> res,String pair,int open,int close,int n){
    if(pair.length()==2*n){
        res.add(pair);
        return;
    }
    if(open<n){
        solve(res,pair+"(",open+1,close,n);
    }
    if(close<open){
        solve(res,pair+")",open,close+1,n);
    }
   }
    public List<String> generateParenthesis(int n) {
       List <String> res=new ArrayList<>();
       solve(res,"",0,0,n);
       return res;
    }
}