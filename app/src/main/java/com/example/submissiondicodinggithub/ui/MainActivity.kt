package com.example.submissiondicodinggithub.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.submissiondicodinggithub.R
import com.example.submissiondicodinggithub.data.respons.GithubResponse
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import com.example.submissiondicodinggithub.data.retrofit.ApiConfig
import com.example.submissiondicodinggithub.databinding.ActivityMainBinding
import com.example.submissiondicodinggithub.ui.darkmode.DarkModeActivity
import com.example.submissiondicodinggithub.ui.darkmode.DarkModelFactory
import com.example.submissiondicodinggithub.ui.darkmode.darkModeViewModel
import com.example.submissiondicodinggithub.ui.userfav.UserFavActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var darkmodeViewModel: darkModeViewModel

//    private lateinit var akunAdapter: AkunAdapter

    companion object{
        private const val TAG = "MainActivity"
        private const val Username = "salman"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()


        val mainViewModel = ViewModelProvider(this, ViewModelProvider.NewInstanceFactory()).get(
            MainViewModel::class.java)

        mainViewModel.AKUN.observe(this) { akun ->
            setAkunData(akun)
        }

        val layoutManager = LinearLayoutManager(this)
        binding.rvReview.layoutManager = layoutManager
        val itemDecoration = DividerItemDecoration(this, layoutManager.orientation)
        binding.rvReview.addItemDecoration(itemDecoration)

        findAkun()

       mainViewModel.isLoading.observe(this){
           showLoading(it)
       }
//      search
       with(binding){
           searchView.setupWithSearchBar(searchBar)
           searchView
               .editText
               .setOnEditorActionListener { textView, actionId, event ->
                   searchView.hide()
                   mainViewModel.setAkun(searchView.text.toString())
                   false
               }
       }
//       dark mode
        binding.topAppbar.setOnMenuItemClickListener() { menuItem ->
            when(menuItem.itemId){
                R.id.item_1 -> {
                    val intent = Intent(this, UserFavActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.item_2 -> {
                    val intent = Intent(this, DarkModeActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }

        }


    }

    private fun findAkun() {
        showLoading(true)
        val client = ApiConfig.getApiService().getAkun(Username)
        client.enqueue(object : Callback<GithubResponse>{
            override fun onResponse(
                call: Call<GithubResponse>,
                response: Response<GithubResponse>
            ) {
                showLoading(false)
                if(response.isSuccessful){
                    val responseBody = response.body()
                    if (responseBody != null) {
                        setAkunData(responseBody.items)
                    } else {
                        Log.e(TAG, "onFailure: ${response.message()}")
                    }
                }
            }

            override fun onFailure(call: Call<GithubResponse>, t: Throwable) {
                showLoading(false)
                Log.e(TAG, "omFailure: ${t.message}")
            }
        })
    }

    private fun setAkunData(item: List<ItemsItem?>?){
        val adapter = AkunAdapter()
        adapter.submitList(item)
        binding.rvReview.adapter = adapter
    }

    private fun showLoading(isLoading: Boolean){
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE

    }




}