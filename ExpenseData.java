package com.engyi.new_expend_tracker_lap4;

import java.util.ArrayList;
import java.util.List;

public class ExpenseData {
    private static final List<Expense> expenseList = new ArrayList<>();

    public static List<Expense> getExpenses(){
        return expenseList;
    }

    public static void addExpense(Expense e){
        expenseList.add(e);
    }

    public static String getTotalExpenses(){
        double total = 0;
        for(Expense e : expenseList){
            try { total += Double.parseDouble(e.amount); } catch(Exception ex) {}
        }
        return String.valueOf(total);
    }
}
