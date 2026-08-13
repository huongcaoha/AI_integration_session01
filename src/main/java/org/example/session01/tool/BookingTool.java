package org.example.session01.tool;

import org.example.session01.model.dto.request.BookingRequestDTO;
import org.example.session01.service.BookingService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

@Component
public class BookingTool {
    @Autowired
    private BookingService bookingService;
    @Tool
    @Description("Phương thức này dùng để đặt phòng cho khách hàng")
    public String createBooking(BookingRequestDTO bookingRequestDTO){
        return bookingService.createBooking(bookingRequestDTO);
    }
}
