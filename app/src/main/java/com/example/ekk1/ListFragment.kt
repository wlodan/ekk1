package com.example.ekk1
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.AdapterView.OnItemClickListener
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.gestures.snapping.SnapPosition.Center.position
import androidx.compose.material3.NavigationBar
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.NonDisposableHandle.parent


class ListFragment :  Fragment() {






    @OptIn(InternalCoroutinesApi::class)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //val bundle = Bundle()
        val view = inflater.inflate(R.layout.fragment_list,container,false)
        val listView = view.findViewById<View>(R.id.listView) as ListView
        val floatingButtonBack = view.findViewById<View>(R.id.floatingButtonBack)
        val listItems : MutableList<String> //= ArrayList()
        //val listItems = arrayOf("d","f")
        var db = DataBaseHandler(activity?.applicationContext)
        //MysqlConnect().load_traces(activity)
        listItems = db.readData()
        val listAdapter = activity?.applicationContext?.let { ArrayAdapter(it,android.R.layout.simple_list_item_1,listItems)
        }
        //val listAdapter = ArrayAdapter(this,android.R.layout.simple_list_item_1, listItems)
        //return inflater.inflate(R.layout.fragment_list, container, false)
        listView.adapter = listAdapter
        val roadCardFragment = RoadCardFragment()
        listView.setOnItemClickListener { parent, view, position, id ->
            val bundle = Bundle()

            //bundle?.putString(R.string.bu_listViewCurrentNumberRoad.toString(),"fdfdf")
            //RoadCardFragment().arguments?.putString(R.string.bu_listViewCurrentNumberRoad.toString(),"fdfdf")
            bundle.putString(R.string.bu_listViewCurrentNumberRoad.toString(), parent.adapter.getItem(position).toString())
            //val intent = Intent(context, RoadCardFragment::class.java)
            //intent.putExtra(R.string.bu_listViewCurrentNumberRoad.toString(),parent.adapter.getItem(position).toString())
            //startActivity(intent)
            bundle.putString("aaa","kokokko")

                //roadCardFragment.arguments = bundle

            println("Clicked item :"+" "+position+ " " + parent.adapter.getItem(position).toString())

                view.findNavController().navigate(R.id.action_listFragment_to_roadCardFragment,bundle)

        }

        floatingButtonBack.setOnClickListener {
            view.findNavController().navigate(R.id.action_listFragment_to_panelFragment)
        }


        return view
    }



}