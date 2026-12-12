class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
        int n = trips.length;
        int maxLocations = 0;

        for(int i=0 ; i<n ; i++){
            int start = trips[i][1];
            int end = trips[i][2];

            maxLocations = Math.max(Math.max(maxLocations , start) , Math.max(maxLocations , end));
        }

        int[] start = new int[maxLocations + 1];
        int[] end = new int[maxLocations + 1];
        int currentPassengers = 0;

        for(int i=0 ; i<n ; i++){
            int passengers = trips[i][0];
            int from = trips[i][1];
            int to = trips[i][2];

            start[from] += passengers;
            end[to] += passengers;
        }

        for(int i=0 ; i<=maxLocations ; i++){

            currentPassengers = currentPassengers - end[i] ;
            currentPassengers = currentPassengers + start[i] ;

            if( currentPassengers > capacity){
                return false;
            }
        }

        return true;
    }
}