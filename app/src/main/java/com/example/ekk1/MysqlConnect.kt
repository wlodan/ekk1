package com.example.ekk1

import android.content.Context
import android.os.StrictMode
import android.widget.EditText
import android.widget.TextView
import androidx.core.content.edit
import androidx.fragment.app.FragmentActivity
import java.sql.DriverManager
import java.sql.SQLException


class MysqlConnect  {

    protected var ip = "jdbc:mysql://dwapp.cba.pl:3306/morzejek?useUnicode=true&characterEncoding=UTF-8&zeroDateTimeBehavior=convertToNull&serverTimezone=GMT"
    protected var user = "morzejek"
    protected var pas = "iboirkndhb11Q"


    fun connection(login: TextView, token: EditText, activity: FragmentActivity?): String? {
        try {
            println("\nOK  1 ! \n")
            val policy = StrictMode.ThreadPolicy.Builder().permitAll().build()
            val url = ip
            StrictMode.setThreadPolicy(policy)

                //"jdbc:mysql://dwapp.cba.pl:3306/morzejek?useUnicode=true&characterEncoding=UTF-8&zeroDateTimeBehavior=convertToNull&serverTimezone=GMT"
            val connect = DriverManager.getConnection(url, user, pas)

            println("\n OK 2 ! \n")

            val state = connect.prepareStatement("SELECT * from User WHERE access = ? limit 1")
            //val state = connect.prepareStatement("SELECT * from user")
            state.setString(1, token.text.toString())
            val mysql_reques = state.executeQuery()
            mysql_reques?.next()
            println(mysql_reques.getString("name") + " " + mysql_reques.getString("surname"))
            val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)
            sharedPref?.edit(commit = true) {


                this.putBoolean(R.string.sp_is_login_user.toString(), true)
                this.putString(R.string.sp_user_full_name.toString(),
                    mysql_reques.getString("name") + " " + mysql_reques.getString("surname")
                )
                this.putString(R.string.sp_user_name.toString(),
                    mysql_reques.getString("name")
                )
                this.putString(R.string.sp_user_surname.toString(),
                    mysql_reques.getString("surname")
                )
                this.putInt(R.string.sp_driver_id.toString(),
                    mysql_reques.getInt("foreign_id_1")
                )


            }

            val is_user_login = sharedPref?.getString("key", "defaultValue")
            return is_user_login
            //return reques.getString("name") + " " + reques.getString("surname")
        } catch (e: SQLException) {
            println(e)

            println("\nNOT OK  2 ! \n")
            e.printStackTrace()
            println("\nNOT OK  1 ! \n")

        }
        return null
    }


    fun load_traces(activity: FragmentActivity?) {
        try {
            println("\nOK  1 ! \n")
            val policy = StrictMode.ThreadPolicy.Builder().permitAll().build()
            val url = ip
            StrictMode.setThreadPolicy(policy)

            //"jdbc:mysql://dwapp.cba.pl:3306/morzejek?useUnicode=true&characterEncoding=UTF-8&zeroDateTimeBehavior=convertToNull&serverTimezone=GMT"
            val connect = DriverManager.getConnection(url, user, pas)

            println("\n OK 2 ! \n")
            val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)
            val driver_id = sharedPref?.getInt(R.string.sp_driver_id.toString(), 0)

            var db = DataBaseHandler(activity?.applicationContext)
            db.cleanTraces()
            val state = connect.prepareStatement("SELECT * from Traces")
            //val state = connect.prepareStatement("SELECT * from user")
            //state.setString(1, driver_id.toString())
            //state.setString(2, driver_id.toString())
            //state.setString(3, driver_id.toString())

            //state.resultSet

            val mysql_reques = state.executeQuery()
            //println(mysql_reques.getString("number"))

            //mysql_reques.next()
            println("jj1")
            //println(mysql_reques.getString("number"))
            println("jj2")

            //mysql_reques?.next()
            //val list: List<String> = ArrayList()
            while (mysql_reques.next()){
                println(println(mysql_reques.getString("number")))
                var traces =  TracesTable(
                    mysql_reques.getInt("foreign_id_1"),
                    mysql_reques.getInt("foreign_id_2"),
                    mysql_reques.getString("number"),
                    mysql_reques.getString("start_planning"),
                    mysql_reques.getString("end_planning"),
                    mysql_reques.getString("start_real"),
                    mysql_reques.getString("end_real"),
                    mysql_reques.getInt("vehicle_1"),
                    mysql_reques.getInt("vehicle_2"),
                    mysql_reques.getInt("vehicle_3"),
                    mysql_reques.getInt("trailer_1"),
                    mysql_reques.getInt("trailer_2"),
                    mysql_reques.getInt("trailer_3"),
                    mysql_reques.getInt("driver_1_id"),
                    mysql_reques.getInt("driver_2_id"),
                    mysql_reques.getInt("driver_3_id"),
                    mysql_reques.getInt("type_id"),
                    mysql_reques.getInt("status_id"),
                    mysql_reques.getString("description")
                )
                println(println("hhh"+mysql_reques.getString("number")))
                db.insertData(traces)
            }
            //println(mysql_reques.getString("number") + " " + mysql_reques.getString("surname"))

            //sharedPref?.edit(commit = true) {
            //    this.putBoolean(R.string.sp_is_login_user.toString(), true)
            //}


            //return is_user_login
            //return reques.getString("name") + " " + reques.getString("surname")
        } catch (e: SQLException) {
            println(e)

            println("\nNOT OK  2 ! \n")
            e.printStackTrace()
            println("\nNOT OK  1 ! \n")

        }

    }

    fun read_traces(activity: FragmentActivity?) {
        var db = DataBaseHandler(activity?.applicationContext)

        //db.deleteTable()
        //db.readData()
    }
}