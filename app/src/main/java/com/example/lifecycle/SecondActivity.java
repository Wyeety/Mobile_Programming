package com.example.lifecycle;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    TextView textViewReceived;
    EditText editTextReply;
    Button buttonReply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);  // Must match the XML file name

        textViewReceived = findViewById(R.id.textViewReceived);
        editTextReply = findViewById(R.id.editTextReply);
        buttonReply = findViewById(R.id.buttonReply);

        // Receive message from MainActivity
        String messageFromMain = getIntent().getStringExtra("message_from_main");
        textViewReceived.setText("Message: " + messageFromMain);

        buttonReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String reply = editTextReply.getText().toString();
                Intent intent = new Intent();
                intent.putExtra("message_from_second", reply);
                setResult(RESULT_OK, intent);
                finish();  // Close this activity and send data back
            }
        });
    }
}
