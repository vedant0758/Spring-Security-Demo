package InnerClassDemo;


//import InnerClassDemo.Outer.Inner;

public class Main  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		Outer o = new Outer();
		o.fun();
		o.funOut();
		
		Outer.outStatic();
		
		Outer.Inner i = o.new Inner();
		i.fun();
		i.funin();
		
		Inner.inStatic();
		*/
		Outer out = new Outer();
		out.fun();
		out.funOut();
		Outer.Inner.inStatic();
		new Outer.Inner().funin();
		
		
		

	}

}
