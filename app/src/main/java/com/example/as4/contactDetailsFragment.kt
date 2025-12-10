package com.example.as4

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.compose.ui.test.isFocusable
import androidx.navigation.Navigation
import androidx.navigation.fragment.FragmentNavigatorExtras
import androidx.navigation.fragment.findNavController
import com.example.as4.databinding.FragmentContactDetailsBinding
import com.example.as4.databinding.FragmentPersonalDataBinding
import java.util.Calendar
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
class contactDetailsFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding : FragmentContactDetailsBinding
    private lateinit var usuario :String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments.let{
            param1 = it?.getString(ARG_PARAM1)
            param2 = it?.getString(ARG_PARAM2)
            usuario = it?.getString("usuario")?:"No especificado"
        }


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentContactDetailsBinding.inflate(layoutInflater)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var fechaCumple = binding.editTextDate

        fechaCumple.inputType = InputType.TYPE_NULL
        fechaCumple.isFocusable = false

        //debemos coger la fecha actual para que no nos permita coger fechas futuras
        val calendarioActual= Calendar.getInstance()
        val anioActual = calendarioActual.get(Calendar.YEAR)
        val mesActual = calendarioActual.get(Calendar.MONTH)
        val diaActual = calendarioActual.get(Calendar.DAY_OF_MONTH)

        //Creamos un listener para cuando el cliente seleccione la fecha
        val dateSetListener = DatePickerDialog.OnDateSetListener{_, anio, mes, dia->
            fechaCumple.setText("$dia/${mes+1}/$anio")}



        fechaCumple.setOnClickListener {
            val fechaCumple = DatePickerDialog(
                requireContext()
                ,
                dateSetListener,
                anioActual,
                mesActual,
                diaActual
            )
            fechaCumple.datePicker.maxDate = System.currentTimeMillis()
            fechaCumple.show()

        }

        binding.btnSaltar.setOnClickListener{
            val bundle = Bundle().apply{
                putString("usuario", usuario)
            }


            val navController = Navigation.findNavController(view)
            navController.navigate(R.id.sportsSelectionFragment,bundle)
        }
        binding.btnLogin.setOnClickListener {

          //  fechaCumple= binding.editTextDate.text.toString()
            //hacemos otra varible para poder pasar el date  a texto y mandarlo al intent de summary
            val fecha = fechaCumple.text.toString()
            val bundle = Bundle().apply {
                putString("usuario",usuario)
                putString("fecha", fecha)
            }


            //pasamos al siguiente fragment
            val navController = findNavController()
            navController.navigate(R.id.sportsSelectionFragment, bundle)
        }

    }


}