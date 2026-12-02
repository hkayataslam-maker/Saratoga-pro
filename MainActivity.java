package com.saratoga.pro;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.*;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import com.saratoga.pro.databinding.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class MainActivity extends Activity {
	
	private MainBinding binding;
	
	private Intent inventoryIntent = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		binding = MainBinding.inflate(getLayoutInflater());
		setContentView(binding.getRoot());
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		
		binding.aiButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		binding.recipesButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		binding.addRecipeButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View _view) {
        showAddRecipeDialog();
    }
});
		
		binding.customersButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		binding.inventoryButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				startActivity(inventoryIntent);
			}
		});
		
		binding.calculateButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View _view) {

        String code = binding.edittext1.getText().toString().trim();
        String weightText = binding.edittext2.getText().toString().trim();

        if (code.isEmpty()) {
            Toast.makeText(MainActivity.this,
            "اكتب كود اللون",
            Toast.LENGTH_SHORT).show();
            return;
        }

        if (weightText.isEmpty()) {
            Toast.makeText(MainActivity.this,
            "اكتب وزن الحوض",
            Toast.LENGTH_SHORT).show();
            return;
        }

        double weight;

        try {
            weight = Double.parseDouble(weightText);
        } catch (Exception e) {
            Toast.makeText(MainActivity.this,
            "وزن الحوض غير صحيح",
            Toast.LENGTH_SHORT).show();
            return;
        }

        if (weight <= 0) {
            Toast.makeText(MainActivity.this,
            "وزن الحوض يجب أن يكون أكبر من صفر",
            Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(MainActivity.this,
        "تم إدخال البيانات بنجاح",
        Toast.LENGTH_SHORT).show();

    }
});
	}
	
	private void initializeLogic() {
}

private void showAddRecipeDialog() {

    LinearLayout layout = new LinearLayout(this);
    layout.setOrientation(LinearLayout.VERTICAL);
    layout.setPadding(30, 20, 30, 20);

    EditText codeInput = new EditText(this);
    codeInput.setHint("كود اللون");
    layout.addView(codeInput);

    EditText dyeNameInput = new EditText(this);
    dyeNameInput.setHint("اسم الصبغة");
    layout.addView(dyeNameInput);

    EditText dyeWeightInput = new EditText(this);
    dyeWeightInput.setHint("وزن الصبغة بالجرام لكل 100 كيلو");
    dyeWeightInput.setInputType(8194);
    layout.addView(dyeWeightInput);

    new AlertDialog.Builder(this)
        .setTitle("إضافة تركيبة جديدة")
        .setView(layout)
        .setPositiveButton("حفظ", (dialog, which) -> {

            String code = codeInput.getText().toString().trim();
            String dyeName = dyeNameInput.getText().toString().trim();
            String dyeWeight = dyeWeightInput.getText().toString().trim();

            if (code.isEmpty() || dyeName.isEmpty() || dyeWeight.isEmpty()) {
                Toast.makeText(this, "أكمل جميع البيانات", Toast.LENGTH_SHORT).show();
                return;
            try {
    double amount = Double.parseDouble(dyeWeight);

    if (amount <= 0) {
        Toast.makeText(this, "وزن الصبغة يجب أن يكون أكبر من صفر", Toast.LENGTH_SHORT).show();
        return;
    }

    SharedPreferences prefs = getSharedPreferences("SaratogaRecipes", MODE_PRIVATE);

    String oldData = prefs.getString("recipe_" + code, "[]");

    JSONArray dyes = new JSONArray(oldData);

    JSONObject dye = new JSONObject();
    dye.put("name", dyeName);
    dye.put("weight", amount);

    dyes.put(dye);

    prefs.edit().putString("recipe_" + code, dyes.toString()).apply();

    Toast.makeText(this, "تم حفظ الصبغة بنجاح", Toast.LENGTH_SHORT).show();

} catch (Exception e) {
    Toast.makeText(this, "تأكد من كتابة وزن صحيح", Toast.LENGTH_SHORT).show();
			}
        })
        .setNegativeButton("إلغاء", null)
        .show();
}
}
