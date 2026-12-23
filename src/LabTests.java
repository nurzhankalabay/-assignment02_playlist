public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(boolean condition, String label) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + label);
        } else {
            failed++;
            System.out.println("FAIL  " + label);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Mira", "jazz", 2022);
        Song a = new Song("River", artist, 185);
        Song b = new Song("River", artist, 185);
        Song c = new Song("Dawn", artist, 60);
        Playlist list = new Playlist("Mix", 3);

        System.out.println("Normal cases");
        check(artist.toString().equals("Mira (jazz, since 2022)"), "Artist description");
        check(a.getArtist() == artist && a.duration().equals("3:05"), "Artist and duration");
        check(list.add(a) && list.add(b) && list.add(c), "Distinct songs with equal titles");
        check(list.totalSeconds() == 430, "Total duration");
        check(list.mostPlayed() == a, "First song wins a tie");
        b.play();
        check(b.like() && !b.like() && b.getLikes() == 1, "One like per play");
        list.playAll();
        check(b.likeRate() == 0.5 && list.mostPlayed() == b, "Fractional rate and leader");
        check(list.moveUp(2) && list.get(1) == c && list.get(2) == b, "Swap neighbors");
        check(list.remove(1) == c && list.get(1) == b && list.getCount() == 2,
                "Remove from middle and close gap");
        Song[] copy = list.getSongs();
        check(copy.length == 2 && copy[0] == a && copy[1] == b, "Copy holds same objects");
        copy[0] = null;
        check(list.get(0) == a && list.getSongs() != copy, "Independent array");
        Playlist other = new Playlist("Other", 1);
        other.add(a);
        other.playAll();
        check(list.get(0).getPlays() == 2, "Shared play counter");

        System.out.println("Boundary cases");
        check(new Artist("A", "B", 1900).isActiveIn(1900)
                && new Artist("A", "B", 2026).isActiveIn(2026), "Both debut limits");
        check(!artist.isActiveIn(2021) && artist.isActiveIn(2022), "Debut year included");
        check(new Song("A", artist, 1).duration().equals("0:01")
                && new Song("B", artist, 3600).duration().equals("60:00"), "Duration limits");
        Song fresh = new Song("New", artist, 10);
        check(!fresh.like() && fresh.likeRate() == 0.0, "No plays yet");
        check(!other.add(b) && other.getCount() == 1, "Full playlist");
        check(other.remove(0) == a && other.mostPlayed() == null
                && other.getSongs().length == 0, "Remove only song");
        check(other.add(c) && other.get(0) == c, "Reuse empty slot");

        System.out.println("Invalid cases");
        Artist bad = new Artist(null, " ", 1899);
        check(bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2026),
                "Unknown artist and year");
        check(new Artist("A", "B", 2027).getDebutYear() == 0, "Year above limit");
        Song unknown = new Song(" ", null, 3601);
        check(unknown.getTitle().equals("Untitled") && unknown.duration().equals("-:--")
                && unknown.getArtist().getName().equals("Unknown artist"), "Unknown song");
        check(new Song(null, null, -5).getSeconds() == 0, "Negative duration");
        check(new Playlist(null, 0).getCapacity() == 1
                && new Playlist(" ", 101).getCapacity() == 100, "Clamp capacity");
        check(!list.add(null) && !list.add(a) && list.getCount() == 2, "Null and duplicate");
        check(list.get(-1) == null && list.get(2) == null, "Invalid access");
        check(list.remove(-1) == null && list.remove(2) == null, "Invalid removal");
        check(!list.moveUp(0) && !list.moveUp(2) && list.get(0) == a, "Invalid move");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}
