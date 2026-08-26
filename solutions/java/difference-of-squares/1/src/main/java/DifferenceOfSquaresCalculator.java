class DifferenceOfSquaresCalculator {

    int computeSquareOfSumTo(int input) {
        int sum = 0;
        int squaresum = 0;
        for( int i = 1 ; i < (input+1) ; i++){
            sum += i;
        }
        squaresum = (int) Math.pow(sum , 2);
        return squaresum;
    }
   int computeSumOfSquaresTo(int input) {
        int sum1 = 0;
        for( int i = 1 ; i < (input+1) ; i++){
            sum1 += (int) Math.pow(i , 2);
        }
       return sum1;
    }

    int computeDifferenceOfSquares(int input) {
        return computeSquareOfSumTo(input) - computeSumOfSquaresTo(input);
    }

}
