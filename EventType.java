/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package project;

/**
 *
 * @author nouur_mohaamed
 */
public enum EventType {

    // Member events
    MEMBER_REGISTERED,

    // Loan events
    Material_BORROWED,
    Material_RETURNED,
    

    // Reservation events
    Material_RESERVED,
    RESERVATION_CANCELLED,
    RESERVATION_FULFILLED,

    // Library material events
    MATERIAL_ADDED,
    MATERIAL_REMOVED,
    // Errors
    RETURN_ERROR,
    RESERVATION_ERROR,
    BORROW_ERROR,
}