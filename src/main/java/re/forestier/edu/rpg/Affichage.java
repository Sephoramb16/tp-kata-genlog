package re.forestier.edu.rpg;

public class Affichage {

    public static String afficherJoueur(player player) {
        final String[] finalString = {"Joueur " + player.Avatar_name + " joué par " + player.playerName};
        finalString[0] += "\nNiveau : " + player.retrieveLevel() + " (XP totale : " + player.xp + ")";
        finalString[0] += "\n\nCapacités :";
        player.abilities.forEach((name, level) -> {
            finalString[0] += "\n   " + name + " : " + level;
        });
        finalString[0] += "\n\nInventaire :";
        player.inventory.forEach(item -> {
            finalString[0] += "\n   " + item;
        });

        return finalString[0];
    }


    public static String afficherJoueurMarkdown(player player) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ").append(player.Avatar_name).append(" played by ").append(player.playerName).append("\n\n");
        sb.append("## Niveau : ").append(player.retrieveLevel()).append(" (XP: ").append(player.getXp()).append(")\n\n");
        sb.append("## Capacités :\n");
        player.abilities.forEach((name, level) -> {
            sb.append("* **").append(name).append("** : ").append(level).append("\n");
        });
        sb.append("\n## Inventaire :\n");
        player.inventory.forEach(item -> {
            sb.append("* ").append(item).append("\n");
        });
        return sb.toString();
    }
}
