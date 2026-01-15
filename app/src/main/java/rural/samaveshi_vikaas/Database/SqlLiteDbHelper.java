package rural.samaveshi_vikaas.Database;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;

import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class SqlLiteDbHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_PATH = "/data/data/rural.samaveshi_vikaas/databases/";
    private static final String DATABASE_NAME = "GKRAdb";
    private static final String TABLE_CONTACT = "Encryption";
    private SQLiteDatabase db;
    private static final String KEY_NAME = "Key";


    Context ctx;

    public SqlLiteDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        ctx = context;
    }

    public Encryption Get_ContactDetails() {
        SQLiteDatabase db = this.getWritableDatabase("Pass@12345");
        Cursor cursor = db.query(TABLE_CONTACT, new String[]{KEY_NAME}, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Encryption cont = new Encryption(cursor.getString(0));
            cursor.close();
            db.close();
            return cont;
        }
        return null;
    }

    public void CopyDataBaseFromAsset() throws IOException {
        InputStream in = ctx.getAssets().open("GKRAdb");
        String outputFileName = DATABASE_PATH + DATABASE_NAME;
        File databaseFile = new File("/data/data/rural.samaveshi_vikaas/databases");
        if (!databaseFile.exists()) {
            databaseFile.mkdir();
        }
        OutputStream out = new FileOutputStream(outputFileName);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = in.read(buffer)) > 0) {
            out.write(buffer, 0, length);
        }
        out.flush();
        out.close();
        in.close();

    }


    public void openDataBase() throws SQLException {
        String path = DATABASE_PATH + DATABASE_NAME;
        db = SQLiteDatabase.openDatabase(path, "Pass@12345", null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.CREATE_IF_NECESSARY);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO Auto-generated method stub

    }
}

//public class SqlLiteDbHelper extends SQLiteOpenHelper {
//
//    private static final int DATABASE_VERSION = 1;
//    private static final String DATABASE_PATH = "/data/data/rural.sajhekadam/databases/";
//    private static final String DATABASE_NAME = "GKRAdb";
//    private static final String TABLE_CONTACT = "Encryption";
//    private SQLiteDatabase db;
//    private static final String KEY_NAME = "Key";
//
//
//    Context ctx;
//
//    public SqlLiteDbHelper(Context context) {
//        super(context, DATABASE_NAME, null, DATABASE_VERSION);
//        ctx = context;
//    }
//
//    public Encryption Get_ContactDetails() {
//        SQLiteDatabase db = this.getWritableDatabase("Pass@12345");
//        Cursor cursor = db.query(TABLE_CONTACT, new String[]{KEY_NAME}, null, null, null, null, null);
//        if (cursor != null && cursor.moveToFirst()) {
//            Encryption cont = new Encryption(cursor.getString(0));
//            cursor.close();
//            db.close();
//            return cont;
//        }
//        return null;
//    }
//
//    public void CopyDataBaseFromAsset() throws IOException {
//        InputStream in = ctx.getAssets().open("GKRAdb");
//        String outputFileName = DATABASE_PATH + DATABASE_NAME;
//        File databaseFile = new File("/data/data/rural.sajhekadam/databases");
//        if (!databaseFile.exists()) {
//            databaseFile.mkdir();
//        }
//        OutputStream out = new FileOutputStream(outputFileName);
//        byte[] buffer = new byte[1024];
//        int length;
//        while ((length = in.read(buffer)) > 0) {
//            out.write(buffer, 0, length);
//        }
//        out.flush();
//        out.close();
//        in.close();
//
//    }
//
//
//    public void openDataBase() throws SQLException {
//        String path = DATABASE_PATH + DATABASE_NAME;
//        db = SQLiteDatabase.openDatabase(path, "Pass@12345", null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.CREATE_IF_NECESSARY);
//    }
//
//    @Override
//    public void onCreate(SQLiteDatabase db) {
//
//    }
//
//    @Override
//    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
//        // TODO Auto-generated method stub
//
//    }
//}
