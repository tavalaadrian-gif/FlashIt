package com.flashit.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.flashit.app.data.Message
import com.flashit.app.databinding.ActivityAddEditMessageBinding

class AddEditMessageActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddEditMessageBinding
    private val viewModel: MessageViewModel by viewModels()
    private var messageId: Long = 0
    private var isEditMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditMessageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        messageId = intent.getLongExtra("message_id", 0)
        isEditMode = messageId != 0L

        if (isEditMode) {
            supportActionBar?.title = "Edit Message"
            binding.editTextMessage.setText(intent.getStringExtra("message_text"))
        } else {
            supportActionBar?.title = "Add Message"
        }

        binding.btnSave.setOnClickListener {
            saveMessage()
        }
    }

    private fun saveMessage() {
        val text = binding.editTextMessage.text.toString().trim()
        if (text.isEmpty()) {
            Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show()
            return
        }

        if (isEditMode) {
            viewModel.update(Message(id = messageId, text = text))
            Toast.makeText(this, "Message updated", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.insert(Message(text = text))
            Toast.makeText(this, "Message added", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
