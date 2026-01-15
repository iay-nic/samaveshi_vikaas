package rural.samaveshi_vikaas.Upload.room;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
@androidx.room.Dao
public interface ImageVideoDao {

    // below method is use to
    // add data to database.
  @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ImageVideoEntity model);

    // below method is use to update
    // the data in our database.
    @Update
    void update(ImageVideoEntity model);

    // below line is use to delete a
    // specific course in our database.
    @Delete
    void delete(ImageVideoEntity model);

    // on below line we are making query to
    // delete all courses from our database.
    @Query("DELETE FROM image_video_table")
    void deleteAllCourses();

    // below line is to read all the courses from our database.
    // in this we are ordering our courses in ascending order
    // with our course name.
    @Query("SELECT * FROM image_video_table ORDER BY id ASC")
    LiveData<List<ImageVideoEntity>> getAllCourses();
}
