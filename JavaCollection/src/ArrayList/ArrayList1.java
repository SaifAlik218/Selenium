package ArrayList;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		ArrayList<Object> numlist = new ArrayList<Object>();
		numlist.add(100);
		numlist.add(200);
		numlist.add(300);
		
		ArrayList<Object> strlist = new ArrayList<Object>();
		strlist.add("test");
		strlist.add("demo");
		strlist.add("sample");
		
		ArrayList<Object> mixList = new ArrayList<Object>();
		mixList.add(25);
		mixList.add(true);
		mixList.add(numlist);
		mixList.add('t');
		mixList.add(strlist);
		for(int i =0;i<mixList.size();i++)
		{
			System.out.println(mixList.get(i));
		}
		ArrayList<Object> a1 =(ArrayList<Object>)mixList.get(2);
		for(Object ele:a1)
		{
			System.out.println("Numlist elements: "+ele);
		}
	}

}
