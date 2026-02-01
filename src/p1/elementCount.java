package p1;

public class elementCount {

	public static void main(String[] args) {
		int count=0;
		
		int arr[]= {-3,4,6,9,8,9,2};
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>=max) {
				max = arr[i];
			}
		}
		for(int i =0; i<arr.length; i++) {
			if(arr[i]!=max) {
				count++;
			}
			
			
		}
		System.out.println("Count: "+count);
		

	}

}
