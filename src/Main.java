public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist mira = new Artist("Mira", "jazz", 2022);
        Artist invalid = new Artist(" ", null, 1899);
        Song invalidSong = new Song(null, null, -1);
        System.out.println(aru + " and " + mira);
        System.out.println("Invalid artist -> " + invalid);
        System.out.println("Invalid song -> " + invalidSong);

        Song shared = new Song("Nurzhan", aru, 185);
        Song dawn = new Song("Dawn", aru, 150);
        Song river = new Song("River", mira, 240);
        Song night = new Song("Night Train", mira, 202);

        Playlist morning = new Playlist("Morning", 5);
        morning.add(dawn);
        morning.add(shared);
        morning.add(river);
        Playlist evening = new Playlist("Evening", 3);
        evening.add(shared);
        evening.add(night);

        morning.playAll();
        morning.playAll();
        evening.playAll();
        shared.like();
        shared.like();
        river.like();

        System.out.println();
        morning.printReport();
        evening.printReport();
        System.out.println("Same object? " + (morning.get(1) == evening.get(0)));
        System.out.println("Nurzhan plays in Morning and Evening: "
                + morning.get(1).getPlays() + " and " + evening.get(0).getPlays());
        System.out.println("Most played: " + morning.mostPlayed());

        System.out.println();
        morning.moveUp(1);
        System.out.println("Moved Nurzhan up. Removed " + morning.remove(1).getTitle());
        morning.printReport();
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("After clearing copy[0], Morning still starts with "
                + morning.get(0).getTitle());
    }
}
