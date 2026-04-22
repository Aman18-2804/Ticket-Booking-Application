package com.bms.service;
import com.bms.dto.*;
import com.bms.exception.*;
import com.bms.model.*;
import com.bms.repository.*;
import com.bms.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepo;
    private final ShowRepository showRepo;
    private final SeatRepository seatRepo;
    private final UserRepository userRepo;

    @Transactional
    public BookingResponse book(BookingRequest req) {
        UserDetailsImpl ud = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepo.findById(ud.getId()).orElseThrow();

        Show show = showRepo.findById(req.showId).orElseThrow(() -> new ResourceNotFoundException("Show not found"));
        if (!show.isActive()) throw new BadRequestException("Show is no longer available");
        if (req.seatNumbers.size() > show.getAvailableSeats()) throw new BadRequestException("Not enough seats available");

        // Validate and lock seats
        for (String seatNum : req.seatNumbers) {
            Seat seat = seatRepo.findByShowIdAndSeatNumber(show.getId(), seatNum)
                .orElseThrow(() -> new BadRequestException("Seat not found: " + seatNum));
            if (seat.getStatus() == SeatStatus.BOOKED) throw new BadRequestException("Seat already booked: " + seatNum);
            seat.setStatus(SeatStatus.BOOKED);
            seatRepo.save(seat);
        }

        show.setAvailableSeats(show.getAvailableSeats() - req.seatNumbers.size());
        showRepo.save(show);

        Booking booking = bookingRepo.save(Booking.builder()
            .user(user).show(show).seatNumbers(req.seatNumbers)
            .totalSeats(req.seatNumbers.size())
            .totalAmount(req.seatNumbers.size() * show.getTicketPrice())
            .status(BookingStatus.CONFIRMED).build());

        return BookingResponse.from(booking);
    }

    public List<BookingResponse> myBookings() {
        UserDetailsImpl ud = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return bookingRepo.findByUserId(ud.getId()).stream().map(BookingResponse::from).toList();
    }

    public BookingResponse getById(Long id) {
        return BookingResponse.from(bookingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking not found")));
    }

    @Transactional
    public BookingResponse cancel(Long id) {
        Booking booking = bookingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        if (booking.getStatus() == BookingStatus.CANCELLED) throw new BadRequestException("Already cancelled");

        booking.setStatus(BookingStatus.CANCELLED);
        // Release seats
        for (String seatNum : booking.getSeatNumbers()) {
            seatRepo.findByShowIdAndSeatNumber(booking.getShow().getId(), seatNum)
                .ifPresent(s -> { s.setStatus(SeatStatus.AVAILABLE); seatRepo.save(s); });
        }
        Show show = booking.getShow();
        show.setAvailableSeats(show.getAvailableSeats() + booking.getTotalSeats());
        showRepo.save(show);

        return BookingResponse.from(bookingRepo.save(booking));
    }

    public List<BookingResponse> allBookings() {
        return bookingRepo.findAll().stream().map(BookingResponse::from).toList();
    }
}
