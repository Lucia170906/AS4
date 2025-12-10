package com.example.as4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.as4.databinding.FragmentSummaryBinding
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
class summaryFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding : FragmentSummaryBinding
    private lateinit var usuario :String
    private lateinit var fecha : String
    private lateinit var deportes :String
    private  var cuota =0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments.let{
            param1 = it?.getString(ARG_PARAM1)
            param2 = it?.getString(ARG_PARAM2)
            usuario = it?.getString("usuario")?:"No especificado"
            fecha = it?.getString("fecha")?:"No especificado"
            deportes= it?.getString("deportes")?:"No especificado"
            cuota=it?.getInt("cuota")?:0
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSummaryBinding.inflate(inflater,container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var cuotaString = cuota.toString()
        binding.textViewUsuario.setText(usuario)
        binding.textViewCuota.setText(cuotaString+"€")
        binding.textViewDeportes.setText(deportes)
        binding.textViewFechaNacimiento.setText(fecha)

        binding.btnLogin.setOnClickListener {
            val navController = findNavController()
            navController.navigate(R.id.personalDataFragment)
        }
    }
}