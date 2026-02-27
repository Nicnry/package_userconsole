import ch.hearc.ig.userconsole.UserConsole;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> messages = new LinkedHashSet<String>();
        messages.add("======================================================");
        messages.add("Que voulez-vous faire ?");
        UserConsole userConsole = new UserConsole(messages);
        userConsole.addMessage("1. Afficher la liste de tous les restaurants");
        userConsole.addMessage("2. Rechercher un restaurant par son nom");
        userConsole.addMessage("3. Rechercher un restaurant par ville");
        userConsole.addMessage("4. Rechercher un restaurant par son type de cuisine");
        userConsole.addMessage("5. Saisir un nouveau restaurant");
        userConsole.addMessage("0. Quitter l'application");
        userConsole.showMessages();
    }
}