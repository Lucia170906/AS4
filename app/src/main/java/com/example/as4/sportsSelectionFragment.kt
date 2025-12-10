package com.example.as4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.as4.databinding.FragmentSportsSelectionBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
class sportsSelectionFragment : Fragment() {
    private lateinit var binding : FragmentSportsSelectionBinding
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var usuario : String
    private lateinit var fecha :String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments.let {
            param1 = it?.getString(ARG_PARAM1)
            param2 = it?.getString(ARG_PARAM2)
            usuario = it?.getString("usuario")?:"No especificado"
            fecha = it?.getString("fecha")?:"No especificado"
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSportsSelectionBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var cuota =0
        val deportes = mutableListOf<String>()
        binding.btnLogin.setOnClickListener {
           if(binding.cbBaloncesto.isChecked){
               cuota+=40
               deportes.add("Baloncesto")
           }
            if(binding.cbPadel.isChecked){
                cuota+=70
                deportes.add("padel")
            }
            if(binding.cbTenis.isChecked){
                cuota+=60;
                deportes.add("tenis")
            }
            if(binding.cbFutbol.isChecked){
                cuota+=30
                deportes.add("futbol")
            }


            var deportesString = deportes.joinToString (", ")
            val bundle = Bundle().apply{
                putInt("cuota", cuota)
                putString("deportes", deportesString)
                putString("fecha", fecha)
                putString("usuario", usuario)

            }

            val navController = findNavController()
            navController.navigate(R.id.summaryFragment,bundle)
        }
        binding.btnSaltar.setOnClickListener {
            Toast.makeText(requireContext(),"no se tendrán en cuenta las selecciones", Toast.LENGTH_SHORT).show()
            val bundle = Bundle().apply{
                putString("fecha", fecha)
                putString("usuario", usuario)

            }
            val navController = findNavController()
            navController.navigate(R.id.summaryFragment, bundle)
        }
    }


}