class Solution {
public:
    bool hasAlternatingBits(int n) {
        string ans="";
        int num = n;
        while(num!=0) {
            int rem=num%2;
            ans+=to_string(rem);
            num/=2;
        }
        for(int i=1;i<ans.size();i++) {
            if(ans[i]==ans[i-1]) {
                return false;
            }
        }
        return true;
    }
};