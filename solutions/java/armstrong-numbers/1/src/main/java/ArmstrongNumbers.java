class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        String name = String.valueOf(numberToCheck);
        int raise = name.length();
        int sum = 0;
        for(int i =0 ; i < raise ; i++){
            int digit = name.charAt(i) - '0';
            sum = sum + (int) Math.pow(digit , raise);
        }
        if ( sum == numberToCheck){
            return true;
        }else{
            return false;
        }

    }

}
