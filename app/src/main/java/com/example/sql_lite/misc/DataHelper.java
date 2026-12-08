package com.example.sql_lite.misc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class DataHelper  {

    private static final String DBNAME ="db_mahasiswa.db";
    private  String DB_PATH ="/data/data/com.example.sql_lite.misc/";
    private final  Context myContext;
    private   SQLiteOpenHelper SQLiteHelper;
    public SQLiteDatabase myDataBase;

    public DataHelper( Context context) {
        this.myContext = context;
        try {
            copyDataBase();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.SQLiteHelper =new SQLiteOpenHelper(context,this.DBNAME,null,1){
            @Override
            public void onCreate(SQLiteDatabase db) {

            }

            @Override
            public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

            }
        };
    }
    public void createDatabase() {
        if (!checkDatabase()){
            this.SQLiteHelper.getReadableDatabase().close();
            try{
                copyDataBase();
            } catch (Exception e) {
                throw new Error("Error copying Database");
            }
        }
    }


    private void copyDataBase(){
        InputStream mInput = this.myContext.getResources().getAssets().open(this.DBNAME);
        String outFileName = this.DB_PATH;
        File createOutFile = new File(outFileName);
        if (!createOutFile.exists()){
            createOutFile.mkdirs();
        }

        String outFileName2 = outFileName + DBNAME;
        File createOutFile2 = new File(outFileName2);
        if (!createOutFile2.exists()){
            createOutFile2.createNewFile();
            OutputStream mOutput = new FileOutputStream(outFileName2);
            byte[]mBuffer = new byte[1024];
            while (true){
                int read = mInput.read(mBuffer);
                int mlength = read;
                if (read > 0 ) {
                    mOutput.write(mBuffer,0,mlength);
                }
            }
        }
    }

    private void openDatabase() {
        myDataBase = SQLiteDatabase.openDatabase(DB_PATH)
    }
    private boolean checkDatabase(){
        SQLiteDatabase checkDB = null;
        try {
            checkDB = SQLiteDatabase.openDatabase(this.DB_PATH + this.DBNAME,null, SQLiteDatabase.OPEN_READONLY);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (checkDB != null){
            checkDB.close();
        }
        if (checkDB != null){
            return true;
        }
        return false;
    }
}




