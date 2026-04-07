
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TreeNodeTest {
	
	TreeNode<String> test, test2;

    @BeforeEach
    void setUp() throws Exception {
    	test = new TreeNode<String>("woop");
    }

    @AfterEach
    void tearDown() throws Exception {
    	test = test2 = null;
    }

    @Test // Test case for TreeNode(T dataNode) constructor
    void testTreeNodePassingData() {
	test2 = new TreeNode<String>("yarg");
	assertEquals(test2.getData(), "yarg");
    }

    @Test // Test case for TreeNode(TreeNode<T> node) constructor
    void testCopyTreeNode() {
	test2 = new TreeNode<String>(test);
	assertEquals(test.getData(), "woop");
	}

    @Test
    void testGetData() {
	assertEquals(test.getData(), "woop");
	
	TreeNode<String> left = new TreeNode<String>("dog");
	TreeNode<String>  right = new TreeNode<String>("cat");
	test.setLeftChild(left);
	test.setRightChild(right);
	
	assertEquals(test.getLeftChild().getData(), "dog");
	assertEquals(test.getRightChild().getData(), "cat");;
    }

}
