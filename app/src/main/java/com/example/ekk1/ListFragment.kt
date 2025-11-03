package com.example.ekk1
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.navigation.findNavController


class ListFragment : Fragment() {




    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_list,container,false)
        val listView = view?.findViewById<View>(R.id.listView) as ListView
        val listItems : MutableList<String> //= ArrayList()
        //val listItems = arrayOf("d","f")
        var db = DataBaseHandler(activity?.applicationContext)
        //MysqlConnect().load_traces(activity)
        listItems = db.readData()
        val listAdapter = activity?.applicationContext?.let { ArrayAdapter(it,android.R.layout.simple_list_item_1,listItems) }
        //val listAdapter = ArrayAdapter(this,android.R.layout.simple_list_item_1, listItems)
        //return inflater.inflate(R.layout.fragment_list, container, false)
        listView.adapter = listAdapter
        return view
    }

}