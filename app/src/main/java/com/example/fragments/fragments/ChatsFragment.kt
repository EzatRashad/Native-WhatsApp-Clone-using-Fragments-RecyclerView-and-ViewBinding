package com.example.fragments.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fragments.R
import com.example.fragments.adapters.ChatsAdapter
import com.example.fragments.databinding.FragmentChatsBinding
import com.example.fragments.models.ChatModel

class ChatsFragment : Fragment(R.layout.fragment_chats) {

    private var _binding: FragmentChatsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentChatsBinding.bind(view)

        val chats = listOf(
            ChatModel(
                "Ahmed Ali",
                "Hello, how are you?",
                "10:30",
                R.drawable.ic_launcher_foreground
            ),
            ChatModel("Mohamed", "See you soon", "09:15", R.drawable.circle_image),
            ChatModel("Sara", "Thanks ❤️", "Yesterday", R.drawable.ic_launcher_background),
            ChatModel("Khaled", "Call me please", "Yesterday", R.drawable.circle_image)
        )

        binding.chatsRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = ChatsAdapter(chats)
            setHasFixedSize(true)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
