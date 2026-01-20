public class GameSettings {
    static int maxPlayers;
    final String gameName;
    int currentPlayers;

    static {
        maxPlayers = 10;
    }

    public GameSettings (String someGameName, int someCurrentPlayers) {
        this.gameName = someGameName;
        this.currentPlayers = someCurrentPlayers;
    }

    static void setMaxPlayers(int newValue) {
        maxPlayers = newValue;
    }

    public void addPlayer() {
        if (currentPlayers < maxPlayers) {
            currentPlayers++;
            System.out.println("Количество текущих игроков для игры: " + this.gameName + " изменено на +1");
            System.out.println();
        }
        else {
            System.out.println("Превышено допустимое количество игроков!");
            System.out.println();
        }
    }

    public void printGameStatus() {
        System.out.println("Название игры: " + this.gameName);
        System.out.println("Текущее количество игроков: " + this.currentPlayers);
        System.out.println("Максимальное количество игроков: " + GameSettings.maxPlayers);
        System.out.println();
    }
}
