class Demo {
    public static void main(String[] args) {
	int num = 123;
	int rev = 0;
	int original = num;
	while(num > 0){
	int digit = num %10;
	rev = rev *10+digit;
	num = num/10;
	}

	if(rev == original){
	System.out.println("number is palindrome");
	}
	else{
		System.out.println("number not is palindrome");
	}
     }
}
