package com.petersoboyejo.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.petersoboyejo.tasktracker.databinding.FragmentCreateLeagueBinding;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

public class CreateLeagueFragment extends Fragment {

    FragmentCreateLeagueBinding binding;

    public CreateLeagueFragment() {}

    public static CreateLeagueFragment newInstance(String param1, String param2) {
        CreateLeagueFragment fragment = new CreateLeagueFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        DatePickerFragment startDatePicker = new DatePickerFragment("startDate", 0);

        DatePickerFragment endDatePicker = new DatePickerFragment("endDate", 30);

        TextView startDateEditText = binding.startDateEditText;
        TextView endDateEditText = binding.endDateEditText;

        // Init UI elements
        startDateEditText.setText(startDatePicker.getFormattedDate());
        endDateEditText.setText(endDatePicker.getFormattedDate());

        // Listeners
        startDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDatePicker.show(getParentFragmentManager(), "startDate");
            }
        });

        endDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                endDatePicker.show(getParentFragmentManager(), "endDate");
            }
        });

        getParentFragmentManager().setFragmentResultListener("startDate", this, (requestKey, bundle) -> {
            String dateResult = bundle.getString("selectedDate");
            if (dateResult != null) {
                startDateEditText.setText(dateResult);
            }
        });

        getParentFragmentManager().setFragmentResultListener("endDate", this, (requestKey, bundle) -> {
            String dateResult = bundle.getString("selectedDate");
            if (dateResult != null) {
                endDateEditText.setText(dateResult);
            }
        });

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCreateLeagueBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    private String getFormattedDate (int offset) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, offset);
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM, dd yyyy", Locale.ENGLISH);
        return sdf.format(calendar.getTime());
    }

}