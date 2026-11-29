package com.patrik.mojitservis;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    private String deviceType = "";
    private String selectedServiceType = "";
    private String selectedContactMethod = "";

    private EditText etName, etEmail, etPhone, etDescription;
    private TextView tvSelectDate, tvSelectTime;
    private Spinner spinnerServiceType;
    private RadioGroup rgContactMethod;
    private Button btnSubmit;

    private final Calendar selectedCalendar = Calendar.getInstance();
    private boolean isDateSelected = false;
    private boolean isTimeSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rezervacija);

        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_DEVICE_TYPE)) {
            deviceType = getIntent().getStringExtra(MainActivity.EXTRA_DEVICE_TYPE);
        } else {
            deviceType = getString(R.string.device_computer);
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.title_reservation_format, deviceType));
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        setupSpinner();
        setupDateAndTimePickers();
        setupContactMethodRadioGroup();
        setupSubmitButton();
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etDescription = findViewById(R.id.etDescription);
        spinnerServiceType = findViewById(R.id.spinnerServiceType);
        tvSelectDate = findViewById(R.id.tvSelectDate);
        tvSelectTime = findViewById(R.id.tvSelectTime);
        rgContactMethod = findViewById(R.id.rgContactMethod);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.array_service_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerServiceType.setAdapter(adapter);

        spinnerServiceType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedServiceType = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedServiceType = "";
            }
        });
    }

    private void setupDateAndTimePickers() {
        tvSelectDate.setOnClickListener(v -> showDatePicker());
        tvSelectTime.setOnClickListener(v -> showTimePicker());
    }

    private void showDatePicker() {
        final Calendar now = Calendar.getInstance();
        int year = isDateSelected ? selectedCalendar.get(Calendar.YEAR) : now.get(Calendar.YEAR);
        int month = isDateSelected ? selectedCalendar.get(Calendar.MONTH) : now.get(Calendar.MONTH);
        int day = isDateSelected ? selectedCalendar.get(Calendar.DAY_OF_MONTH) : now.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    selectedCalendar.set(Calendar.YEAR, selectedYear);
                    selectedCalendar.set(Calendar.MONTH, selectedMonth);
                    selectedCalendar.set(Calendar.DAY_OF_MONTH, selectedDay);
                    isDateSelected = true;
                    updateDateDisplay();
                },
                year, month, day
        );

        // Date should not be in the past
        Calendar todayMidnight = Calendar.getInstance();
        todayMidnight.set(Calendar.HOUR_OF_DAY, 0);
        todayMidnight.set(Calendar.MINUTE, 0);
        todayMidnight.set(Calendar.SECOND, 0);
        todayMidnight.set(Calendar.MILLISECOND, 0);
        datePickerDialog.getDatePicker().setMinDate(todayMidnight.getTimeInMillis());

        datePickerDialog.show();
    }

    private void showTimePicker() {
        final Calendar now = Calendar.getInstance();
        int hour = isTimeSelected ? selectedCalendar.get(Calendar.HOUR_OF_DAY) : now.get(Calendar.HOUR_OF_DAY);
        int minute = isTimeSelected ? selectedCalendar.get(Calendar.MINUTE) : now.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, selectedMinute) -> {
                    selectedCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    selectedCalendar.set(Calendar.MINUTE, selectedMinute);
                    isTimeSelected = true;
                    updateTimeDisplay();
                },
                hour, minute, true
        );
        timePickerDialog.show();
    }

    private void updateDateDisplay() {
        String formattedDate = String.format(Locale.getDefault(), "%02d. %02d. %d",
                selectedCalendar.get(Calendar.DAY_OF_MONTH),
                selectedCalendar.get(Calendar.MONTH) + 1,
                selectedCalendar.get(Calendar.YEAR));
        tvSelectDate.setText(formattedDate);
    }

    private void updateTimeDisplay() {
        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d",
                selectedCalendar.get(Calendar.HOUR_OF_DAY),
                selectedCalendar.get(Calendar.MINUTE));
        tvSelectTime.setText(formattedTime);
    }

    private void setupContactMethodRadioGroup() {
        rgContactMethod.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton rb = findViewById(checkedId);
            if (rb != null) {
                selectedContactMethod = rb.getText().toString();
                Toast.makeText(RezervacijaActivity.this,
                        getString(R.string.toast_contact_method_selected, selectedContactMethod),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupSubmitButton() {
        btnSubmit.setOnClickListener(v -> validateAndSubmit());
    }

    private void validateAndSubmit() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        boolean isValid = true;

        if (TextUtils.isEmpty(name)) {
            etName.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.error_required_field));
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.error_invalid_email));
            isValid = false;
        }

        if (TextUtils.isEmpty(phone)) {
            etPhone.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        if (TextUtils.isEmpty(description)) {
            etDescription.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        if (!isDateSelected) {
            Toast.makeText(this, R.string.error_select_date, Toast.LENGTH_SHORT).show();
            isValid = false;
        } else {
            Calendar todayMidnight = Calendar.getInstance();
            todayMidnight.set(Calendar.HOUR_OF_DAY, 0);
            todayMidnight.set(Calendar.MINUTE, 0);
            todayMidnight.set(Calendar.SECOND, 0);
            todayMidnight.set(Calendar.MILLISECOND, 0);

            Calendar selectedDateMidnight = (Calendar) selectedCalendar.clone();
            selectedDateMidnight.set(Calendar.HOUR_OF_DAY, 0);
            selectedDateMidnight.set(Calendar.MINUTE, 0);
            selectedDateMidnight.set(Calendar.SECOND, 0);
            selectedDateMidnight.set(Calendar.MILLISECOND, 0);

            if (selectedDateMidnight.before(todayMidnight)) {
                Toast.makeText(this, R.string.error_past_date, Toast.LENGTH_SHORT).show();
                isValid = false;
            }
        }

        if (!isTimeSelected) {
            Toast.makeText(this, R.string.error_select_time, Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        if (rgContactMethod.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_select_contact, Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        if (isValid) {
            showConfirmationDialog(name);
        }
    }

    private void showConfirmationDialog(String name) {
        String dateStr = String.format(Locale.getDefault(), "%02d. %02d. %d",
                selectedCalendar.get(Calendar.DAY_OF_MONTH),
                selectedCalendar.get(Calendar.MONTH) + 1,
                selectedCalendar.get(Calendar.YEAR));
        String timeStr = String.format(Locale.getDefault(), "%02d:%02d",
                selectedCalendar.get(Calendar.HOUR_OF_DAY),
                selectedCalendar.get(Calendar.MINUTE));

        String message = getString(R.string.dialog_msg_format,
                deviceType,
                selectedServiceType,
                name,
                dateStr,
                timeStr,
                selectedContactMethod
        );

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_title_confirm)
                .setMessage(message)
                .setPositiveButton(R.string.btn_confirm, (dialog, which) -> {
                    Toast.makeText(RezervacijaActivity.this, R.string.toast_success, Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton(R.string.btn_cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}