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
	
}
