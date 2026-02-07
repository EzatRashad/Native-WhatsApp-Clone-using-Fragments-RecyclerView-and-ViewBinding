package com.example.fragments.fragments

import CallModel
import CallsAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fragments.R
import com.example.fragments.databinding.FragmentCallsBinding

class CallsFragment : Fragment(R.layout.fragment_calls) {

    private var _binding: FragmentCallsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentCallsBinding.bind(view)

        val calls = listOf(
            CallModel(
                "Ahmed Ali",
                "Today, 10:30 AM",
                R.drawable.ic_launcher_background,
                R.drawable.circle_image
            ),
            CallModel(
                "Mohamed",
                "Yesterday, 9:00 PM",
                R.drawable.ic_launcher_foreground,
                R.drawable.circle_image
            ),
            CallModel(
                "Sara",
                "Missed call",
                R.drawable.ic_launcher_background,
                R.drawable.ic_launcher_foreground
            )
        )

        binding.callsRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = CallsAdapter(calls)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
