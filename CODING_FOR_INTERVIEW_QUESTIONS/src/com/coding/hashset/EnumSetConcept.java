package com.coding.hashset;

import java.util.EnumSet;

public class EnumSetConcept {

	/*
	 * What: EnumSet is a specialized set implementation for enum types.
	 * 
	 * Why: It is highly efficient and type-safe for working with enum values.
	 * 
	 * How: Use static factory methods like allOf(), noneOf(), of(), and range() to
	 * create EnumSet.
	 * 
	 * Performance: Faster and more memory-efficient than HashSet for enums.
	 * 
	 * Limitations: Works only with enums and is not thread-safe.
	 */

	// Define an enum called Lang with programming languages
	enum Lang {
		JAVA, JAVASCRIPT, CSHARP, RUBY, PYTHON
	}

		public static void main(String[] args) {

			// Create an EnumSet containing all constants of the Lang enum
			EnumSet<Lang> langs = EnumSet.allOf(Lang.class);
			System.out.println("All languages: " + langs); // Output: [JAVA, JAVASCRIPT, CSHARP, RUBY, PYTHON]

			// Create an empty EnumSet of the Lang enum
			EnumSet<Lang> l = EnumSet.noneOf(Lang.class);
			System.out.println("Empty EnumSet: " + l); // Output: []

			// Create an EnumSet with a range of enum constants from JAVA to RUBY
			EnumSet<Lang> ranges = EnumSet.range(Lang.JAVA, Lang.RUBY);
			System.out.println("Range from JAVA to RUBY: " + ranges); // Output: [JAVA, JAVASCRIPT, CSHARP, RUBY]

			// Create an EnumSet containing only the CSHARP constant
			EnumSet<Lang> cSharpEnum = EnumSet.of(Lang.CSHARP);
			System.out.println("EnumSet with CSHARP: " + cSharpEnum); // Output: [CSHARP]

			// Create an EnumSet containing multiple constants (CSHARP and JAVASCRIPT)
			EnumSet<Lang> multipleEnum = EnumSet.of(Lang.CSHARP, Lang.JAVASCRIPT);
			System.out.println("EnumSet with CSHARP and JAVASCRIPT: " + multipleEnum); // Output: [CSHARP, JAVASCRIPT]
		}

}
