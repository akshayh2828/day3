package param_passing;

public class TestPrameterpassing {
	public static void main(String[] args) {
		Emp e=new Emp(1, "akshay", 50000);
		System.out.println("salary====="+e.getSalary());
		testMe(e.getSalary(), 100);
		System.out.println("update of salary="+e.getSalary());
	}

	static void testMe(double sal,double inc)
	{
		sal=sal+inc;
		System.out.println("testMe total salary="+sal);
	}
}
