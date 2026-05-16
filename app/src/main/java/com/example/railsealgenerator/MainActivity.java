package com.example.railsealgenerator;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private static final int MAX_RAILCARS = 14;
    private static final int DEFAULT_LIDS = 5;

    private LinearLayout mainLayout;
    private EditText railcarCountInput;
    private EditText firstSealInput;
    private LinearLayout lidInputsLayout;
    private LinearLayout resultsLayout;
    private final List<EditText> lidCountInputs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildUi();
    }

    private void buildUi() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(dp(18), dp(22), dp(18), dp(28));
        mainLayout.setBackgroundColor(0xFFF6F8FB);
        scrollView.addView(mainLayout);

        TextView title = text("Rail Seal Generator", 26, Typeface.BOLD);
        title.setTextColor(0xFF1D2733);
        mainLayout.addView(title);

        TextView subtitle = text("Generate sequential seals for lids and bottom gates.", 15, Typeface.NORMAL);
        subtitle.setTextColor(0xFF576475);
        subtitle.setPadding(0, dp(4), 0, dp(18));
        mainLayout.addView(subtitle);

        railcarCountInput = input("Number of railcars (max 14)", InputType.TYPE_CLASS_NUMBER);
        mainLayout.addView(label("Railcars"));
        mainLayout.addView(railcarCountInput);

        firstSealInput = input("Starting seal ID, e.g. SEAL-0001", InputType.TYPE_CLASS_TEXT);
        mainLayout.addView(label("Security seal ID sequence"));
        mainLayout.addView(firstSealInput);

        Button setupButton = button("Set railcar lids");
        setupButton.setOnClickListener(v -> rebuildLidInputs());
        mainLayout.addView(setupButton);

        lidInputsLayout = new LinearLayout(this);
        lidInputsLayout.setOrientation(LinearLayout.VERTICAL);
        lidInputsLayout.setPadding(0, dp(12), 0, 0);
        mainLayout.addView(lidInputsLayout);

        resultsLayout = new LinearLayout(this);
        resultsLayout.setOrientation(LinearLayout.VERTICAL);
        resultsLayout.setPadding(0, dp(12), 0, 0);
        mainLayout.addView(resultsLayout);

        setContentView(scrollView);
    }

    private void rebuildLidInputs() {
        int railcarCount = parseInt(railcarCountInput, 1, MAX_RAILCARS, "Railcar count must be between 1 and 14.");
        if (railcarCount == -1) {
            return;
        }

        lidInputsLayout.removeAllViews();
        resultsLayout.removeAllViews();
        lidCountInputs.clear();

        TextView sectionTitle = text("Lids per railcar", 20, Typeface.BOLD);
        sectionTitle.setTextColor(0xFF1D2733);
        sectionTitle.setPadding(0, dp(8), 0, dp(6));
        lidInputsLayout.addView(sectionTitle);

        for (int i = 1; i <= railcarCount; i++) {
            EditText input = input("5", InputType.TYPE_CLASS_NUMBER);
            input.setText(String.valueOf(DEFAULT_LIDS));
            lidInputsLayout.addView(label("Railcar " + i + " lids"));
            lidInputsLayout.addView(input);
            lidCountInputs.add(input);
        }

        Button generateButton = button("Generate seals");
        generateButton.setOnClickListener(v -> generateResults());
        lidInputsLayout.addView(generateButton);
    }

    private void generateResults() {
        if (lidCountInputs.isEmpty()) {
            rebuildLidInputs();
            if (lidCountInputs.isEmpty()) {
                return;
            }
        }

        List<Integer> lidCounts = new ArrayList<>();
        for (int i = 0; i < lidCountInputs.size(); i++) {
            int lids = parseInt(lidCountInputs.get(i), 1, 99, "Railcar " + (i + 1) + " needs at least 1 lid.");
            if (lids == -1) {
                return;
            }
            lidCounts.add(lids);
        }

        try {
            List<RailcarSealResult> results = SealGenerator.generate(firstSealInput.getText().toString(), lidCounts);
            showResults(results);
        } catch (IllegalArgumentException ex) {
            toast(ex.getMessage());
        }
    }

    private void showResults(List<RailcarSealResult> results) {
        resultsLayout.removeAllViews();

        TextView sectionTitle = text("Generated seals", 20, Typeface.BOLD);
        sectionTitle.setTextColor(0xFF1D2733);
        sectionTitle.setPadding(0, dp(10), 0, dp(6));
        resultsLayout.addView(sectionTitle);

        for (RailcarSealResult result : results) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(14), dp(12), dp(14), dp(12));
            card.setBackgroundColor(0xFFFFFFFF);

            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(0, dp(8), 0, dp(8));
            card.setLayoutParams(cardParams);

            TextView heading = text("Railcar " + result.carNumber + " (" + result.lidCount + " lids, 3 gates)", 17, Typeface.BOLD);
            heading.setTextColor(0xFF176B87);
            heading.setPadding(0, 0, 0, dp(8));
            card.addView(heading);

            card.addView(resultLine("TopFirst", result.topFirst));
            card.addView(resultLine("TopLast", result.topLast));
            card.addView(resultLine("BottomFirst", result.bottomFirst));
            card.addView(resultLine("BottomLast", result.bottomLast));

            resultsLayout.addView(card);
        }
    }

    private TextView resultLine(String name, String sealId) {
        TextView view = text(name + ": " + sealId, 16, Typeface.NORMAL);
        view.setTextColor(0xFF1D2733);
        view.setPadding(0, dp(3), 0, dp(3));
        return view;
    }

    private EditText input(String hint, int inputType) {
        EditText editText = new EditText(this);
        editText.setHint(hint);
        editText.setInputType(inputType);
        editText.setSingleLine(true);
        editText.setTextSize(16);
        editText.setTextColor(0xFF1D2733);
        editText.setHintTextColor(0xFF8A95A3);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, dp(12));
        editText.setLayoutParams(params);
        return editText;
    }

    private TextView label(String value) {
        TextView label = text(value, 14, Typeface.BOLD);
        label.setTextColor(0xFF3D4856);
        label.setPadding(0, dp(8), 0, 0);
        return label;
    }

    private Button button(String value) {
        Button button = new Button(this);
        button.setText(value);
        button.setAllCaps(false);
        button.setTextSize(16);
        button.setTextColor(0xFFFFFFFF);
        button.setBackgroundColor(0xFF176B87);
        button.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(48)
        );
        params.setMargins(0, dp(8), 0, dp(8));
        button.setLayoutParams(params);
        return button;
    }

    private TextView text(String value, int sizeSp, int style) {
        TextView textView = new TextView(this);
        textView.setText(value);
        textView.setTextSize(sizeSp);
        textView.setTypeface(Typeface.DEFAULT, style);
        return textView;
    }

    private int parseInt(EditText input, int min, int max, String error) {
        try {
            int value = Integer.parseInt(input.getText().toString().trim());
            if (value < min || value > max) {
                toast(error);
                return -1;
            }
            return value;
        } catch (NumberFormatException ex) {
            toast(error);
            return -1;
        }
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
