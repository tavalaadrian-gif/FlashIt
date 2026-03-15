package com.flashit.app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.flashit.app.data.Message
import com.flashit.app.databinding.ItemMessageBinding

class MessageAdapter(
    private val onItemClick: (Message) -> Unit,
    private val onToggleActive: (Message) -> Unit,
    private val onDeleteClick: (Message) -> Unit
) : ListAdapter<Message, MessageAdapter.MessageViewHolder>(MessageDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MessageViewHolder(
        private val binding: ItemMessageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message) {
            binding.apply {
                textMessage.text = message.text
                textDisplayCount.text = "Displayed: ${message.displayCount} times"
                switchActive.isChecked = message.isActive

                root.alpha = if (message.isActive) 1.0f else 0.5f

                root.setOnClickListener { onItemClick(message) }
                switchActive.setOnCheckedChangeListener { _, _ ->
                    onToggleActive(message)
                }
                btnDelete.setOnClickListener { onDeleteClick(message) }
            }
        }
    }

    class MessageDiffCallback : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem == newItem
        }
    }
}
