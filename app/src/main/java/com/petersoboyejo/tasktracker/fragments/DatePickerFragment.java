package com.petersoboyejo.tasktracker.fragments;

// Docs: https://developer.android.com/develop/ui/views/components/pickers

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;

import com.petersoboyejo.tasktracker.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class DatePickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    private Calendar date;
    private final String key;

    public DatePickerFragment(String key, int offset) {
        super();
        this.key = key;
        date = Calendar.getInstance();
        date.add(Calendar.DAY_OF_YEAR, offset);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        int year = date.get(Calendar.YEAR);
        int month = date.get(Calendar.MONTH);
        int day = date.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog dpd = new DatePickerDialog(
                requireContext(),
                R.style.DatePickerTheme,
                this,
                year,
                month,
                day
        );
        Calendar currentDate = Calendar.getInstance();
        dpd.getDatePicker().setMinDate(currentDate.getTimeInMillis());
        return dpd;
    }

    public void onDateSet(DatePicker view, int year, int month, int day) {
        date.set(year, month, day);
        Bundle result = new Bundle();
        result.putString("selectedDate", getFormattedDate());
        getParentFragmentManager().setFragmentResult(key, result);
    }

    public Calendar getDate() {
        return date;
    }

    public String getFormattedDate () {
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM, dd yyyy", Locale.ENGLISH);
        return sdf.format(date.getTime());
    }

}