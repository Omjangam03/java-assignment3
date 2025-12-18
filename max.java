class Demo {
    public static void main(String[] args) {
	int [] arr = {8,2,6,4,5};
	int max ;
	max = arr[0];
	for (int i = 1; i<arr.length;i++){
	if(arr[i]<max){
	max = arr[i];
	}
	
	}
	System.out.println(max);
	}
}