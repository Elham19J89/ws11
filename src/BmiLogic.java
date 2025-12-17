class BmiLogic {

    public static String getStatus(double bmi , boolean isMale , boolean isAdult) {

        if(isAdult){
            if(isMale){
                if(bmi < 18.5){
                    return "Underweight";
                }
                if(bmi < 25){
                    return "Normal";
                }
                if(bmi < 30){
                    return "Overweight";
                }
                else{
                    return "Obese";
                }
            }
            else{ //female
                if(bmi < 18){
                    return "Underweight";
                }
                if(bmi < 24.9){
                    return "Normal";
                }
                if(bmi < 29.9){
                    return "Overweight";
                }
                else{
                    return "Obese";
                }
            }

        }
        else { // Child
            if (isMale) {
                if(bmi < 17.5){
                    return "Underweight";
                }
                if(bmi < 25.5){
                    return "Normal";
                }
                if(bmi < 29.5){
                    return "Overweight";
                }
                else{
                    return "Obese";
                }
            }
            else{
                if(bmi < 16.15){
                    return "Underweight";
                }
                if(bmi < 25){
                    return "Normal";
                }
                if(bmi < 29.5){
                    return "Overweight";
                }
                else{
                    return "Obese";
                }
            }

        }

    }

}