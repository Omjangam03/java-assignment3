class Demo {
    public static void main(String[] args) {
	int [] arr = {10,20,30,40};
	Boolean isFound = false;
	
	for(int i = 0; i<arr.length; i++){
	if(arr[i]==50){
	isFound = true;
	break;
	}
       }
	if(isFound){
	System.out.println("Found");
	}
	else{
	System.out.println(" not Found");
	}
   }
}

	
