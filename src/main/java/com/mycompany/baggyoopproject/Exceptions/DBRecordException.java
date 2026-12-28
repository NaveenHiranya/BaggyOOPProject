/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.mycompany.baggyoopproject.Exceptions;

/**
 *
 * @author navee
 */
public class DBRecordException extends Exception {

    /**
     * Creates a new instance of <code>DBRecordException</code> without detail
     * message.
     */
    public DBRecordException() {
    }

    /**
     * Constructs an instance of <code>DBRecordException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public DBRecordException(String msg) {
        super(msg);
    }
}
