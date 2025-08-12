package com.solidprinciples.lsp.bad;

/**
 * Demonstrates a violation of the Liskov Substitution Principle (LSP).
 * The ReadOnlyFile class does not fully conform to the behavior expected of the File class,
 * leading to unexpected behavior when substituted.
 * 
 * LSP states that objects of a superclass should be replaceable with objects of its subclass
 * without affecting the functionality of the program.
 */
public class Main {

    public static void main(String... args) {
        // Creating an instance of ReadOnlyFile using a reference of type File.
        File file = new ReadOnlyFile();

        // This operation works fine as the read behavior is supported by ReadOnlyFile.
        file.read();

        // This operation throws an exception because ReadOnlyFile does not support writing.
        // This violates LSP, as the File class contract implies that both read() and write() should work seamlessly.
        // To fix this, consider designing the hierarchy in such a way that read-only and writable behaviors
        // are explicitly separated (e.g., through interfaces or a more refined class structure).
        file.write();
    }
}
