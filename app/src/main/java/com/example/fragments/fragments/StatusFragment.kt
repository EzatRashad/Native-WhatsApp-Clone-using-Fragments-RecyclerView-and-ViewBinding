package com.example.fragments.fragments
import StatusAdapter
import StatusModel
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fragments.R

import android.os.Bundle
import android.view.LayoutInflater
import androidx.fragment.app.Fragment
import android.view.View
import android.view.ViewGroup
import com.example.fragments.databinding.FragmentStatusBinding

class StatusFragment : Fragment() {

    lateinit var binding: FragmentStatusBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentStatusBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val statusList = listOf(
            StatusModel("Ahmed", "Today 2:00 PM", R.drawable.ic_launcher_foreground),
            StatusModel("Ali", "Today 1:30 PM", R.drawable.circle_image),
            StatusModel("Mohamed", "Yesterday 9:00 PM", R.drawable.ic_launcher_background),
            StatusModel("Omar", "Yesterday 6:00 PM", R.drawable.ic_launcher_background)
        )

        val adapter = StatusAdapter(statusList)

        binding.statusRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.statusRecycler.adapter = adapter
    }
}
