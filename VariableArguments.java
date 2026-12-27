public class VariableArguments {
    public static void main(String[] args) {

        // Variale Arguments
        
        System.out.println(add(1,2,3,4));
    }
    static double add(double... nums) {
        double sum = 0;

        if (nums.length == 0) {
            return 0;
        }

        for(double num : nums) {
            sum += num;
        }

        return sum / nums.length;
    }
}