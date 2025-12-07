package com.example.submissiondicodinggithub.ui.userfav

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import com.example.submissiondicodinggithub.databinding.ActivityUserFavBinding
import com.example.submissiondicodinggithub.ui.AkunAdapter
import com.example.submissiondicodinggithub.ui.MainViewModel

class UserFavActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUserFavBinding
    private lateinit var adapter: AkunAdapter
    private lateinit var progressBar2: ProgressBar
    private lateinit var userFavViewModel: UserFavViewModel
    private lateinit var mainViewModel: MainViewModel

    private fun loadData(){
        progressBar2.visibility = View.VISIBLE
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserFavBinding.inflate(layoutInflater)
        setContentView(binding.root)

        progressBar2 = binding.progressBar2
        loadData()

        adapter = AkunAdapter()
        binding.rvUserFav.layoutManager = LinearLayoutManager(this)
        binding.rvUserFav.addItemDecoration(DividerItemDecoration(this, LinearLayoutManager.VERTICAL))
        binding.rvUserFav.adapter = adapter

        val Factory = UserFavViewModelFactory(application)
        userFavViewModel = ViewModelProvider(this, Factory)[UserFavViewModel::class.java]

        userFavViewModel.isLoading.observe(this) {isLoading ->
            progressBar2.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        userFavViewModel._user.observe(this) {user ->
            val item = arrayListOf<ItemsItem>()
            user.map {
                val items = ItemsItem(login = it.username, avatarUrl = it.avatarUrl, id = it.id)
                item.add(items)
            }
            adapter.submitList(item)
        }
        userFavViewModel.getAllFav()



    }
}