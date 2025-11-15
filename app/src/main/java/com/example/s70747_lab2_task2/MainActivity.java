package com.example.s70747_lab2_task2; // Project name is updated for Task 2

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable; // For TextWatcher
import android.text.TextWatcher; // For TextWatcher
import android.view.View;
import android.widget.AdapterView; // For Spinner Listener
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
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

        // --- TASK 2 MODIFICATIONS START HERE ---

        // 1. Disable the submit button until name has >= 3 chars [cite: 143]
        btnSubmit.setEnabled(false);

        // 2. Preset male [cite: 144]
        rbMale.setChecked(true);
        // Assuming ic_male is set here or in XML to show the initial state
        // imgLogo.setImageResource(R.drawable.ic_male);

        // 3. Hide Spinner initially [cite: 145]
        spnCountry.setVisibility(View.GONE);

        // --- LISTENERS ---

        // TextWatcher: Required input validation (TextWatcher) [cite: 143]
        edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Enable button if text length is 3 or more
                btnSubmit.setEnabled(s.toString().trim().length() >= 3);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // CheckBox Listener: Hide/Show Spinner [cite: 145]
        cbNewsletter.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                spnCountry.setVisibility(View.VISIBLE);
            } else {
                spnCountry.setVisibility(View.GONE);
            }
        });

        // RadioGroup Listener: Show image change on selection [cite: 144]
        rgGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                // Change image for fun (requires drawable resources: ic_male, ic_female)
                if (checkedId == R.id.rbMale) {
                    // imgLogo.setImageResource(R.drawable.ic_male); // Uncomment if drawables exist
                } else if (checkedId == R.id.rbFemale) {
                    // imgLogo.setImageResource(R.drawable.ic_female); // Uncomment if drawables exist
                }
                // Optional: Trigger country change listener to reset image if needed
                spnCountry.getOnItemSelectedListener().onItemSelected(spnCountry, null, spnCountry.getSelectedItemPosition(), spnCountry.getSelectedItemId());
            }
        });

        // 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this, R.array.countries,
                        android.R.layout.simple_spinner_item
                );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // Spinner Listener: Change imgLogo based on selected value [cite: 147]
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCountry = parent.getItemAtPosition(position).toString();
                // Change image based on spinner selection (requires ic_malaysia, ic_indonesia, etc.)

                if (selectedCountry.equals("Malaysia")) {
                    // imgLogo.setImageResource(R.drawable.ic_malaysia); // Uncomment if drawable exists
                } else if (selectedCountry.equals("Indonesia")) {
                    // imgLogo.setImageResource(R.drawable.ic_indonesia); // Uncomment if drawable exists
                } else if (selectedCountry.equals("Singapore")) {
                    // imgLogo.setImageResource(R.drawable.ic_singapore); // Uncomment if drawable exists
                } else {
                    imgLogo.setImageResource(R.drawable.ic_logo); // Fallback to generic logo
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });


        // 4) Button click listener (old style)
        btnSubmit.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                handleSubmit();
            }
        });
    }

    private void handleSubmit() {
        // Read EditText
        String name = edtName.getText().toString().trim();

        // Validate Name (This validation is technically covered by TextWatcher, but kept for clarity)
        if (name.isEmpty() || name.length() < 3){
            edtName.setError("Name required (min 3 chars)");
            edtName.requestFocus();
            return;
        }

        // Read RadioGroup
        String gender = "";
        int selectedId = rgGender.getCheckedRadioButtonId();

        // Validate Gender: If no gender selected, show a Toast [cite: 146]
        if (selectedId == -1) {
            Toast.makeText(this, "Please select a gender.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedId == R.id.rbMale) gender = "Male";
        else if (selectedId == R.id.rbFemale) gender = "Female";

        // Read CheckBox / Switch / Spinner
        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();

        // Only read country if the spinner is visible (i.e., checkbox is checked)
        String country = spnCountry.getVisibility() == View.VISIBLE ?
                spnCountry.getSelectedItem().toString() : "Not Subscribed";

        // Compose summary
        String summary = "Name: " + name +
                "\nGender: " + gender +
                "\nCountry: " + country +
                "\nNewsletter: " + (wantsNewsletter ? "Yes": "No") +
                "\nNotifications: " + (notifyEnabled ? "On" : "Off");

        // Update UI & show toast
        txtResult.setText(summary);
        Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
    }
}