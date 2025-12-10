package com.example.as4

import android.os.Bundle
import android.text.InputType
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.Navigation
import com.example.as4.databinding.FragmentPersonalDataBinding
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
class personalDataFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private lateinit var binding : FragmentPersonalDataBinding
    private var param1: String? = null
    private var param2: String? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments.let{
            param1 = it?.getString(ARG_PARAM1)
            param2 = it?.getString(ARG_PARAM2)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentPersonalDataBinding.inflate(layoutInflater)
        return binding.root



    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val usuario =binding.editTextUsuario.text.toString()//el trim sirve para quitar los espacios
            val contrasena = binding.editTextContrasena.text.toString()
            Log.d("personalFragment", usuario)
            Log.d("personalFragment", contrasena)


            if(usuario.isEmpty()||contrasena.isEmpty()){
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()


            }else{
                val bundle = Bundle()
                bundle.putString("usuario",usuario)


                val navController = findNavController()
                navController.navigate(R.id.contactDetailsFragment, bundle)

            }
        }
        var isPasswordVisible = false

        binding.btnOjo.setOnClickListener {
            if(isPasswordVisible){
                binding.btnOjo.setImageResource(R.drawable.ojo_cruzado)
                binding.editTextContrasena.inputType= InputType.TYPE_CLASS_TEXT
            }else{
                binding.btnOjo.setImageResource(R.drawable.ojo)
                binding.editTextContrasena.inputType= InputType.TYPE_TEXT_VARIATION_PASSWORD or InputType.TYPE_CLASS_TEXT
            }
            isPasswordVisible = !isPasswordVisible
        }
    }



}