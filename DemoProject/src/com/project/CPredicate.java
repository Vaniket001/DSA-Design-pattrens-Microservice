package com.project;

@FunctionalInterface
public interface CPredicate<T> {
	boolean test(T t);
}
