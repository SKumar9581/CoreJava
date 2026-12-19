package project;

import java.util.*;

public class CollectionFramework1 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Kumar");
		s.add("Badrinath");
		s.add("Prasad");
		System.out.println("Students:"+s);
		System.out.println(""+s.get(1));
		s.set(2, "Jagadish");
		System.out.println("Students:"+s);
		s.remove(2);
		System.out.println("Students"+s);
		System.out.println(s.contains("kumar"));
	}

}
