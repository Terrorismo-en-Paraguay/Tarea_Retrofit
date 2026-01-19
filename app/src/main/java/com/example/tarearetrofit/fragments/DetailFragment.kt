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
import com.example.tarearetrofit.R
import com.example.tarearetrofit.databinding.FragmentDetailBinding
import com.example.tarearetrofit.databinding.FragmentListBinding
import com.example.tarearetrofit.recyclerview.CharacterAdapter
import com.example.tarearetrofit.repository.CharacterProvider
import com.example.tarearetrofit.repository.FilmProvider
import com.example.tarearetrofit.retrofit.RetrofitInstance
import com.example.tarearetrofit.ui.CharacterUiState
import com.example.tarearetrofit.ui.CharacterViewModel
import com.example.tarearetrofit.ui.CharacterViewModelFactory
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

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { state ->
                    when (state) {

                        FilmUiState.Idle -> Unit

                        FilmUiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.rv.visibility = View.GONE

                            binding.rv.layoutManager = LinearLayoutManager(requireContext())
                        }

                        is FilmUiState.Success -> {

                            val films = listOf(state.film)
                            binding


                        }

                        is FilmUiState.SuccesList -> {
                            val characters = state.list
                            binding.rv.adapter = CharacterAdapter(requireContext(), characters)
                            binding.progressBar.visibility = View.GONE
                            binding.rv.visibility = View.VISIBLE
                        }

                        is FilmUiState.Error -> {

                            binding.progressBar.visibility = View.GONE
                            binding.rv.visibility = View.VISIBLE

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
        adapter.setOnItemClickListener(object: CharacterAdapter.OnItemClickListener{
            override fun onItemClick(position: Int) {


                Snackbar.make(binding.root,"Has pulsado el item $position",
                    Snackbar.LENGTH_LONG).show()
            })
        }

    }
}