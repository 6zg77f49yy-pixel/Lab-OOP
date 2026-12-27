/** Модель: список игроков. */
public class PlayersBase {
    private static final String[] PLAYERS = {"Иванов", "Сычев", "Месси", "Пеле", "Давыдов", "Соколов",
            "Джордан", "Васильев", "Блохин", "Семенов", "Коби Брайант"};
    public static String[] getPlayers() { return PLAYERS.clone(); }
}
