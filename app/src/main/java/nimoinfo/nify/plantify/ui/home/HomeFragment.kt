package nimoinfo.nify.plantify.ui.home

import android.os.Bundle
import android.os.Looper
import android.os.Handler
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import nimoinfo.nify.plantify.databinding.FragmentFirstBinding
import nimoinfo.nify.plantify.ui.adapter.CommonItemAdapter
import nimoinfo.nify.plantify.ui.adapter.ImageSliderAdapter
import nimoinfo.nify.plantify.ui.utils.MasterDataUtils
import nimoinfo.nify.plantify.ui.utils.MasterDataUtils.viewPagerImage


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentFirstBinding
    private lateinit var itemAdapter: CommonItemAdapter
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.viewPager.adapter =
            ImageSliderAdapter(requireContext(), viewPagerImage(),
        startAutoScroll())

        binding.recyclerViewExclusiveoffer.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        itemAdapter = CommonItemAdapter(
            requireContext(),
            MasterDataUtils.Contextlist(requireContext()),
            CommonItemAdapter.OnClickListener { itemAdapter, clickType ->

            })
        binding.recyclerViewExclusiveoffer.adapter = itemAdapter

        binding.recyclerViewBestSelling.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        itemAdapter = CommonItemAdapter(
            requireContext(),
            MasterDataUtils.Contextlist(requireContext()),
            CommonItemAdapter.OnClickListener { itemAdapter, clickType ->

            })
        binding.recyclerViewBestSelling.adapter = itemAdapter

    }

    private fun startAutoScroll() {
        var currentPage = 0
        var runnable: Runnable? = null
        runnable = object : Runnable {
            override fun run() {
                if (viewPagerImage().isNotEmpty()) {
                    currentPage =
                        (currentPage + 1) % MasterDataUtils.viewPagerImage().size
                    binding.viewPager.setCurrentItem(currentPage, true)
                    handler.postDelayed(this, 4000)
                }
            }
        }
        handler.postDelayed(runnable, 4000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}