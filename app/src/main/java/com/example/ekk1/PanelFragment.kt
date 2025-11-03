package com.example.ekk1

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.text.Layout
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.edit
import androidx.navigation.Navigation
import androidx.navigation.findNavController


class PanelFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //return super.onCreateView(inflater, container, savedInstanceState)
        val view = inflater.inflate(R.layout.fragment_panel,container,false)
        val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)
        val panel_name_user_text = view.findViewById<View>(R.id.panel_name_user_text) as TextView
        val panel_surname_user_text = view.findViewById<View>(R.id.panel_surname_user_text) as TextView
        //val logout_button = view.findViewById<View>(R.id.logout_button) as Button
        val traces_layout = view.findViewById<View>(R.id.panel_linearLayout_traces) as LinearLayout
        val setting_layout = view.findViewById<View>(R.id.panel_linearLayout_setting) as LinearLayout
        val logout_layout = view.findViewById<View>(R.id.panel_linearLayout_logout) as LinearLayout

        //MysqlConnect().read_traces(activity)



        panel_name_user_text.text = sharedPref?.getString(R.string.sp_user_name.toString(), "defaultValue")
        panel_surname_user_text.text = sharedPref?.getString(R.string.sp_user_surname.toString(), "defaultValue")

        traces_layout.setOnClickListener {

          //  view.findNavController().navigate(R.id.action_panelFragment_to_listFragment)
            view.findNavController().navigate(R.id.action_panelFragment_to_listFragment)
        }

        logout_layout.setOnClickListener {
            //val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)


            sharedPref?.edit(commit = true) {

                panel_name_user_text.text = sharedPref.getString("", "defaultValue")
                panel_surname_user_text.text = sharedPref.getString("", "defaultValue")
                this.putBoolean(R.string.sp_is_login_user.toString(), false)
            }
            //MysqlConnect().connection(login, token, activity )?.let {
            //view.findNavController().navigate(R.id.action_panelFragment_to_listFragment)

            //}?: print("error")
            //text.text = "Błąd logowania"


            //Navigation.findNavController(view).navigate(R.id.action_loginFragment_to_panelFragment)
        }
        setting_layout.setOnClickListener {
            //MysqlConnect().load_traces(activity)
            MysqlConnect().read_traces(activity)
        }
        return view
    }




}