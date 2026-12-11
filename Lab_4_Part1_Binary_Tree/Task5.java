//LAB TASK NO NEED TO SUBMIT
public class Task5 {

        //===================================TASK#4===================================
        // This method takes 1 parameter, the root
        // This method returns the largest value
        // No Helper Methods are needed for this task
        public static Integer maxTree( BTNode root ){
            // TO DO
            // you'll need to typecast Object into Integer
            // in order to use > or < operators
            if(root==null){
                return 0;
            }
            Integer left=maxTree(root.left);
            Integer right=maxTree(root.right);
            Integer max=(Integer)root.elem;

            if(left>max){
                max=left;
            }
            if(right>max){
                max=right;
            }

            return max;
        }
        //============================================================================


}
