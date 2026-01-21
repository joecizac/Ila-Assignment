package com.ila.assignment.presentation.home

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.tabs.TabLayoutMediator
import com.ila.assignment.R
import com.ila.assignment.databinding.ActivityMainBinding
import com.ila.assignment.databinding.BottomSheetStatsBinding
import com.ila.assignment.domain.model.Statistics
import com.ila.assignment.presentation.adapter.CategoryItemListAdapter
import com.ila.assignment.presentation.adapter.CategoryPagerAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    private lateinit var categoryPagerAdapter: CategoryPagerAdapter
    private lateinit var categoryItemListAdapter: CategoryItemListAdapter

    private var bottomSheetDialog: BottomSheetDialog? = null
    private var bottomSheetBinding: BottomSheetStatsBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        setupObservers()
    }

    private fun setupViews() {
        categoryPagerAdapter = CategoryPagerAdapter()
        binding.pagerCarousel.adapter = categoryPagerAdapter

        binding.pagerCarousel.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val items = viewModel.carouselItems.value
                if (items.isNotEmpty() && position < items.size) {
                    viewModel.onCarouselItemChanged(items[position])
                }
            }
        })

        TabLayoutMediator(binding.tabPagerIndicator, binding.pagerCarousel) { _, _ -> }.attach()

        categoryItemListAdapter = CategoryItemListAdapter()
        binding.rvList.layoutManager = LinearLayoutManager(this)
        binding.rvList.adapter = categoryItemListAdapter

        binding.searchBar.setOnClickListener { binding.searchBar.isIconified = false }
        binding.searchBar.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.onSearchQueryChanged(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.onSearchQueryChanged(newText ?: "")
                return true
            }
        })

        binding.fabStats.setOnClickListener {
            showBottomSheet()
            viewModel.loadStatistics()
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.carouselItems.collect { items ->
                        categoryPagerAdapter.submitList(items)
                    }
                }

                launch {
                    viewModel.filteredList.collect { list ->
                        categoryItemListAdapter.submitList(list)
                        if (list.isEmpty()) {
                            binding.tvListStatus.visibility = View.VISIBLE
                            binding.tvListStatus.text =
                                getString(R.string.txt_placeholder_empty_list)
                        } else {
                            binding.tvListStatus.visibility = View.GONE
                        }
                    }
                }

                launch {
                    viewModel.statistics.collect { stats ->
                        if (bottomSheetDialog?.isShowing == true && stats != null) {
                            updateBottomSheet(stats)
                        }
                    }
                }
            }
        }
    }

    private fun showBottomSheet() {
        if (bottomSheetDialog == null) {
            bottomSheetDialog = BottomSheetDialog(this)
            bottomSheetBinding = BottomSheetStatsBinding.inflate(layoutInflater)
            bottomSheetDialog?.setContentView(bottomSheetBinding!!.root)
        }

        bottomSheetBinding?.tvItemCounts?.text = getText(R.string.txt_loading)
        bottomSheetBinding?.tvTopChars?.text = getText(R.string.txt_loading)
        bottomSheetDialog?.show()

        viewModel.statistics.value?.let { updateBottomSheet(it) }
    }

    private fun updateBottomSheet(stats: Statistics) {
        bottomSheetBinding?.tvItemCounts?.text = "${stats.totalItemCount}"

        val topCharsStr = stats.topCharacters.joinToString(separator = "\n") { (char, count) ->
            "'$char' = $count"
        }
        bottomSheetBinding?.tvTopChars?.text =
            if (topCharsStr.isNotEmpty()) topCharsStr else getString(R.string.txt_placeholder_no_data)
    }
}
