
public class GetterSettermethod {
	private String name;
	private String id;
	private String email;
	public String getname()
	{
		return name;
	}
	public void setname(String name)
	{
		this.name=name;	
	}
	public static void main(String[] args) 
	{
		GetterSettermethod g1 = new GetterSettermethod();
		g1.setname("Saif");
		System.out.println(g1.getname());
	}

}
