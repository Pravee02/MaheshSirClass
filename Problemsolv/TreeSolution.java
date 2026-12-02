public class TreeSolution {
    
    public static  TreeNode createABinaryTree()
    {
        TreeNode root = new TreeNode(10);

        //children of root
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        
        //children of first left side of root
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(60);


        //children of first right child of root
        root.right.left = new TreeNode(90);
        root.right.right = new TreeNode(100);

        return root;
    }

    public static void printTreeBadCode(TreeNode root)
    {
        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

// pree order print
    public static void preeOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;

        System.out.print(root.data+" ");
        preeOrderPrintTree(root.left);
        preeOrderPrintTree(root.right);
    }

// post order print
    public static void postOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;

        
        preeOrderPrintTree(root.left);
        preeOrderPrintTree(root.right);
        System.out.print(root.data+ " ");
    }

// inorder print
    public static void inOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;

        
        preeOrderPrintTree(root.left);
        System.out.print(root.data+ " ");
        preeOrderPrintTree(root.right);
    }


    public static int getCountOfNodes(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }
        
        int leftCount = getCountOfNodes(root.left);
        int rightCount = getCountOfNodes(root.right);
        int myCount = 1;
        int totalCount = myCount + leftCount + rightCount;

        return totalCount;

    }

    public static int getCountBadCount(TreeNode root)
    {
        if(root == null)
            return 0;
        
        return getCountBadCount(root.left) + getCountBadCount(root.right) + 1;
    }

    public static boolean isKeyFount(TreeNode root,int key)
    {
        //boolean result = false;
        if(root == null)
        {
            return false;
        }

        if(root.data == key){
            return true;
        }
        
        boolean left = isKeyFount(root.left, key);
        boolean right = isKeyFount(root.right, key);

        return left || right;
        
    }

    public static int maxValueFind(TreeNode root)
    {

    }

    public static void main(String[] args) {
        
        TreeNode root = createABinaryTree();
      
        //printTreeBadCode(root);

        System.out.println("PREE ORDER");
        preeOrderPrintTree(root);
        System.out.println();

        System.out.println();
        System.out.println("POST ORDER");
        postOrderPrintTree(root);
        System.out.println();

        System.out.println();
        System.out.println("IN ORDER");
        inOrderPrintTree(root);

        // get count 
        System.out.println();
        System.out.println();
        System.out.println("count of nodes is "+getCountOfNodes(root));

        // get badcount 
        System.out.println();
        System.out.println();
        System.out.println("badcount of nodes is "+getCountBadCount(root));


        // key found or not
        System.out.println();
        System.out.println("is key found ? "+ isKeyFount(root,20));
    }
}
