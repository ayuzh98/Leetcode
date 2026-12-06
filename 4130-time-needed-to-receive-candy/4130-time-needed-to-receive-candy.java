class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int adults = numAdults ;
        int children = numChildren +1;
        int time = 0 ;
        while(children > 0 ){
            int childcandy = 8 ;
            int adultcandy = 4;
            //ussused adult candies go to children
            if(adults < 4 ) childcandy += (4-adults);
            //usused children candies got to adults
            if(children < 8 ) adultcandy+= (8-children);
        
        int childReceived = Math.min(children , childcandy);
        int adultReceived = Math.min(adults, adultcandy);

        children -= childReceived;
        adults -= adultReceived;

        //BOB recives a candy
        if(children ==0 ) return time;

        time+=5;
            }
        return time;
    }
}