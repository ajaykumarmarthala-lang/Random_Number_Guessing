package com.random;

import java.util.Scanner;

public class RandomNumber {

	public static void main(String[] args) {
		int num = (int) (Math.random() * 10);

		Scanner sc = new Scanner(System.in);
		for (int i = 1; i <= 3; i++) {
			System.out.println("Enter a number :");
			int n = sc.nextInt();

			if (n == num) {
				System.out.println("You won");
				return;
			} else {
				if (i == 3) {
					System.out.println("You reached out of chances");
					return;
				} else {
					System.out.println("Better Luck ");
				}
			}

		}
	}
}
