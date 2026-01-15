package rural.samaveshi_vikaas.Upload.room;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import java.util.List;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class ImageVideoRepo {

    // below line is the create a variable
    // for dao and list for all courses.
    private ImageVideoDao dao;
    private LiveData<List<ImageVideoEntity>> allCourses;

    // creating a constructor for our variables
    // and passing the variables to it.
    public ImageVideoRepo(Application application) {
        ImageVideoDatabase database = ImageVideoDatabase.getInstance(application);
        dao = database.ImageVideoDao();
        allCourses = dao.getAllCourses();
    }

    // creating a method to insert the data to our database.
    public void insert(ImageVideoEntity model) {
        new InsertCourseAsyncTask(dao).execute(model);
    }

    // creating a method to update data in database.
    public void update(ImageVideoEntity model) {
        new UpdateCourseAsyncTask(dao).execute(model);
    }

    // creating a method to delete the data in our database.
    public void delete(ImageVideoEntity model) {
        new DeleteCourseAsyncTask(dao).execute(model);
    }

    // below is the method to delete all the courses.
    public void deleteAllImages() {
        new DeleteAllCoursesAsyncTask(dao).execute();
    }

    // below method is to read all the courses.
    public LiveData<List<ImageVideoEntity>> getAllImages() {
        return allCourses;
    }

    // we are creating a async task method to insert new course.
    private static class InsertCourseAsyncTask extends AsyncTask<ImageVideoEntity, Void, Void> {
        private ImageVideoDao dao;

        private InsertCourseAsyncTask(ImageVideoDao dao) {
            this.dao = dao;
        }

        @Override
        protected Void doInBackground(ImageVideoEntity... model) {
            // below line is use to insert our modal in dao.
            dao.insert(model[0]);
            return null;
        }
    }

    // we are creating a async task method to update our course.
    private static class UpdateCourseAsyncTask extends AsyncTask<ImageVideoEntity, Void, Void> {
        private ImageVideoDao dao;

        private UpdateCourseAsyncTask(ImageVideoDao dao) {
            this.dao = dao;
        }

        @Override
        protected Void doInBackground(ImageVideoEntity... models) {
            // below line is use to update
            // our modal in dao.
            dao.update(models[0]);
            return null;
        }
    }

    // we are creating a async task method to delete course.
    private static class DeleteCourseAsyncTask extends AsyncTask<ImageVideoEntity, Void, Void> {
        private ImageVideoDao dao;

        private DeleteCourseAsyncTask(ImageVideoDao dao) {
            this.dao = dao;
        }

        @Override
        protected Void doInBackground(ImageVideoEntity... models) {
            // below line is use to delete
            // our course modal in dao.
            dao.delete(models[0]);
            return null;
        }
    }

    // we are creating a async task method to delete all courses.
    private static class DeleteAllCoursesAsyncTask extends AsyncTask<Void, Void, Void> {
        private ImageVideoDao dao;
        private DeleteAllCoursesAsyncTask(ImageVideoDao dao) {
            this.dao = dao;
        }
        @Override
        protected Void doInBackground(Void... voids) {
            // on below line calling method
            // to delete all courses.
            dao.deleteAllCourses();
            return null;
        }
    }

}
