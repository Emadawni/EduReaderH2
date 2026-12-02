package com.example.edureaderh2;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity
{

    private RadioButton rbEnglish, rbArabic, rbSmall, rbMedium, rbLarge;
    private TextView tvTitle, tvContent;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        String savedLang = PrefsHelper.getLanguage(this);
        String currentTags = AppCompatDelegate.getApplicationLocales().toLanguageTags();
        if (!savedLang.equals(currentTags))
        {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(savedLang));
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rbEnglish = findViewById(R.id.rbEnglish);
        rbArabic = findViewById(R.id.rbArabic);
        rbSmall = findViewById(R.id.rbSmall);
        rbMedium = findViewById(R.id.rbMedium);
        rbLarge = findViewById(R.id.rbLarge);
        tvTitle = findViewById(R.id.tvTitle);
        tvContent = findViewById(R.id.tvContent);
        Button btnSave = findViewById(R.id.btnSave);

        loadAndApplyPreferences();

        btnSave.setOnClickListener(v ->
        {
            String lang = rbArabic.isChecked() ? "ar" : "en";

            String size = "Medium";
            if (rbSmall.isChecked()) size = "Small";
            else if (rbLarge.isChecked()) size = "Large";

            PrefsHelper.saveSettings(this, lang, size);
            Toast.makeText(this, getString(R.string.msg_saved), Toast.LENGTH_SHORT).show();

            loadAndApplyPreferences();
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(lang));
        });
    }

    private void loadAndApplyPreferences()
    {
        String savedLang = PrefsHelper.getLanguage(this);
        if ("ar".equals(savedLang))
        {
            rbArabic.setChecked(true);
        }
        else
        {
            rbEnglish.setChecked(true);
        }

        String savedSize = PrefsHelper.getTextSize(this);
        switch (savedSize)
        {
            case "Small":
                rbSmall.setChecked(true);
                setLessonTextSize(16f, 13f);
                break;
            case "Large":
                rbLarge.setChecked(true);
                setLessonTextSize(26f, 21f);
                break;
            default:
                rbMedium.setChecked(true);
                setLessonTextSize(20f, 16f);
                break;
        }
    }

    private void setLessonTextSize(float titleSp, float contentSp)
    {
        tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, titleSp);
        tvContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, contentSp);
    }
}