package com.engyi.new_expend_tracker_lap4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    private TextView summary;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        summary = view.findViewById(R.id.homeSummary);
        return view;
    }
    @Override
    public void onResume() {
        super.onResume();
        if (summary != null) {
            String totalExpenses = ExpenseData.getTotalExpenses();
            summary.setText("Latest expense summary: $" + totalExpenses);
        }
    }
}