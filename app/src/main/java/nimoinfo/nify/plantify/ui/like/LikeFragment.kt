package nimoinfo.nify.plantify.ui.like

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import nimoinfo.nify.plantify.R
import nimoinfo.nify.plantify.databinding.FragmentFirstBinding
import nimoinfo.nify.plantify.databinding.FragmentLikeBinding

class LikeFragment : Fragment() {
    private var _binding: FragmentLikeBinding? = null
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLikeBinding.inflate(inflater, container, false)
        return binding.root

    }

}