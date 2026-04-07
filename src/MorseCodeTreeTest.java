
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MorseCodeTreeTest {
	
	MorseCodeTree test = new MorseCodeTree();

    @BeforeEach
    void setUp() throws Exception {
    }

    @AfterEach
    void tearDown() throws Exception {
    	test = null;
    }

    @Test
    void testGetRoot() {
    	assertEquals(test.getRoot(), null);
    	
    	test.buildTree();
    	
    	assertEquals(test.getRoot().getData(), "");
    }

    @Test
    void testSetRoot() {
    	TreeNode<String> node = new TreeNode<>("yippee");
    	test.setRoot(node);
    	
    	assertEquals(test.getRoot().getData(), "yippee");
    }

    @Test // Test case for method addNode(TreeNode<String> root, String code, String
	  // letter)
    void testAddNodePassingRoot() {
    	test.addNode(null, ".", "");
	 
    	assertEquals(test.getRoot().getData(), "");
	 
    	test.addNode(test.getRoot(), ".", "a");
    	test.addNode(test.getRoot(), "-", "b");
	 
    	assertEquals(test.getRoot().getLeftChild().getData(), "a");
    	assertEquals(test.getRoot().getRightChild().getData(), "b");
	 
    }

    @Test
    void testBuildTree() {
    	test.buildTree();
	
    	assertEquals(test.getRoot().getData(), "");
    	assertEquals(test.getRoot().getLeftChild().getData(), "e");
    	assertEquals(test.getRoot().getRightChild().getData(), "t");
	
    	assertEquals(test.getRoot().getLeftChild().getLeftChild().getData(), "i");
    	assertEquals(test.getRoot().getLeftChild().getRightChild().getData(), "a");
	
    	assertEquals(test.getRoot().getRightChild().getLeftChild().getData(), "n");
    	assertEquals(test.getRoot().getRightChild().getRightChild().getData(), "m");
    }

    @Test
    void testFetchLetter() {
    	test.buildTree();
    	
    	assertEquals(test.getRoot().getData(), "");
    	
    	assertEquals(test.fetchLetter(test.getRoot(), "."), "e");
    	assertEquals(test.fetchLetter(test.getRoot(), "-"), "t");
	
    	assertEquals(test.fetchLetter(test.getRoot(), ".."), "i");
    	assertEquals(test.fetchLetter(test.getRoot(), ".-"), "a");
    	assertEquals(test.fetchLetter(test.getRoot(), "-."), "n");
    	assertEquals(test.fetchLetter(test.getRoot(), "--"), "m");
	
    	assertEquals(test.fetchLetter(test.getRoot(), "..."), "s");
    	assertEquals(test.fetchLetter(test.getRoot(), "..-"), "u");
    	assertEquals(test.fetchLetter(test.getRoot(), ".-."), "r");
    	assertEquals(test.fetchLetter(test.getRoot(), ".--"), "w");
    	assertEquals(test.fetchLetter(test.getRoot(), "-.."), "d");
    	assertEquals(test.fetchLetter(test.getRoot(), "-.-"), "k");
    	assertEquals(test.fetchLetter(test.getRoot(), "--."), "g");
    	assertEquals(test.fetchLetter(test.getRoot(), "---"), "o");
	
    	assertEquals(test.fetchLetter(test.getRoot(), "...."), "h");
    	assertEquals(test.fetchLetter(test.getRoot(), "...-"), "v");
    	assertEquals(test.fetchLetter(test.getRoot(), "..-."), "f");
    	assertEquals(test.fetchLetter(test.getRoot(), ".-.."), "l");
    	assertEquals(test.fetchLetter(test.getRoot(), ".--."), "p");
    	assertEquals(test.fetchLetter(test.getRoot(), ".---"), "j");
    	assertEquals(test.fetchLetter(test.getRoot(), "-..."), "b");
    	assertEquals(test.fetchLetter(test.getRoot(), "-..-"), "x");
    	assertEquals(test.fetchLetter(test.getRoot(), "-.-."), "c");
    	assertEquals(test.fetchLetter(test.getRoot(), "-.--"), "y");
    	assertEquals(test.fetchLetter(test.getRoot(), "--.."), "z");
    	assertEquals(test.fetchLetter(test.getRoot(), "--.-"), "q");
    }

    @Test
    void testToArrayList() {
    	test.buildTree();
    	
    	assertEquals(test.getRoot().getData(), "");
    	assertEquals(test.toArrayList().size(), 26);
    	
    	assertEquals(test.toArrayList().get(0), "h");
    	assertEquals(test.toArrayList().get(1), "s");
    	assertEquals(test.toArrayList().get(2), "v");
    	assertEquals(test.toArrayList().get(3), "i");
    	assertEquals(test.toArrayList().get(4), "f");
    	assertEquals(test.toArrayList().get(5), "u");
    	assertEquals(test.toArrayList().get(6), "e");
    	assertEquals(test.toArrayList().get(7), "l");
    	assertEquals(test.toArrayList().get(8), "r");
    	assertEquals(test.toArrayList().get(9), "a");
    	assertEquals(test.toArrayList().get(10), "p");
    	assertEquals(test.toArrayList().get(11), "w");
    	assertEquals(test.toArrayList().get(12), "j");
    	assertEquals(test.toArrayList().get(13), "b");
    	assertEquals(test.toArrayList().get(14), "d");
    	assertEquals(test.toArrayList().get(15), "x");
    	assertEquals(test.toArrayList().get(16), "n");
    	assertEquals(test.toArrayList().get(17), "c");
    	assertEquals(test.toArrayList().get(18), "k");
    	assertEquals(test.toArrayList().get(19), "y");
    	assertEquals(test.toArrayList().get(20), "t");
    	assertEquals(test.toArrayList().get(21), "z");
    	assertEquals(test.toArrayList().get(22), "g");
    	assertEquals(test.toArrayList().get(23), "q");
    	assertEquals(test.toArrayList().get(24), "m");
    	assertEquals(test.toArrayList().get(25), "o");
    }

    @Test
    void testPrintTree() {
    	test.buildTree();
    	
    	assertEquals(test.getRoot().getData(), "");
    	assertEquals(test.printTree(), "h s v i f u e l r a p w j b d x n c k y t z g q m o");
    }

}
