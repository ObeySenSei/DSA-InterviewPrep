package DynamicProgramming;

public class ClimbingStairSpaceOptimized {

    public static int countWays(int n){

        int first = 1;      // stores basCase n = 1
        int second = 2;     // stores basCase n = 2   Stores f(2)

        int result = first;                  // store the value of 2 in array

        for(int i=3; i <= n; i++){

            result = first + second;         //  1 + 2 = 3;

            /// update for next iteration
            first = second;                  //  first then points to 2
            second = result;                 //  second which had value 2, now has the value of result i.e  3
        }

        return result;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(countWays(n));
    }
}
