/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.mycompany.baggyoopproject.Exceptions;

/**
 *
 * @author navee
 */
public class SystemErrorException extends Exception {

    /**
     * Creates a new instance of <code>SystemErrorException</code> without
     * detail message.
     */
    public SystemErrorException() {
    }

    /**
     * Constructs an instance of <code>SystemErrorException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public SystemErrorException(String msg) {
        super(msg);
    }
}
