package InnerClassDemo;

public class Outer {
	private static int so = 2;
	private static int out;
	public Outer() {
		out =10;
		
		System.out.println("Outer Constructor");
	}
	public void funOut()
	{
		final int sum = 0;
		System.out.println("Fun Out");
		
		//Inner in1 = new Inner();
		//in1.funin();
		
	}
	public void fun()
	{
		
		System.out.println("Fun Of Outer Class");
	}
	static public void outStatic()
	{
		//Inner.inStatic();
		System.out.println("Outer Fun Static "+so);
	}
	static class Inner
	{
		private static int s=1;
		private int in;
		public Inner() {
			in =10;
			
			System.out.println("Inner Constructor"+in);
		}
		public void funin()
		{
			System.out.println("Fun In Out "+out+" In "+in);
		}
		public void fun()
		{
			//new Outer().fun();
			//Outer.this.fun();
			outStatic();
			System.out.println(" Fun of Inner Class");
		}
		static public void inStatic()
		{
			outStatic();
			System.out.println("Inner Fun Static "+s);
		}
		
	}
	
	
	

}
