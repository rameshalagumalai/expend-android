package com.flag.expend.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.flag.expend.models.Account;
import com.flag.expend.models.DropDownAccount;
import com.flag.expend.models.Category;
import com.flag.expend.models.Color;
import com.flag.expend.models.Expense;
import com.flag.expend.models.StatsCategory;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(@Nullable Context context) {
        super(context, "expense_tracker_db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String colors[] = {"#0096FF", "#7DCE13", "#FF1E00", "#F675A8", "#000000", "#FEDB39", "#A2B5BB", "#F77E21", "#FEFBF6", "#876445", "#C689C6"};
        String createColorStatement = "CREATE TABLE color(id INTEGER PRIMARY KEY AUTOINCREMENT, color_code TEXT NOT NULL)",
                createCategoryStatement = "CREATE TABLE category (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, color INTEGER NOT NULL, FOREIGN KEY (color) REFERENCES color(id))",
                createAccountStatement = "CREATE TABLE account (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL)",
                createExpenseStatement = "CREATE TABLE expense (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, amount DOUBLE NOT NULL, time_stamp NOT NULL DEFAULT(strftime('%s', 'now')), category INTEGER, account INTEGER, FOREIGN KEY (category) REFERENCES category(id) ,FOREIGN KEY (account) REFERENCES account(id))";
        sqLiteDatabase.execSQL(createCategoryStatement);
        sqLiteDatabase.execSQL(createAccountStatement);
        sqLiteDatabase.execSQL(createExpenseStatement);
        sqLiteDatabase.execSQL(createColorStatement);
        for(String color : colors){
            sqLiteDatabase.execSQL("INSERT INTO color (color_code) VALUES ('" + color + "')");
        }
        sqLiteDatabase.execSQL("INSERT INTO category (name, color) VALUES ('Regular', 7)");
        sqLiteDatabase.execSQL("INSERT INTO account (name) VALUES ('None')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    public List<Category> getCategories(){
        List<Category> categoryList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT category.id, category.name, color.color_code from category inner join color ON category.color = color.id";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                categoryList.add(new Category(cursor.getInt(0), cursor.getString(1), cursor.getString(2)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return categoryList;
    }

    public List<DropDownAccount> getDropDownAccounts(){
        List<DropDownAccount> dropDownAccountList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM account";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                dropDownAccountList.add(new DropDownAccount(cursor.getInt(0), cursor.getString(1)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return dropDownAccountList;
    }

    public List<Expense> getExpenses(String date){
        List<Expense> expenseList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "select expense.id, expense.name, category.name, account.name, color.color_code, expense.amount from expense INNER JOIN category ON expense.category = category.id INNER JOIN color ON category.color = color.id INNER join account ON expense.account = account.id where date(expense.time_stamp, 'unixepoch', 'localtime') = '" + date + "'";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                expenseList.add(new Expense(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getDouble(5)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return expenseList;
    }

    public double getTotal(String date){
        double total = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT sum(amount) FROM expense WHERE date(expense.time_stamp, 'unixepoch', 'localtime') = '" + date + "'";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            total = cursor.getDouble(0);
        }
        db.close();
        return total;
    }

    public boolean addNewExpense(String name, Double amount, int category, int account){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("amount", amount);
        cv.put("category", category);
        cv.put("account", account);
        long insert = db.insert("expense", null, cv);
        db.close();
        if(insert == -1){
            return false;
        }
        return true;
    }

    public List<Color> getUnusedColors(){
        List<Color> colorList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT id, color_code from color WHERE id NOT IN (SELECT color from category)";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                colorList.add(new Color(cursor.getInt(0), cursor.getString(1)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return colorList;
    }

    public boolean createCategory(String categoryName, int colorId){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", categoryName);
        cv.put("color", colorId);
        long insert = db.insert("category", null, cv);
        db.close();
        if(insert == -1){
            return false;
        }
        return true;
    }

    public double getCategoryExpense(int categoryId){
        double total = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT sum(amount) FROM expense WHERE category = " + categoryId;
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            total = cursor.getDouble(0);
        }
        return total;
    }

    public List<StatsCategory> getStatsCategoryList(String date){
        List<StatsCategory> statsCategoryList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT category.id, category.name, color.color_code, count(expense.name), sum(expense.amount) s from expense INNER join category on expense.category = category.id INNER JOIN color on category.color = color.id where date(expense.time_stamp, 'unixepoch', 'localtime') = '" + date + "' GROUP by category.id ORDER BY s DESC";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                statsCategoryList.add(new StatsCategory(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getInt(3), cursor.getDouble(4)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return statsCategoryList;
    }

    public boolean createAccount(String accountName){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", accountName);
        long insert = db.insert("account", null, cv);
        db.close();
        if(insert == -1){
            return false;
        }
        return true;
    }

    public List<Account> getAccounts(){
        List<Account> accountList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT account.id, account.name, sum(expense.amount) FROM expense INNER JOIN account ON expense.account = account.id WHERE NOT account.id = 1 GROUP BY expense.account";
        Cursor cursor = db.rawQuery(query, null);
        if(cursor.moveToFirst()){
            do{
                accountList.add(new Account(cursor.getInt(0), cursor.getString(1), cursor.getDouble(2)));
            }
            while (cursor.moveToNext());
        }
        db.close();
        return accountList;
    }

    public boolean updateExpense(int id, String name, double amount, int category, int account){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("amount", amount);
        cv.put("category", category);
        cv.put("account", account);
        long update = db.update("expense", cv, "id = ?", new String[] {Integer.toString(id)});
        db.close();
        if(update == -1){
            return false;
        }
        return true;
    }

    public boolean deleteExpense(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        long delete = db.delete("expense", "id = ?", new String[] {Integer.toString(id)});
        db.close();
        if(delete == -1){
            return false;
        }
        return true;
    }

}
