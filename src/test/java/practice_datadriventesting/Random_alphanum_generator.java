package practice_datadriventesting;

public class Random_alphanum_generator 
{
	public static void main(String[] args)
	{
		int n = 10;
		String alpha = "ABCD12456abcdefhgf";
		StringBuilder sb = new StringBuilder(n);
		for(int i =0;i<=n;i++)
		{
			int index = (int)(alpha.length()*Math.random());
			sb.append(alpha.charAt(index));
		}
		System.out.println(sb);
	}
}
