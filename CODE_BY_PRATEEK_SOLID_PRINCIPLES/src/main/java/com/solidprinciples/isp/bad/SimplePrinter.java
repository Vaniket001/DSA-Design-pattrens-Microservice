package com.solidprinciples.isp.bad;

/**
 * Represents a SimplePrinter that only supports the printing functionality.
 * However, it implements the Machine interface, which forces it to include
 * scan and copy methods that are irrelevant to its functionality.
 *
 * This violates the Interface Segregation Principle (ISP) of SOLID design principles,
 * as the class is forced to depend on methods it does not use.
 */
public class SimplePrinter implements Machine {

    /**
     * Prints the provided document.
     * This is the only functionality supported by the SimplePrinter.
     *
     * @param doc The document to print.
     */
    @Override
    public void print(Document doc) {
        System.out.println("Printing document by Simple Printer...");
    }

    /**
     * Throws an UnsupportedOperationException because the SimplePrinter
     * does not support scanning functionality.
     *
     * @param doc The document to scan (not applicable here).
     * @throws UnsupportedOperationException This printer does not support scanning.
     */
    @Override
    public void scan(Document doc) {
        throw new UnsupportedOperationException("Scan not supported.");
    }

    /**
     * Throws an UnsupportedOperationException because the SimplePrinter
     * does not support copying functionality.
     *
     * @param doc The document to copy (not applicable here).
     * @throws UnsupportedOperationException This printer does not support copying.
     */
    @Override
    public void copy(Document doc) {
        throw new UnsupportedOperationException("Copy not supported.");
    }
}
