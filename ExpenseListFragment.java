package com.engyi.new_expend_tracker_lap4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ExpenseListFragment extends Fragment {

    private ExpenseAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.fragment_expense_list, container, false);

        RecyclerView rv = view.findViewById(R.id.recyclerViewExpenses);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ExpenseAdapter(ExpenseData.getExpenses(), getContext());
        rv.setAdapter(adapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
               if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}