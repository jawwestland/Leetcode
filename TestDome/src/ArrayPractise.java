public class ArrayPractise {

    public void makeArrays() {

        int[] keepItSimple = {1, 2, 3, 4, 5};

        //read from the TOP (that is index 0) to DOWN (index 0 + 1...)
        // think of it as an excel spreadsheet...you read top to bottom but at least left to right.
        int[][] twoLayers = {{1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10}};

        //ok so this is confusing because... [0][0] we go up then right
        System.out.println("Array twoLayers at[0][0]: " + twoLayers[0][0]);
        //but look...we can do this too
        //but remember, we now have an ARRAY in there, not just a number.
        System.out.println("Array twoLayers at [0][1]: " + twoLayers[0][1]);
        //bit more
        System.out.println("Array twoLayers at [1][0]: " + twoLayers[1][0]);

    } // method

    void main(){
        makeArrays();
    }//main

} // class
