package com.bms.config;
import com.bms.model.*;
import com.bms.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component @RequiredArgsConstructor @Slf4j
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepo;
    private final MovieRepository movieRepo;
    private final TheatreRepository theatreRepo;
    private final ShowRepository showRepo;
    private final SeatRepository seatRepo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return;

        userRepo.save(User.builder().name("Admin").email("admin@bms.com")
            .password(encoder.encode("admin123")).role(Role.ADMIN).active(true).build());
        userRepo.save(User.builder().name("John Doe").email("john@bms.com")
            .password(encoder.encode("user123")).role(Role.USER).active(true).build());

        Movie m1 = movieRepo.save(Movie.builder().title("Kalki 2898 AD")
            .description("A futuristic sci-fi epic set in the universe of Kalki Avatar.")
            .genre("Sci-Fi").language("Telugu").durationMinutes(181).rating("UA")
            .posterUrl("https://in.images.search.yahoo.com/yhs/view;_ylt=AwrKAnxyztNpqIo8x0gO9olQ;_ylu=c2VjA3NyBHNsawNpbWcEb2lkAzExZmVkNTY0ZjQ5ZDEyMzU3MGQ4OTc1YzUzMTBiN2NkBGdwb3MDMwRpdANiaW5n?back=https%3A%2F%2Fin.images.search.yahoo.com%2Fyhs%2Fsearch%3Fp%3Dkalki%26ei%3DUTF-8%26type%3Dtype80160-2879706925%26fr%3Dyhs-sz-002%26hsimp%3Dyhs-002%26hspart%3Dsz%26param1%3D537369305%26tt%3Dkalki1%26imgurl%3Dhttps%253A%252F%252Fwww.bing.com%252Fimages%252Fsearch%253Fview%253DdetailV2%2526ccid%253D3AEMeX3u%2526id%253D120BE41DED7C29E3A61CAD94B6866627BFE131E8%2526thid%253DOIP.3AEMeX3ux-cSLW7M_HalzgHaLk%2526mediaurl%253Dhttps%253A%252F%252Fm.media-amazon.com%252Fimages%252FM%252FMV5BMTM3ZGUwYTEtZTI5NS00ZmMyLTk2YmQtMWU4YjlhZTI3NjRjXkEyXkFqcGc%2540._V1_FMjpg_UX1000_.jpg%2526exph%253D1562%2526expw%253D1000%2526q%253Dkalki%2526ck%253D6B4011C1BC94214B2780B171D813062E%2526idpp%253Drc%2526idpview%253Dsingleimage%2526form%253Drc2idp%26turl%3Dhttps%253A%252F%252Fsp.yimg.com%252Fib%252Fth%252Fid%252FOIP.3AEMeX3ux-cSLW7M_HalzgHaLk%253Fpid%253DApi%2526w%253D148%2526h%253D148%2526c%253D7%2526dpr%253D2%2526rs%253D1%26sigi%3D5tdt_ZPRdqSR%26sigt%3DfBAhVO95kMQt%26sigit%3DMFzVWvOYjmzC%26tab%3Dorganic%26ri%3D3&w=1000&h=1562&imgurl=m.media-amazon.com%2Fimages%2FM%2FMV5BMTM3ZGUwYTEtZTI5NS00ZmMyLTk2YmQtMWU4YjlhZTI3NjRjXkEyXkFqcGc%40._V1_FMjpg_UX1000_.jpg&rurl=https%3A%2F%2Fwww.imdb.com%2Ftitle%2Ftt12735488%2F%3FbypassRefViewPref%3D1&size=195KB&p=kalki&oid=11fed564f49d123570d8975c5310b7cd&fr2=&fr=yhs-sz-002&tt=Kalki+2898+AD+%282024%29+-+IMDb&b=0&ni=160&no=3&ts=&tab=organic&sigr=ulaSceWf1Dzv&sigb=ROCqCPneacaF&sigi=6V8VXku1Od3e&sigt=bMrhLiROGBrh&.crumb=ZQ2ZMnkKPga&fr=yhs-sz-002&hsimp=yhs-002&hspart=sz&type=type80160-2879706925&param1=537369305")
            .imdbRating(7.2).active(true).build());

        Movie m2 = movieRepo.save(Movie.builder().title("Pushpa 2: The Rule")
            .description("Pushpa Raj returns to assert his dominance in the sandalwood smuggling world.")
            .genre("Action").language("Telugu").durationMinutes(190).rating("UA")
            .posterUrl("https://upload.wikimedia.org/wikipedia/en/b/bf/Pushpa2TheRuleFilmPoster.jpg")
            .imdbRating(7.8).active(true).build());

        Movie m3 = movieRepo.save(Movie.builder().title("Stree 2")
            .description("The supernatural horror-comedy sequel returns with more scares and laughs.")
            .genre("Horror-Comedy").language("Hindi").durationMinutes(136).rating("UA")
            .posterUrl("https://upload.wikimedia.org/wikipedia/en/3/3b/Stree_2_film_poster.jpg")
            .imdbRating(8.1).active(true).build());

        Theatre t1 = theatreRepo.save(Theatre.builder().name("PVR Cinemas")
            .location("Phoenix Mall, Wakad").city("Pune").totalSeats(120).build());
        Theatre t2 = theatreRepo.save(Theatre.builder().name("INOX Multiplex")
            .location("Bund Garden Road").city("Pune").totalSeats(100).build());

        LocalDateTime now = LocalDateTime.now();
        Show s1 = createShow(m1, t1, now.plusHours(2), 250, 120);
        Show s2 = createShow(m1, t2, now.plusHours(5), 220, 100);
        Show s3 = createShow(m2, t1, now.plusHours(3), 280, 120);
        Show s4 = createShow(m3, t2, now.plusHours(4), 200, 100);
        Show s5 = createShow(m2, t2, now.plusDays(1), 280, 100);
        Show s6 = createShow(m3, t1, now.plusDays(1).plusHours(3), 200, 120);

        for (Show s : List.of(s1,s2,s3,s4,s5,s6)) generateSeats(s);
        log.info("Seed complete. admin@bms.com/admin123 | john@bms.com/user123");
    }

    private Show createShow(Movie m, Theatre t, LocalDateTime time, double price, int seats) {
        return showRepo.save(Show.builder().movie(m).theatre(t).showTime(time)
            .ticketPrice(price).availableSeats(seats).active(true).build());
    }

    private void generateSeats(Show show) {
        String[] rows = {"A","B","C","D","E","F","G","H","I","J"};
        int seatsPerRow = show.getAvailableSeats() / rows.length;
        for (String row : rows) {
            for (int i = 1; i <= seatsPerRow; i++) {
                seatRepo.save(Seat.builder().show(show)
                    .seatNumber(row + i).seatRow(row).status(SeatStatus.AVAILABLE).build());
            }
        }
    }
}
