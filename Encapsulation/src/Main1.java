class User {
	private String email;
	private String pwd;
	public String getEmail()
	{
		return email;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public String getPwd()
	{
		return pwd;
	}
	public void setPwd(String pwd)
	{
		this.pwd=pwd;
	}
}
class LoginPage
	{
		User u1;
		public void signup(String email,String Pwd,User u1)
		{
			u1.setEmail(email);
			u1.setPwd(Pwd);
			System.out.println(u1.getEmail()+" Signup successful");

		}
		public void Login(String email,String Pwd,User u1)
		{
			if (email==u1.getEmail() && Pwd==u1.getPwd()) 
			{
				System.out.println(u1.getEmail()+" Login successful");

			}
			else
			{
				System.out.println("Invalid data");
			}
		}
	}
public class Main1 {

	public static void main(String[] args) {
		User u1 = new User();
		LoginPage p1 = new LoginPage();
		p1.signup("SaifAli@gmail.com", "saif@123", u1);
		p1.Login("SaifAli@gmail.com", "saif@123", u1);
		
		User u2 = new User();
		p1.signup("Shanti@gmail.com", "Shanti@124", u2);
		p1.Login("Shanti@gmail.com", "Shanti@124", u2);

	}
}
