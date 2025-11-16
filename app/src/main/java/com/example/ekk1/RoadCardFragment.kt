package com.example.ekk1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.findNavController


class RoadCardFragment : Fragment() {
    private var param1: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString("aaa")

        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //var arg1: String? = null

        //val intent = Intent(context, RoadCardFragment::class.java)
        //val data = savedInstanceState.

        val bundle = Bundle()
        val view = inflater.inflate(R.layout.fragment_road_card,container,false)
        val buttonBack = view.findViewById<View>(R.id.roadBack) as Button
        val textRoad = view.findViewById<View>(R.id.textView_trace_number) as TextView
        textRoad.text = arguments?.getString(R.string.bu_listViewCurrentNumberRoad.toString())
        //textRoad.text = savedInstanceState?.getString(R.string.bu_listViewCurrentNumberRoad.toString()) //data?.getString(R.string.bu_listViewCurrentNumberRoad.toString()) //bundle.getString("fsdfdsf")
        buttonBack.text = arguments?.getString("aaa").toString()//savedInstanceState?.getString(R.string.bu_listViewCurrentNumberRoad.toString())
        //buttonBack.text = "dsdsdsdsd"
        buttonBack.setOnClickListener {
            //println(bundle.getString(R.string.bu_listViewCurrentNumberRoad.toString()))

    view.findNavController().navigate(R.id.action_roadCardFragment_to_listFragment)


        }
        return view
    }


}