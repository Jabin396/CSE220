//LAB TASK NO NEED TO SUBMIT
public class Task1 {

    //======================TASK#1_1======================
    // This method takes only 1 parameter which is root
    // You'll traverse the tree pre-order
    public static void preOrder( BTNode root ){
        // TO DO
        if(root==null){
            return;
        }
        System.out.println(root.elem);
        preOrder(root.left);
        preOrder(root.right);
    }
    //==================================================

    //======================TASK#1_2======================
    // This method takes only 1 parameter which is root
    // You'll traverse the tree in-order
    public static void postOrderLvl( BTNode root ){
        // TO DO
        // you'll need to use an helper to solve this
        // since the you'll need an extra parameter to track
        // the level. You can call the helper from inside of
        // this method
        postOrderLvlhelper(root, 0);
    }

    public static void postOrderLvlhelper(BTNode root,int level){
        if(root==null){
            return;
        }
        postOrderLvlhelper(root.left, level+1);
        postOrderLvlhelper(root.right, level+1);

        System.out.println(root.elem+":"+level);
    }
    //==================================================

    //======================TASK#1_3======================
    // This method takes only 1 parameter which is root
    // You'll traverse the tree in-order
    public static void inOrderEvenLvl( BTNode root ){
        // TO DO
        // you'll need to use an helper to solve this
        // since the you'll need an extra parameter to track
        // the level. You can call the helper from inside of
        // this method
        inOrderEvenLvlhelper(root, 0);
    }
    public static void inOrderEvenLvlhelper(BTNode root,int level){
        if(root==null){
            return;
        }
        inOrderEvenLvlhelper(root.left, level+1);
        if(level%2==0){
            System.out.println(root.elem+":"+level);
        }
        inOrderEvenLvlhelper(root.right, level+1);
    }
    //==================================================

}
