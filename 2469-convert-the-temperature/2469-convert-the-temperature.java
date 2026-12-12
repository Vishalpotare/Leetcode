
class Solution {
    public double[] convertTemperature(double celsius) {

        double arr1[]=new double[2];

        double kelvin=celsius+273.15;
        arr1[0]=kelvin;

        double fahrenheit=celsius*1.80+32.00;
        arr1[1]=fahrenheit;

        return arr1;
    }
}
