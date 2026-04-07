

public class TreeNode<T> {
	
	
	private T data;
	private TreeNode<T> left;
	private TreeNode<T> right;
	
	TreeNode(T dataNode)
	{
		data = dataNode;
		left = null;
		right = null;
	}
	
	TreeNode(TreeNode<T> node)
	{
		data = node.getData();
		this.left = node.left;
		this.right = node.right;
	}
	
	public T getData()
	{
		return data;
	}
	
	//Personally I like getters and setters for all fields
	public void setLeftChild(TreeNode<T> newNode)
	{
		left = newNode;
	}
	
	public void setRightChild(TreeNode<T> newNode)
	{
		right = newNode;
	}
	
	public TreeNode<T> getLeftChild()
	{
		return left;
	}
	
	public TreeNode<T> getRightChild()
	{
		return right;
	}

}
