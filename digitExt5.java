class Demo{
	public static void main(String[] args){
	int n = 1234;
	int rev = 0;
	int num;
	while(n!=0){
	num = n %10;
	rev = rev * 10 + num;
	n = n / 10;
	}
	System.out.println(rev);
   }
}
