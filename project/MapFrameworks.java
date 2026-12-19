package project;

import java.util.*;

public class MapFrameworks {
	public static void main(String[] args) {
		Map<Integer,String> name=new HashMap<>();
		name.put(101,"Kumar");
		name.put(102,"Ashok");
		name.put(103,"Yeswanth");
		System.out.println(name);
		System.out.println(name.containsKey(101));
		System.out.println(name.containsValue("Ashok"));
		System.out.println(name.size());
		name.remove(103,"Yeswanth");
		System.out.println(name);
	}
}
