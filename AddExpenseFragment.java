package com.engyi.new_expend_tracker_lap4;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Calendar;

public class AddExpenseFragment extends Fragment {

    private EditText etAmount, etDate, etRemark;
    private Spinner spinnerCategory, spinnerCurrency;
    private Button btnSave;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_expense, container, false);
        etAmount = view.findViewById(R.id.etAmount);
        etDate = view.findViewById(R.id.etDate);
        etRemark = view.findViewById(R.id.etRemark);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);
        spinnerCurrency = view.findViewById(R.id.spinnerCurrency);
        btnSave = view.findViewById(R.id.btnSave);

        String[] currencies = {"USD", "Riel"};
        ArrayAdapter<String> currencyAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, currencies);
        currencyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurrency.setAdapter(currencyAdapter);

        String[] categories = {
                "Food",
                "Transport",
                "Shopping",
                "Entertainment",
                "Rent",
                "Health & Medical",
                "Education",
                "Personal Care",
                "Gifts & Donations",
                "Others"
        };
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        etDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveExpense());

        return view;
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (view, selectedYear, selectedMonth, selectedDay) -> {

                    String dateString = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    etDate.setText(dateString);
                },
                year, month, day);

        datePickerDialog.show();
    }

    private void saveExpense() {
        String amount = etAmount.getText().toString();
        String date = etDate.getText().toString();
        String category = spinnerCategory.getSelectedItem().toString();
        String currency = spinnerCurrency.getSelectedItem().toString();
        String remark = etRemark.getText().toString(); // Read remark

        if (amount.isEmpty() || date.isEmpty()) {
            Toast.makeText(getContext(), "Please fill in Amount and Date", Toast.LENGTH_SHORT).show();
            return;
        }

        Expense newExpense = new Expense(amount, currency, category, remark.isEmpty() ? "No remark" : remark);
        ExpenseData.addExpense(newExpense);

        String message = "Saved: " + amount + " " + currency + " for " + category + " on " + date;
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        etAmount.setText("");
        etDate.setText("");
        etRemark.setText("");


        if (getFragmentManager() != null) {
            getFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new HomeFragment())
                    .commit();
        }
    }
}