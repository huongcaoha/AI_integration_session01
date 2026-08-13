package org.example.session01.model.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.*;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class BookingRequestDTO {
    @JsonProperty(required = true)
    @JsonPropertyDescription("Tên của khách hàng đặt phòng")
    private String customerName ;
    @JsonProperty(required = true)
    @JsonPropertyDescription("Loại phòng mà khách hàng muốn đặt . Ví dụ : VIP , LUXURY , STANDARD")
    private String roomType ;
    @JsonProperty(required = true)
    @JsonPropertyDescription("Thời gian mà khách hàng muốn nhận phòng .")
    private LocalDateTime checkInDate;

}
