
import java.util.ArrayList;

public class MorseCodeTree implements ConverterTreeInterface<String> {
	
	private TreeNode<String> root;
	
	
	MorseCodeTree()
	{
		root = null;
	}
	
	public void addNode(String code, String letter)
	{
		addNode(root, code, letter);
	}
	
	public void addNode(TreeNode<String> node, String code, String letter)
	{
		if(node == null)
		{
			node = new TreeNode<String>(letter);
			setRoot(node);
			return;
		}
		
		if(code == null || code == "")
		{
			return;
		}
		
		char current = code.charAt(0);
		
		if(current == '.')
		{
			if(node.getLeftChild() == null)
			{
				TreeNode<String> newNode = new TreeNode<String>(letter);
				node.setLeftChild(newNode);
				return;
			}
			addNode(node.getLeftChild(), code.substring(1), letter);
		}
		
		if(current == '-')
		{
			if(node.getRightChild() == null)
			{
				TreeNode<String> newNode = new TreeNode<String>(letter);
				node.setRightChild(newNode);
				return;
			}
			addNode(node.getRightChild(), code.substring(1), letter);
		}
	}
	
	public void buildTree()
	{
		addNode("", "");
		
		//Level 1
		addNode(".", "e");
		addNode("-", "t");
		
		//Level 2
		addNode("..", "i");
		addNode(".-", "a");
		addNode("-.", "n");
		addNode("--", "m");
		
		//Level 3
		addNode("...", "s");
		addNode("..-", "u");
		addNode(".-.", "r");
		addNode(".--", "w");
		addNode("-..", "d");
		addNode("-.-", "k");
		addNode("--.", "g");
		addNode("---", "o");
		
		//Level 4
		addNode("....", "h");
		addNode("...-", "v");
		addNode("..-.", "f");
		addNode(".-..", "l");
		addNode(".--.", "p");
		addNode(".---", "j");
		addNode("-...", "b");
		addNode("-..-", "x");
		addNode("-.-.", "c");
		addNode("-.--", "y");
		addNode("--..", "z");
		addNode("--.-", "q");
	}
	
	public String fetchLetter(TreeNode<String> node, String code)
	{
		
		if(code == "")
		{
			return node.getData();
		}
		
		char current = code.charAt(0);
		
		if(current == '.')
		{
			 return fetchLetter(node.getLeftChild(), code.substring(1));
		}
		
		if(current == '-')
		{
			return fetchLetter(node.getRightChild(), code.substring(1));
		}
		return null;
	}
	
	public TreeNode<String> getRoot()
	{
		return root;
	}
	
	public String printTree()
	{
		
		String line = "";
		ArrayList<String> list = new ArrayList<>();
		traverseInOrder(root, list);
		
		line += list.get(0);
		
		for(int i = 1; i < list.size(); ++i)
		{
			line += " " + list.get(i);
		}
		return line;
	}
	
	public void setRoot(TreeNode<String> newNode)
	{
		root = newNode;
	}
	
	public ArrayList<String> toArrayList()
	{
		
		ArrayList<String> list = new ArrayList<>();
		traverseInOrder(root, list);
		return list;
	}
	
	public void traverseInOrder(TreeNode<String> node, ArrayList<String> list)
	{
		if(node != null)
		{
			traverseInOrder(node.getLeftChild(), list);
			if(!node.getData().equals(""))
			{
				list.add(node.getData());
			}
			traverseInOrder(node.getRightChild(), list);
		}
		return;
	}

}
