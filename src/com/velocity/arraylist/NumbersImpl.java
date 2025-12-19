package com.velocity.arraylist;

import java.util.ArrayList;
import java.util.List;

public class NumbersImpl implements Numbers {

	List<Integer> list = new ArrayList<>();

	@Override
	public void add(int a) {
		list.add(a);
	}

	@Override
	public void remove(int a) {
		list.remove(a);
	}

	@Override
	public void display() {
       for(Integer i :list) {
    	   System.out.println(i);
       }
	}

}
