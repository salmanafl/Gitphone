package com.example.submissiondicodinggithub.ui.followstuff

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.submissiondicodinggithub.R
import com.example.submissiondicodinggithub.databinding.ActivityUserdetailBinding
import com.example.submissiondicodinggithub.databinding.FragmentFollowBinding
import com.example.submissiondicodinggithub.ui.AkunAdapter
import com.example.submissiondicodinggithub.ui.detail.UserDetailViewModel

class FollowFragment : Fragment() {
    private var _binding: FragmentFollowBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: UserDetailViewModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentFollowBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = binding.Follow
        val adapter = AkunAdapter()
        val position = arguments?.getInt(ARG_SECTION_NUMBER, 0) ?: 0
        val username = arguments?.getString(ARG_SECTION_NAME) ?: ""

        recyclerView.layoutManager =LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
        viewModel = ViewModelProvider(this)[UserDetailViewModel::class.java]
//      follower
        viewModel.findFollower(username)
        viewModel.userFollower.observe(viewLifecycleOwner){
            adapter.submitList(it)
        }
//      following
        viewModel.findFollowing(username)
        viewModel.userFollowing.observe(viewLifecycleOwner){
            adapter.submitList(it)
        }
//      loading
        viewModel.isLoading.observe(viewLifecycleOwner){
            showLoading(it)
        }

        if (position==1){
            viewModel.findFollower(username)
            viewModel.userFollower.observe(viewLifecycleOwner){ listFollower ->
                adapter.submitList(listFollower)
            }
        } else {
            viewModel.findFollowing(username)
            viewModel.userFollowing.observe(viewLifecycleOwner){ listFollowing ->
                adapter.submitList(listFollowing)
            }
        }

    }

    private fun showLoading(isLoading: Boolean){
        if (isLoading){
            binding.progressBar.visibility = View.VISIBLE
        } else {
            binding.progressBar.visibility = View.GONE
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    companion object{
        const val ARG_SECTION_NUMBER = "position"
        const val ARG_SECTION_NAME = "username"
    }


}