package com.example.tarearetrofit.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tarearetrofit.databinding.FragmentDetailBinding
import com.example.tarearetrofit.recyclerview.FilmAdapter
import com.example.tarearetrofit.repository.FilmProvider
import com.example.tarearetrofit.retrofit.RetrofitInstance
import com.example.tarearetrofit.ui.FilmUiState
import com.example.tarearetrofit.ui.FilmViewModel
import com.example.tarearetrofit.ui.FilmViewModelFactory
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class DetailFragment : Fragment() {
    private lateinit var binding : FragmentDetailBinding
    private val viewModel: FilmViewModel by lazy {
        val provider = FilmProvider(RetrofitInstance.api)
        val factory = FilmViewModelFactory(provider)
        ViewModelProvider(this, factory)[FilmViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentDetailBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val nombre = arguments?.getString("name")
        val pelis = arguments?.getStringArrayList("films")


        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { state ->
                    when (state) {

                        FilmUiState.Idle -> Unit

                        FilmUiState.Loading -> {
                            binding.pelis.visibility = View.GONE
                            binding.peliculas.visibility = View.GONE
                            binding.personaje.visibility = View.GONE

                            binding.pelis.layoutManager = LinearLayoutManager(requireContext())
                        }

                        is FilmUiState.Success -> {


                            val films = listOf(state.film)
                            binding.pelis.adapter = FilmAdapter(requireContext(), films)
                            binding.pelis.visibility = View.VISIBLE
                            binding.peliculas.visibility = View.VISIBLE
                            binding.personaje.visibility = View.VISIBLE


                        }

                        is FilmUiState.SuccesList -> {
                            val films = state.list
                            binding.pelis.adapter = FilmAdapter(requireContext(), films)

                            binding.peliculas.visibility = View.VISIBLE
                            binding.pelis.visibility = View.VISIBLE
                            binding.personaje.visibility = View.VISIBLE
                            viewModel.loadAllFilms(pelis)

                            binding.personaje.text = nombre

                        }

                        is FilmUiState.Error -> {

                            binding.peliculas.visibility = View.VISIBLE
                            binding.pelis.visibility = View.VISIBLE
                            binding.personaje.visibility = View.VISIBLE

                            Snackbar.make(
                                binding.root,
                                state.message,
                                Snackbar.LENGTH_LONG
                            ).show()

                        }
                    }
                }
            }

        }//Coroutine


    }
}