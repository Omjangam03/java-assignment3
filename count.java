class Demo {
    public static void main(String[] args) {
	int [] arr = {1,2,3,4,5};
	int Oddcount = 0 ;
	 int Evencount = 0;
	for (int i = 0; i<arr.length;i++){
	if(arr[i] %2 != 0){
	Oddcount ++;
	   }
	}
	System.out.println(Oddcount);
	
	

	for (int i = 0; i<arr.length;i++){
	if (arr[i]%2 == 0){
	Evencount ++;	
	  }
	}
	System.out.println(Evencount);
     }
  }
