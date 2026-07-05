package com.nit.Consumer;

import java.util.function.Consumer;

public class DisplayLength {
		public static void main(String[] args) {
			Consumer <String> c = (str) -> {
				System.out.println(str.length());
			};
			c.accept("Chaitanya");
		}
}
