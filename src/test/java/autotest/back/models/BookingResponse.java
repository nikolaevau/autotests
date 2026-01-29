package autotest.back.models;


public class BookingResponse {


    private Integer bookingid;
    private BookingRequest booking;



    public Integer getBookingid() {
        return bookingid;
    }
    public void setBookingid(Integer bookingid) {
        this.bookingid = bookingid;
    }


    public BookingRequest getBooking() {
        return booking;
    }
    public void setBooking(BookingRequest booking) {
        this.booking = booking;
    }


}
