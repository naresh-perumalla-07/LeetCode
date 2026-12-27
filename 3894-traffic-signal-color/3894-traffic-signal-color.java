class Solution {
    public String trafficSignal(int timer) {
        // String ans="Invalid";
        if(timer==0){
            return "Green";
        }else if(timer==30){
            return "Orange";
        }

        return (30<timer && timer<=90) ? "Red" : "Invalid";
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna