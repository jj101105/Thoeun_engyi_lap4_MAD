package com.engyi.new_expend_tracker_lap4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ExpenseDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense_detail);

        TextView tvAmount = findViewById(R.id.detailAmount);
        TextView tvCategory = findViewById(R.id.detailCategory);
        TextView tvRemark = findViewById(R.id.detailRemark);

        int pos = getIntent().getIntExtra("position", -1);
        if(pos != -1){
            Expense e = ExpenseData.getExpenses().get(pos);
            tvAmount.setText(e.amount + " " + e.currency);
            tvCategory.setText(e.category);
            tvRemark.setText(e.remark);
        }
    }
}
