package com.gandaki.piratearhunt.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.gandaki.piratearhunt.R;
import com.gandaki.piratearhunt.models.ChatMessage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatAdapter extends BaseAdapter {
    private Context context;
    private List<ChatMessage> messages;
    private LayoutInflater inflater;
    private SimpleDateFormat timeFormat;

    public ChatAdapter(Context context, List<ChatMessage> messages) {
        this.context = context;
        this.messages = messages;
        this.inflater = LayoutInflater.from(context);
        this.timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
    }

    @Override
    public int getCount() {
        return messages.size();
    }

    @Override
    public Object getItem(int position) {
        return messages.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.chat_message_item, parent, false);
        }

        ChatMessage message = messages.get(position);

        TextView senderText = convertView.findViewById(R.id.senderText);
        TextView messageText = convertView.findViewById(R.id.messageText);
        TextView timeText = convertView.findViewById(R.id.timeText);

        senderText.setText(message.getSender() + ":");
        messageText.setText(message.getMessage());
        timeText.setText(timeFormat.format(new Date(message.getTimestamp())));

        return convertView;
    }
}