package com.example.ekk1

import android.R.attr.defaultValue
import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.core.content.edit
import androidx.navigation.Navigation


class LoginFragment : Fragment() {

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //return super.onCreateView(inflater, container, savedInstanceState)
        val view = inflater.inflate(R.layout.fragment_login,container,false)
        val login_button = view.findViewById<View>(R.id.login_button) as Button
        val login = view.findViewById<View>(R.id.name_text) as TextView
        val token = view.findViewById<View>(R.id.access_editTextNumberSigned) as EditText
        val text = view.findViewById<View>(R.id.textView2) as TextView

        val myClass: LoginFragment = LoginFragment()
        //val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)
        val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE)


        sharedPref?.edit(commit = true) {
            login.text = sharedPref.getString(R.string.sp_user_full_name.toString(), "")
            this.putString("key", "value669")
        }

        //val highScore = sharedPref?.getString("key", "defaultValue")

        login_button.setOnClickListener {
            MysqlConnect().connection(login, token, activity )?.let {
                MysqlConnect().load_traces(activity)
                Navigation.findNavController(view).navigate(R.id.action_loginFragment_to_panelFragment)

            }?: print("error")
            text.text = "Błąd logowania"


            //Navigation.findNavController(view).navigate(R.id.action_loginFragment_to_panelFragment)
        }
        return view
    }
    }



