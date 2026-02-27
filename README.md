# UserConsole

Petite librairie Java permettant de gérer et d’afficher une liste de messages dans la console.

## 📦 Package
`ch.hearc.ig.userconsole`
##📖 Description

UserConsole est une classe simple qui permet :
- D’ajouter des messages
- De supprimer des messages
- D’afficher l’ensemble des messages dans la console

Les messages sont stockés dans une structure LinkedHashSet, ce qui permet :

✅ D’éviter les doublons
✅ De conserver l’ordre d’insertion

## 🚀 Installation

Clonez le repository :
git clone https://github.com/Nicnry/package_userconsole.git

Importez le projet dans votre IDE Java (IntelliJ, Eclipse, VS Code, etc.)

## 🛠️ Utilisation
Exemple simple :
```java
import ch.hearc.ig.userconsole.UserConsole;

public class Main {
public static void main(String[] args) {
UserConsole console = new UserConsole();

        console.addMessage("Bonjour");
        console.addMessage("Bienvenue dans UserConsole");
        console.addMessage("Bonjour"); // Ne sera pas ajouté (pas de doublon)

        console.showMessages();
    }
}
```
Constructeur avec messages initiaux :
```java
import java.util.Set;
import java.util.LinkedHashSet;
import ch.hearc.ig.userconsole.UserConsole;

public class Main {
public static void main(String[] args) {
Set<String> messages = new LinkedHashSet<>();
messages.add("Message 1");
messages.add("Message 2");

        UserConsole console = new UserConsole(messages);
        console.showMessages();
    }
}
```
## 📚 API
`UserConsole()` : Constructeur par défaut.

`UserConsole(Set<String> messages)` : Constructeur avec un ensemble de messages initial.

`addMessage(String message)` : Ajoute un message à la console.

`removeMessage(String message)` : Supprime un message de la console.

`showMessages()` : Affiche tous les messages dans la console.

## 🧠 Fonctionnement interne

Les messages sont stockés dans :

`Set<String> messages = new LinkedHashSet<>();`

Pourquoi LinkedHashSet ?
- Empêche les doublons
- Maintient l’ordre d’insertion

Performance en temps constant pour add/remove

## 📌 Version
- 1.0.0

## 👤 Auteur
Nicolas Henry