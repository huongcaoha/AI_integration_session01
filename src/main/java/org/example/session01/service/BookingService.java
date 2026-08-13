package org.example.session01.service;

import org.example.session01.model.dto.request.BookingRequestDTO;
import org.example.session01.model.entity.Booking;
import org.example.session01.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    public String createBooking(BookingRequestDTO bookingRequestDTO){
        try {
            Booking booking = Booking
                    .builder()
                    .customerName(bookingRequestDTO.getCustomerName())
                    .roomType(bookingRequestDTO.getRoomType())
                    .checkInDate(bookingRequestDTO.getCheckInDate())
                    .createdAt(LocalDateTime.now())
                    .build();
            bookingRepository.save(booking);
            return "Đặt phòng thành công";
        }catch (Exception e){
            return e.getMessage();
        }
    }
}
