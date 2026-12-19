package project;

import java.util.*;

public class SetFrameworks {
	public static void main(String[] args) {
		Set<String> name=new HashSet<>();
		name.add("Kumar");
		name.add("Ashok");
		name.add("Yeswanth");
		System.out.println(name);
		System.out.println(name.contains("Kumar"));
		name.remove("Ashok");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}
}
