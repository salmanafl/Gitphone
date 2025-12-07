package com.example.submissiondicodinggithub.ui.detail

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.example.submissiondicodinggithub.R
import com.example.submissiondicodinggithub.data.entity.FavoriteUser
import com.example.submissiondicodinggithub.data.respons.DetailUserResponse
import com.example.submissiondicodinggithub.data.retrofit.ApiConfig
import com.example.submissiondicodinggithub.databinding.ActivityUserdetailBinding
import com.example.submissiondicodinggithub.ui.MainViewModel
import com.example.submissiondicodinggithub.ui.SettingPreference
import com.example.submissiondicodinggithub.ui.darkmode.DarkModelFactory
import com.example.submissiondicodinggithub.ui.darkmode.darkModeViewModel
import com.example.submissiondicodinggithub.ui.datastore
import com.example.submissiondicodinggithub.ui.detail.UserDetailViewModel
import com.example.submissiondicodinggithub.ui.followstuff.SectionsPagerAdapter
import com.example.submissiondicodinggithub.ui.userfav.UserUpdateViewModel
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.submissiondicodinggithub.ui.detail.UserDetailViewModel as UserDetailViewModel1


class UserDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserdetailBinding
    private val userDetailViewModel by viewModels<UserDetailViewModel>()
    private lateinit var userModel: UserUpdateViewModel
    private var isFavorite: Boolean = false
    private var avatarUrl: String? = null
    private var id: Int? = null
    private var username: String = "username"

    companion object{
        const val EXTRA_TAG = "UserDetailActivity"
        private val TAB_TITLE = intArrayOf(
            R.string.tab_text_1,
            R.string.tab_text_2
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserdetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.elevation = 0f

        val username = intent.getStringExtra(EXTRA_TAG)
        if (username != null){
            userDetailViewModel.finduserDetail(username)
        }
        userDetailViewModel.userdetail.observe(this) {
            setUser(it)
        }

        userDetailViewModel.isLoading.observe(this){
            showLoading(it)
        }

//      Fragment
        val sectionsPagerAdapter = SectionsPagerAdapter(this)
        sectionsPagerAdapter.username = username.toString()
        val viewPager: ViewPager2 = binding.viewPager
        viewPager.adapter = sectionsPagerAdapter
        val tabs: TabLayout = binding.tabLayout
        TabLayoutMediator(tabs, viewPager) {tabb, position ->
            tabb.text = resources.getString(TAB_TITLE[position])
        }.attach()

        binding.btnFavorite.setOnClickListener {
            if (username != null) {
                toggleFavorite(username, avatarUrl, id)
            } else {
                Snackbar.make(binding.root, "Username is null", Snackbar.LENGTH_SHORT).show()
            }
        }
//      inisialisasi user model
        userModel = ViewModelProvider(this)[UserUpdateViewModel::class.java]
        checkIsFavorite()
        userModel.getFavoriteUser(username.toString()).observe(this) { favoriteuser ->
            isFavorite = favoriteuser != null
            updateFavoriteIcon()
        }
    }

    private fun setUser(akun: DetailUserResponse){
        binding.tvUsername.text = akun.name
        binding.tvName.text = akun.login
        binding.tvJumFollowers.text = akun.followers.toString()
        binding.tvJumFollowing.text = akun.following.toString()
        binding.apply {
            Glide.with(this@UserDetailActivity)
                .load(akun.avatarUrl)
                .into(ImgDetailUser)
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun addToFav(username: String, avatarUrl: String?, id: Int?) {
        val favoriteUser = FavoriteUser(username, avatarUrl, id)
        userModel.insert(favoriteUser)
        Snackbar.make(binding.root, "User added to favorites", Snackbar.LENGTH_SHORT).show()
        isFavorite = true
        updateFavoriteIcon()
    }

    private fun removeFromFav(username: String, avatarUrl: String?, id: Int?) {
        val favoriteUser = FavoriteUser(username, avatarUrl, id)
        userModel.delete(favoriteUser)
        Snackbar.make(binding.root, "User removed from favorites", Snackbar.LENGTH_SHORT).show()
        isFavorite = false
        updateFavoriteIcon()
    }

    private fun toggleFavorite(username: String, avatarUrl: String?, id: Int?) {
        lifecycleScope.launch {
            if (isFavorite) {
                removeFromFav(username, avatarUrl, id)
            } else {
                addToFav(username, avatarUrl, id)
            }
        }
    }

    private fun checkIsFavorite() {
        userModel.getFavoriteUser(username).observe(this) { favoriteUser ->
            isFavorite = favoriteUser != null
            updateFavoriteIcon()
        }
    }

    private fun updateFavoriteIcon() {
        if (isFavorite) {
            binding.btnFavorite.setImageResource(R.drawable.baseline_favorite_24)
        } else {
            binding.btnFavorite.setImageResource(R.drawable.baseline_favorite_border_24)
        }
    }


}