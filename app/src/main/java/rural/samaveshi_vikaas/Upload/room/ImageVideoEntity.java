package rural.samaveshi_vikaas.Upload.room;


import androidx.room.Entity;
import androidx.room.PrimaryKey;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
@Entity(tableName = "image_video_table")
public class ImageVideoEntity {

    @PrimaryKey
    private int id;

    // below line is a variable
    // for course name.
    private String image1;
    private String image2;
    private String image3;
    private String EyeBlink;
    private String EventStartDate;
    private String EventEndDate;
    private String EventMode;
    private String EventDetails;
    private String Janbh;
//    private String JanBhagdari;


    public String getEventStartDate() {
        return EventStartDate;
    }

    public void setEventStartDate(String eventStartDate) {
        EventStartDate = eventStartDate;
    }

    public String getEventEndDate() {
        return EventEndDate;
    }

    public void setEventEndDate(String eventEndDate) {
        EventEndDate = eventEndDate;
    }

    public String getEventMode() {
        return EventMode;
    }

    public void setEventMode(String eventMode) {
        EventMode = eventMode;
    }

    public String getEventDetails() {
        return EventDetails;
    }

    public void setEventDetails(String eventDetails) {
        EventDetails = eventDetails;
    }

    public String getJanbh() {
        return Janbh;
    }

    public void setJanbh(String janbh) {
        Janbh = janbh;
    }



    public ImageVideoEntity(int id, String image1, String image2, String image3, String EyeBlink) {
        this.id = id;
//        this.EventEndDate=EventEndDate;
//        this.EventDetails=EventDetails;
//        this.EventStartDate=EventStartDate;
//        this.EventMode=EventMode;
//        this.Janbh=Janbh;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
        this.EyeBlink = EyeBlink;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getImage3() {
        return image3;
    }

    public void setImage3(String image3) {
        this.image3 = image3;
    }

    public String getEyeBlink() {
        return EyeBlink;
    }

    public void setEyeBlink(String eyeBlink) {
        EyeBlink = eyeBlink;
    }
}
