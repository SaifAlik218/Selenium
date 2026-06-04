package com.oops.logicalprogramming;

public class ValidationOfIPAddress {

	public static void main(String[] args) {
		String s = "123.43.78.222";
		boolean flag = true;
		String []arr=s.split("[.]");//{"123","43","78","222"};
		if(arr.length==4)
		{
			for(String ele:arr)
			{
				int n = Integer.parseInt(ele);
				if(n<0||n>255)
				{
					flag=false;
					break;
				}
			}
		}
		else
		{
			flag=false;
		}
		System.out.println(flag==true?"ValidateIPAddress":"InValidateIPAddress");
	}

}
