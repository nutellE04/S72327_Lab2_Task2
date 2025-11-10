package com.example.s72327_lab2_task2;

import androidx.appcompat.app.AppCompatActivity;

// Import new classes
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    // 1) Declare view references
    private ImageView imgLogo;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // IMPORTANT

        // 2) Initialize references using findViewById
        imgLogo = findViewById(R.id.imgLogo);
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // --- TASK 2 Modifications Start Here ---

        // TASK 2 [Req 2]: Disable submit button initially
        btnSubmit.setEnabled(false);

        // TASK 2 [Req 3]: Preset male radio button [cite: 144]
        rbMale.setChecked(true);

        // TASK 2 [Req 5]: Hide Spinner initially
        spnCountry.setVisibility(View.GONE);

        // 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this, R.array.countries,
                        android.R.layout.simple_spinner_item
                );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // 4) Button click listener (old style)
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSubmit();
            }
        });

        // 5) Optional: react to gender change (RadioGroup)
        // TASK 2 [Req 4]: Uncommented and added image resources [cite: 144]
        rgGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbMale) {
                    imgLogo.setImageResource(R.drawable.ic_male);
                } else if (checkedId == R.id.rbFemale) {
                    imgLogo.setImageResource(R.drawable.ic_female);
                }
            }
        });

        // TASK 2 [Req 2]: Add TextWatcher to edtName
        edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Check if length is at least 3
                if (s.toString().trim().length() >= 3) {
                    btnSubmit.setEnabled(true);
                } else {
                    btnSubmit.setEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Not needed
            }
        });

        // TASK 2 [Req 5]: Add listener to checkbox to show/hide spinner
        cbNewsletter.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    spnCountry.setVisibility(View.VISIBLE);
                } else {
                    spnCountry.setVisibility(View.GONE);
                }
            }
        });

        // TASK 2 [Req 7]: Add listener to spinner to change image
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCountry = parent.getItemAtPosition(position).toString();

                // Use if/else if (a switch on Strings is also possible)
                if (selectedCountry.equals("Malaysia")) {
                    imgLogo.setImageResource(R.drawable.ic_malaysia);
                } else if (selectedCountry.equals("Indonesia")) {
                    imgLogo.setImageResource(R.drawable.ic_indonesia);
                } else if (selectedCountry.equals("Singapore")) {
                    imgLogo.setImageResource(R.drawable.ic_singapore);
                } else if (selectedCountry.equals("Thailand")) {
                    imgLogo.setImageResource(R.drawable.ic_thailand);
                } else if (selectedCountry.equals("Brunei")) {
                    imgLogo.setImageResource(R.drawable.ic_brunei);
                } else {
                    // Default image if needed
                    imgLogo.setImageResource(R.drawable.ic_logo);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Not needed
            }
        });

        // --- TASK 2 Modifications End ---
    }

    private void handleSubmit() {
        // Read EditText
        String name = edtName.getText().toString().trim();

        // Validate
        if (name.isEmpty()) {
            edtName.setError("Name required");
            edtName.requestFocus();
            return;
        }

        // Read RadioGroup
        int selectedId = rgGender.getCheckedRadioButtonId();

        // TASK 2 [Req 6]: Validate gender selection
        if (selectedId == -1) { // -1 means no button is selected
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
            return; // Stop the submission
        }

        String gender = "";
        if (selectedId == R.id.rbMale) gender = "Male";
        else if (selectedId == R.id.rbFemale) gender = "Female";
        // We don't need the 'else "Unspecified"' anymore because of the check above

        // Read CheckBox / Switch / Spinner
        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();

        // TASK 2: Check if spinner is visible before reading value
        String country = "N/A";
        if (spnCountry.getVisibility() == View.VISIBLE) {
            country = spnCountry.getSelectedItem().toString();
        }

        // Compose summary
        String summary = "Name: " + name +
                "\nGender: " + gender +
                "\nCountry: " + country + // Country will be N/A if spinner is hidden
                "\nNewsletter: " + (wantsNewsletter ? "Yes" : "No") +
                "\nNotifications: " + (notifyEnabled ? "On" : "Off");

        // Update UI & show toast
        txtResult.setText(summary);
        Toast.makeText(this, "Submitted!",
                Toast.LENGTH_SHORT).show();
    }
}