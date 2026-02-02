/*Given an integer array A of size N in one second you can increase the value of one element by one. 
 * find the minimum time in seconds to make all the elements of the array.
 */

package p2;
import java.util.Scanner;

public class CalcSeconds {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int max=0;
		int time=0;
		System.out.println("Enter size of array: ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		System.out.println("Enter array Element: ");
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]>max) {
				max=arr[i];
				
			}
		}
		System.out.println("Maximum Element: "+max);
		
			
		for(int i=0;i<arr.length;i++) {
			
			int counttime=max-arr[i];
			time=counttime+time;
			}
			
		
		System.out.println("Total Secs: "+time);
				
		

	}
}


