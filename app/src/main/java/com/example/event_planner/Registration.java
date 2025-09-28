package com.example.event_planner;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Registration extends AppCompatActivity {

    // Declare UI elements
    EditText n, cn, e;
    Button s;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);  // Set the layout for this activity

        // Initialize UI elements
        n = findViewById(R.id.editTextText5);  // Name input field
        cn = findViewById(R.id.editTextText6);  // College name input field
        e = findViewById(R.id.editTextTextEmailAddress2);  // Email input field
        s = findViewById(R.id.button10);  // Submit button

        // Set an OnClickListener on the button to add records when clicked
        s.setOnClickListener(this::addRecord);
    }

    // Method to handle adding records to the database
    public void addRecord(View view) {
        DBManager db = new DBManager(this);  // Create an instance of DBManager

        // Retrieve input values
        String name = n.getText().toString().trim();
        String collegeName = cn.getText().toString().trim();
        String email = e.getText().toString().trim();

        // Add the records to the database and get the result
        String res = db.addRecords(name, collegeName, email);

        // Show a Toast message with the result (Success or Failure)
        Toast.makeText(this, res, Toast.LENGTH_LONG).show();

        // Clear input fields after submission
        n.setText("");
        cn.setText("");
        e.setText("");
    }
}
