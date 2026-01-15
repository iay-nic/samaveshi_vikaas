package rural.samaveshi_vikaas.Upload.room;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class ViewModel extends AndroidViewModel {

    // creating a new variable for course repository.
    private ImageVideoRepo repository;

    // below line is to create a variable for live
    // data where all the courses are present.
    private LiveData<List<ImageVideoEntity>> allCourses;

    // constructor for our view modal.
    public ViewModel(@NonNull Application application) {
        super(application);
        repository = new ImageVideoRepo(application);
        allCourses = repository.getAllImages();
    }

    // below method is use to insert the data to our repository.
    public void insert(ImageVideoEntity model) {
        repository.insert(model);
    }

    // below line is to update data in our repository.
    public void update(ImageVideoEntity model) {
        repository.update(model);
    }

    // below line is to delete the data in our repository.
    public void delete(ImageVideoEntity model) {
        repository.delete(model);
    }

    // below method is to delete all the courses in our list.
    public void deleteAllImages() {
        repository.deleteAllImages();
    }

    // below method is to get all the courses in our list.
    public LiveData<List<ImageVideoEntity>> getAllImages() {
        return allCourses;
    }
}