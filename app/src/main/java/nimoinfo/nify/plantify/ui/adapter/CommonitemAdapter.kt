package nimoinfo.nify.plantify.ui.adapter

import nimoinfo.nify.plantify.R
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import nimoinfo.nify.plantify.databinding.ItemCommonBinding
import nimoinfo.nify.plantify.ui.data.CommonDataClass


class CommonItemAdapter(
    val context: Context,
    private var itemList: ArrayList<CommonDataClass>,
    private val onClickListener: OnClickListener
) : RecyclerView.Adapter<CommonItemAdapter.ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemCommonBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(itemList[position], onClickListener)
    }

    override fun getItemCount(): Int = itemList.size

    class OnClickListener(val clickListener: (itemData: CommonDataClass, clickType: Int) -> Unit) {
        fun onClick(itemData: CommonDataClass, clickType: Int) = clickListener(itemData, clickType)
    }

    inner class ItemViewHolder(private val binding: ItemCommonBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(dataModal: CommonDataClass, onClickListener: OnClickListener) {
            Glide.with(context)
                .load(dataModal.image)
                .centerCrop()
                .placeholder(R.drawable.warning)
                .into(binding.imageviewitem)
            binding.textviewItemName.text = dataModal.itemName
            binding.textviewitemDescription.text = dataModal.itemDescription
            binding.textviewItemPrice.text = dataModal.itemPrice


             }
        }
}
