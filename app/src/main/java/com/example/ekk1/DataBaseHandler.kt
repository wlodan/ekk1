package com.example.ekk1

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

val DATABASE_NAME = "EkkDB"
val TABLE_TRACES_NAME = "Traces"
val TABLE_DEVICES_NAME = "Vehicles"
val TABLE_DRIVERS_NAME = "Drivers"
val TABLE_DESTINATIONS_NAME = "Destinations"
val TABLE_EVENTS_NAME = "Events"
val TABLE_EVENTS_TYPE_NAME = "Events_types"
val TABLE_ATTRIBUTES_NAME = "Attributes"
val TABLE_DEVICES_TYPES_NAME = "Devices_types"
val ID = "id"
val FOREIGN_ID = "foreign_id"
val FOREIGN_ID_1 = "foreign_id_1"
val FOREIGN_ID_2 = "foreign_id_2"
val NUMBER = "number"
val PLAN_DATE_START = "plan_date_start"
val PLAN_DATE_END = "plan_date_end"
val REAL_DATE_START = "real_date_start"
val REAL_DATE_END = "real_date_end"
val EVENT_DATETIME = "event_datetime"
val VEHICLE_1_ID = "vehicle_1_id"
val VEHICLE_2_ID = "vehicle_2_id"
val VEHICLE_3_ID = "vehicle_3_id"
val TRAILER_1_ID = "trailer_1_id"
val TRAILER_2_ID = "trailer_2_id"
val TRAILER_3_ID = "trailer_3_id"
val DRIVER_1_ID = "driver_1_id"
val DRIVER_2_ID = "driver_2_id"
val DRIVER_3_ID = "driver_3_id"
val TYPE_ID = "type_id"
val STATUS_ID = "status"
val NAME = "name"
val SURNAME = "surname"
val TOKEN = "token"
val ORDER_ID = "order_id"
val START_POINT_ID = "start_point_id"
val START_COUNTRY = "start_country"
val START_DISTRICT = "start_district"
val START_CITY = "start_city"
val START_STREET = "start_street"
val START_NUMBER = "start_number"
val START_NUMBER_PARCEL = "start_number_parcel"
val START_ZIP_CODE = "start_zip_code"
val START_LONGITUDE = "start_longitude"
val START_LATITUDE = "start_latitude"
val END_POINT_ID = "end_point_id"
val END_COUNTRY = "end_country"
val END_DISTRICT = "end_district"
val END_CITY = "end_city"
val END_STREET = "end_street"
val END_NUMBER = "end_number"
val END_NUMBER_PARCEL = "end_number_parcel"
val END_ZIP_CODE = "end_zip_code"
val END_LONGITUDE = "end_longitude"
val END_LATITUDE = "end_latitude"
val LONGITUDE = "longitude"
val LATITUDE = "latitude"
val DESCRIPTION = "description"
val DRIVER = "driver"
val DRIVER_ID = "driver_id"
val VEHICLE = "vehicle"
val TRAILER = "trailer"
val WEIGHT = "weight"
val PLACES = "places"
val DURATION = "duration"
val QUANTITY = "quantity"
val PRICE = "price"
val COST = "cost"
val ATTRIBUTE = "attribute"
val ATTRIBUTE_ID = "attribute_id"
val VARCHAR_VAL = "varchar_val"
val INTEGER_VAL = "integer_val"
val DEVICE_TYPE_ID = "device_type_id"
val TRACE = "trace"



class DataBaseHandler(context: Context?) : SQLiteOpenHelper(context,DATABASE_NAME,null,1)
{
    override fun onCreate(db: SQLiteDatabase?) {
        val createTables =
            "CREATE TABLE " + TABLE_TRACES_NAME + " (" +
                                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    FOREIGN_ID_1 + " INTEGER, " +
                                    FOREIGN_ID_2 + " INTEGER, " +
                                    NUMBER + " VARCHAR(256), " +
                                    PLAN_DATE_START +" DATETIME, " +
                                    PLAN_DATE_END + " DATETIME, " +
                                    REAL_DATE_START + " DATETIME, " +
                                    REAL_DATE_END + " DATETIME, " +
                                    VEHICLE_1_ID + " INTEGER, " +
                                    VEHICLE_2_ID + " INTEGER, " +
                                    VEHICLE_3_ID + " INTEGER, " +
                                    TRAILER_1_ID + " INTEGER, " +
                                    TRAILER_2_ID + " INTEGER, " +
                                    TRAILER_3_ID + " INTEGER, " +
                                    DRIVER_1_ID + " INTEGER, " +
                                    DRIVER_2_ID + " INTEGER, " +
                                    DRIVER_3_ID + " INTEGER, " +
                                    TYPE_ID + " INTEGER, " +
                                    STATUS_ID + " INTEGER, " +
                                    DESCRIPTION + " VARCHAR(256) " +
                                    ");" +
         "CREATE TABLE " + TABLE_DEVICES_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    FOREIGN_ID + " INTEGER, " +
                                    NUMBER + " VARCHAR(125), " +
                                    TYPE_ID + " INTEGER, " +
                                    DESCRIPTION + " VARCHAR(256) " +
                                    ");" +
         "CREATE TABLE " + TABLE_DRIVERS_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    FOREIGN_ID + " INTEGER, " +
                                    NAME + " VARCHAR(256), " +
                                    SURNAME + " VARCHAR(256), " +
                                    TOKEN + " INTEGER, " +
                                    DESCRIPTION + " VARCHAR(256) " +
                                    ");" +
         "CREATE TABLE " + TABLE_DESTINATIONS_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    TRACE + " INTEGER, " +
                                    FOREIGN_ID + " INTEGER, " +
                                    ORDER_ID + " INTEGER, " +
                                    START_POINT_ID + " INTEGER, " +
                                    START_COUNTRY + " VARCHAR(125), " +
                                    START_DISTRICT + " VARCHAR(125), " +
                                    START_CITY + " VARCHAR(125), " +
                                    START_STREET + " VARCHAR(125), " +
                                    START_NUMBER + " VARCHAR(75), " +
                                    START_NUMBER_PARCEL + " VARCHAR(75), " +
                                    START_ZIP_CODE + " VARCHAR(75), " +
                                    START_LONGITUDE + " DECIMAL(9,6), " +
                                    START_LATITUDE + " DECIMAL(8,6), " +
                                    END_POINT_ID + " INTEGER, " +
                                    END_COUNTRY + " VARCHAR(125), " +
                                    END_DISTRICT + " VARCHAR(125), " +
                                    END_CITY + " VARCHAR(125), " +
                                    END_STREET + " VARCHAR(125), " +
                                    END_NUMBER + " VARCHAR(75), " +
                                    END_NUMBER_PARCEL + " VARCHAR(75), " +
                                    END_ZIP_CODE + " VARCHAR(75), " +
                                    END_LONGITUDE + " DECIMAL(9,6), " +
                                    END_LATITUDE + " DECIMAL(8,6), " +
                                    STATUS_ID + " INTEGER, " +
                                    DESCRIPTION + " VARCHAR(256) " +
                                    ");" +
         "CREATE TABLE " + TABLE_EVENTS_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    TYPE_ID + " INTEGER, " +
                                    EVENT_DATETIME + "DATETIME, " +
                                    LONGITUDE + " DECIMAL(9,6), " +
                                    LATITUDE + " DECIMAL(8,6), " +
                                    DRIVER_ID + " INTEGER, " +
                                    VEHICLE + " INTEGER, " +
                                    TRAILER + " INTEGER, " +
                                    WEIGHT + " INTEGER, " +
                                    PLACES + " INTEGER, " +
                                    DURATION + " INTEGER, " +
                                    QUANTITY + " DECIMAL(9,4), " +
                                    PRICE + " DECIMAL(9,4), " +
                                    COST + " DECIMAL(9,4), " +
                                    ATTRIBUTE + " VARCHAR(125), " +
                                    DESCRIPTION + " VARCHAR(256) " +
                                    ");" +
         "CREATE TABLE " + TABLE_EVENTS_TYPE_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    TYPE_ID + " INTEGER, " +
                                    EVENT_DATETIME + " INTEGER, " +
                                    LONGITUDE + " INTEGER, " +
                                    LATITUDE + " INTEGER, " +
                                    DRIVER + " INTEGER, " +
                                    VEHICLE + " INTEGER, " +
                                    TRAILER + " INTEGER, " +
                                    WEIGHT + " INTEGER, " +
                                    PLACES + " INTEGER, " +
                                    DURATION + " INTEGER, " +
                                    QUANTITY + " INTEGER, " +
                                    PRICE + " INTEGER, " +
                                    COST + " INTEGER, " +
                                    ATTRIBUTE + " INTEGER " +
                                    ");" +
         "CREATE TABLE " + TABLE_ATTRIBUTES_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    ATTRIBUTE_ID + " INTEGER, " +
                                    TYPE_ID + " INTEGER, " + //Event Type id
                                    VARCHAR_VAL + " VARCHAR(125), " +
                                    INTEGER_VAL + " INTEGER " +
                                    ");" +
         "CREATE TABLE " + TABLE_DEVICES_TYPES_NAME + " (" +
                                    ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                    DEVICE_TYPE_ID + " INTEGER, " +
                                    NAME + " VARCHAR(125) " +
                                    ");"

        db?.execSQL(createTables)


    }

    override fun onUpgrade(
        p0: SQLiteDatabase?,
        p1: Int,
        p2: Int
    ) {
        TODO("Not yet implemented")
    }



    fun insertData(traces: TracesTable)
    {
        val db = this.writableDatabase
        var cv = ContentValues(

        )
        //db.execSQL("DELETE FROM Traces")
                cv.put(FOREIGN_ID_1,traces.FOREIGN_ID_1)
                cv.put(FOREIGN_ID_2,traces.FOREIGN_ID_2)
                cv.put(NUMBER,traces.NUMBER)
                cv.put(PLAN_DATE_START,traces.PLAN_DATE_START)
                cv.put(PLAN_DATE_END,traces.PLAN_DATE_END)
                cv.put(REAL_DATE_START,traces.REAL_DATE_START)
                cv.put(REAL_DATE_END,traces.REAL_DATE_END)
                cv.put(VEHICLE_1_ID,traces.VEHICLE_1_ID)
                cv.put(VEHICLE_2_ID,traces.VEHICLE_2_ID)
                cv.put(VEHICLE_3_ID,traces.VEHICLE_3_ID)
                cv.put(TRAILER_1_ID,traces.TRAILER_1_ID)
                cv.put(TRAILER_2_ID,traces.TRAILER_2_ID)
                cv.put(TRAILER_3_ID,traces.TRAILER_3_ID)
                cv.put(DRIVER_1_ID,traces.DRIVER_1_ID)
                cv.put(DRIVER_2_ID,traces.DRIVER_2_ID)
                cv.put(DRIVER_3_ID,traces.DRIVER_3_ID)
                cv.put(TYPE_ID,traces.TYPE_ID)
                cv.put(STATUS_ID,traces.STATUS_ID)
                cv.put(DESCRIPTION,traces.DESCRIPTION)
        var result = db.insert(TABLE_TRACES_NAME, null, cv)
println("D.W. instert to sqlite")
        if(result == -1.toLong())
            println("Failed")
        else
            println("Success")
    }

    fun readData() : MutableList<String>
    {
        var list : MutableList<String> = ArrayList()
        val db = this.readableDatabase
        println("stest1")

        val query = "SELECT number, foreign_id_1 FROM 'Traces'"
        val result = db.rawQuery(query,null)
        /*result.moveToFirst()
        result.moveToNext()
        println(result.getColumnName(0))
        println(result.getColumnName(1))
        println(result.getColumnName(2))
        println(result.getColumnName(3))
        println(result.getColumnName(4))
        println(result.getColumnName(5))
        println(result.getColumnName(6))
        println(result.getColumnName(7))
        println(result.getColumnName(8))
        println(result.getColumnName(9))
        println(result.getColumnName(10))
        println(result.getColumnName(11))
        println(result.getColumnName(12))
        println(result.getColumnName(13))
        println(result.getColumnName(14))
        println(result.getColumnName(15))
        println(result.getColumnName(16))
        println(result.getColumnName(17))
        println(result.getColumnName(18))
        println(result.getColumnName(19))
        //println(result.getColumnName(20))*/
        //result.getColumnName(1)
        //println(result.getString(0))
        //println(result.moveToNext(1))
        println("stest22")
        //println(result.getString(1))

                if(result.moveToNext()){
                    do {
                        println("D.W. read")
                        //var TracesTable = TracesTable()
                        list.add(result.getString(0))
                        println(result.getString(0)+"xcxxx")
                    }while
                            (result.moveToNext())
                        //println(result.getString(3).toString())

                }

            result.close()
            db.close()

            return list

    }

    fun cleanTraces(){
        val db = this.writableDatabase
        db.execSQL("DELETE FROM Traces")
        db.close()
    }

    fun deleteTable() //: MutableList<TracesTable>
    {
        val db = this.readableDatabase
        println("stest1")
        val query1 = "DROP TABLE 'Traces'"
        val query2  =
        "CREATE TABLE " + TABLE_TRACES_NAME + " (" +
                ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FOREIGN_ID_1 + " INTEGER, " +
                FOREIGN_ID_2 + " INTEGER, " +
                NUMBER + " VARCHAR(256), " +
                PLAN_DATE_START +" DATETIME, " +
                PLAN_DATE_END + " DATETIME, " +
                REAL_DATE_START + " DATETIME, " +
                REAL_DATE_END + " DATETIME, " +
                VEHICLE_1_ID + " INTEGER, " +
                VEHICLE_2_ID + " INTEGER, " +
                VEHICLE_3_ID + " INTEGER, " +
                TRAILER_1_ID + " INTEGER, " +
                TRAILER_2_ID + " INTEGER, " +
                TRAILER_3_ID + " INTEGER, " +
                DRIVER_1_ID + " INTEGER, " +
                DRIVER_2_ID + " INTEGER, " +
                DRIVER_3_ID + " INTEGER, " +
                TYPE_ID + " INTEGER, " +
                STATUS_ID + " INTEGER, " +
                DESCRIPTION + " VARCHAR(256) " +
                ");"
        //db.execSQL(query1)
        //db.execSQL(query2)
        db.execSQL("DELETE FROM Traces")
    }
}
