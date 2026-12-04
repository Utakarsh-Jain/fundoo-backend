
package com.fundoo.notes.exception;

/*
 * Class Name  : ReminderNotFoundException
 * Description : Handles missing reminders and unauthorized reminder access.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */

public class ReminderNotFoundException extends RuntimeException {

    // Initializes ReminderNotFoundException dependencies.
    public ReminderNotFoundException(String message) {
        super(message);
    }
}

