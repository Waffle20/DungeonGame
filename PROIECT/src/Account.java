import java.util.ArrayList;
import java.util.SortedSet;

public class Account {
    private ArrayList<Character> characters;
    private int gamesPlayed;
    private Information information;

    public Account(ArrayList<Character> characters, int gamesPlayed, Information information) {
        this.characters = characters;
        this.gamesPlayed = gamesPlayed;
        this.information = information;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public Information getInformation() {
        return information;
    }

    @Override
    public String toString() {
        return "Account: " + information.getCredentials().getEmail() +
                "\nName: " + information.getName() +
                "\nCountry: " + information.getCountry() +
                "\nFavorite Games: " + information.getFavoriteGames() +
                "\nMaps Completed: " + gamesPlayed +
                "\nCharacters: " + characters;
    }

    public static class Information {
        private Credentials credentials;
        private SortedSet<String> favoriteGames;
        private String name;
        private String country;

        public Information(Credentials credentials, SortedSet<String> favoriteGames, String name, String country) {
            this.credentials = credentials;
            this.favoriteGames = favoriteGames;
            this.name = name;
            this.country = country;
        }

        public Credentials getCredentials() {
            return credentials;
        }

        public SortedSet<String> getFavoriteGames() {
            return favoriteGames;
        }

        public String getName() {
            return name;
        }

        public String getCountry() {
            return country;
        }
    }
}
