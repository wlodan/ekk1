package com.example.ekk1

import java.sql.Timestamp

class TracesTable {
    //var ID : Int = 0
    var FOREIGN_ID_1 : Int = 0
    var FOREIGN_ID_2 : Int = 0
    var NUMBER : String = ""
    var PLAN_DATE_START : String = ""
    var PLAN_DATE_END : String = ""
    var REAL_DATE_START : String = ""
    var REAL_DATE_END : String = ""
    var VEHICLE_1_ID : Int = 0
    var VEHICLE_2_ID : Int = 0
    var VEHICLE_3_ID : Int = 0
    var TRAILER_1_ID : Int = 0
    var TRAILER_2_ID : Int = 0
    var TRAILER_3_ID : Int = 0
    var DRIVER_1_ID : Int = 0
    var DRIVER_2_ID : Int = 0
    var DRIVER_3_ID : Int = 0
    var TYPE_ID : Int = 0
    var STATUS_ID : Int = 0
    var DESCRIPTION : String = ""

    constructor(
        //ID:Int,
        FOREIGN_ID_1:Int,
        FOREIGN_ID_2: Int,
        NUMBER : String,
        PLAN_DATE_START : String,
        PLAN_DATE_END : String,
        REAL_DATE_START : String,
        REAL_DATE_END : String,
        VEHICLE_1_ID : Int,
        VEHICLE_2_ID : Int,
        VEHICLE_3_ID : Int,
        TRAILER_1_ID : Int,
        TRAILER_2_ID : Int,
        TRAILER_3_ID : Int,
        DRIVER_1_ID : Int,
        DRIVER_2_ID : Int,
        DRIVER_3_ID : Int,
        TYPE_ID : Int,
        STATUS_ID : Int,
        DESCRIPTION : String
    ){
        //this.ID = ID
        this.FOREIGN_ID_1 = FOREIGN_ID_1
        this.FOREIGN_ID_2 = FOREIGN_ID_2
        this.NUMBER = NUMBER
        this.PLAN_DATE_START = PLAN_DATE_START
        this.PLAN_DATE_END = PLAN_DATE_END
        this.REAL_DATE_START = REAL_DATE_START
        this.REAL_DATE_END = REAL_DATE_END
        this.VEHICLE_1_ID = VEHICLE_1_ID
        this.VEHICLE_2_ID = VEHICLE_2_ID
        this.VEHICLE_3_ID = VEHICLE_3_ID
        this.TRAILER_1_ID = TRAILER_1_ID
        this.TRAILER_2_ID = TRAILER_2_ID
        this.TRAILER_3_ID = TRAILER_3_ID
        this.DRIVER_1_ID = DRIVER_1_ID
        this.DRIVER_2_ID = DRIVER_2_ID
        this.DRIVER_3_ID = DRIVER_3_ID
        this.TYPE_ID = TYPE_ID
        this.STATUS_ID = STATUS_ID
        this.DESCRIPTION = DESCRIPTION
    }



}