package com.gandaki.piratearhunt;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gandaki.piratearhunt.adapters.ChatAdapter;
import com.gandaki.piratearhunt.managers.MultiplayerManager;
import com.gandaki.piratearhunt.models.ChatMessage;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {
    private ListView chatListView;
    private EditText messageEdit;
    private Button sendBtn;
    
    private String sessionId, playerName;
    private MultiplayerManager multiplayerManager;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> messages;
    
    private DatabaseReference chatRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        
        getIntentData();
        initViews();
        setupChat();
    }

    private void getIntentData() {
        sessionId = getIntent().getStringExtra("sessionId");
        playerName = getIntent().getStringExtra("playerName");
    }

    private void initViews() {
        chatListView = findViewById(R.id.chatListView);
        messageEdit = findViewById(R.id.messageEdit);
        sendBtn = findViewById(R.id.sendBtn);
        
        messages = new ArrayList<>();
        chatAdapter = new ChatAdapter(this, messages);
        chatListView.setAdapter(chatAdapter);
        
        sendBtn.setOnClickListener(v -> sendMessage());
    }

    private void setupChat() {
        multiplayerManager = new MultiplayerManager();
        
        // Listen for new messages
        chatRef = FirebaseDatabase.getInstance().getReference()
            .child("sessions").child(sessionId).child("chat");
        
        chatRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                messages.clear();
                
                for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                    String sender = messageSnapshot.child("sender").getValue(String.class);
                    String message = messageSnapshot.child("message").getValue(String.class);
                    Long timestamp = messageSnapshot.child("timestamp").getValue(Long.class);
                    
                    if (sender != null && message != null && timestamp != null) {
                        messages.add(new ChatMessage(sender, message, timestamp));
                    }
                }
                
                chatAdapter.notifyDataSetChanged();
                if (!messages.isEmpty()) {
                    chatListView.smoothScrollToPosition(messages.size() - 1);
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Toast.makeText(ChatActivity.this, "Failed to load messages", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendMessage() {
        String message = messageEdit.getText().toString().trim();
        if (message.isEmpty()) return;
        
        multiplayerManager.sendChatMessage(sessionId, playerName, message);
        messageEdit.setText("");
    }
}