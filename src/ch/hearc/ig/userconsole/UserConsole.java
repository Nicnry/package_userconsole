package ch.hearc.ig.userconsole;

import java.util.Set;
import java.util.LinkedHashSet;

/**
 * @author Nicolas Henry
 * @version 1.0.0
 */
public class UserConsole {
    /* List of messages availables for our console */
    Set<String> messages = new LinkedHashSet<String>();

    /* Implicite constructor */
    public UserConsole() {}

    /**
     * Constructor with Set of messages
     * @param messages List of all messages wanted showed
     **/
    public UserConsole(Set<String> messages) {
        this.messages = messages;
    }

    /**
     * Add one message on the console
     * @param message Add one more message on the console
     */
    public void addMessage(String message) {
        messages.add(message);
    }

    /**
     * Remove one message of the console
     * @param message Message to remove
     */
    public void removeMessage(String message) {
        messages.remove(message);
    }

    /**
     * Print in the console the full Set of messages
     */
    public void showMessages() {
        for (String message : this.messages) {
            System.out.println(message);
        }
    }
}
