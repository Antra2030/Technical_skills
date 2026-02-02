/*Given an array of integer A find and return the product array of the same size where the 
 * ith element of the product array will be equal to the product of all elements divided by the i'th element of the array  
 */

package p3;
import java.util.Scanner;


public class ProductArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array: ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		int res[]=new int[n];
		
		int totalProduct=1;
		
		System.out.println("Enter array Element: ");
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
				totalProduct*=arr[i];
				
			}
		
		System.out.println("Product of all Element: "+totalProduct);
		
			
		for(int i=0;i<arr.length;i++) {
			
			res[i]= totalProduct/arr[i];
			}
			
		
		System.out.println("Product array: ");
		for(int i=0;i<n;i++) {
			System.out.print(res[i]+" ");
			
		}
		
				
		

	}



		

	}

