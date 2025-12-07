package com.example.submissiondicodinggithub.ui.followstuff

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.submissiondicodinggithub.ui.detail.UserDetailActivity

class SectionsPagerAdapter (activity: AppCompatActivity) : FragmentStateAdapter(activity){
    var username: String = ""
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        val fragment = FollowFragment()
        fragment.arguments = Bundle().apply {
            putInt(FollowFragment.ARG_SECTION_NUMBER, position + 1)
            putString(FollowFragment.ARG_SECTION_NAME, username)
        }
        return fragment
    }
}