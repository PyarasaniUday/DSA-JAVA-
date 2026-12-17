class Solution {
    public String longestCommonPrefix(String[] strs) {
        //main apporach
        // first sort array
        //alpabetically
        //first strin last strin compare it one by one 
        // ex=bat bag bank band
        // bag band bank bat 
        //compare bag and bat
        // result =ba
        StringBuilder res=new StringBuilder();

        Arrays.sort(strs);
        int n=strs.length;
        char[] first=strs[0].toCharArray();
        char[] last =strs[n-1].toCharArray();

        for(int i=0;i<first.length;i++){
            if(first[i]!=last[i]){
                break;
            }
            res.append(first[i]);
        }


        return res.toString();

        /*
        if (strs.length == 0) {
            return "";
        }

        String first = strs[0];

        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {
                // out of bounds OR mismatch
                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
        */
    }
}
