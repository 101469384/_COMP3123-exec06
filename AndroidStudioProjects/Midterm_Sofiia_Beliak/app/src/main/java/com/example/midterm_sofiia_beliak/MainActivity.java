package com.example.midterm_sofiia_beliak;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EditText inputNumber;
    private Button btnGenerate;
    private ListView listView;

    private ArrayAdapter<String> adapter;
    private final ArrayList<String> rows = new ArrayList<>();
    private Integer currentNumber = null;

    private static final String KEY_LIST = "key_list";
    private static final String KEY_NUMBER = "key_number";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber = findViewById(R.id.inputNumber);
        btnGenerate = findViewById(R.id.btnGenerate);
        listView = findViewById(R.id.listView);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows);
        listView.setAdapter(adapter);

        // Restore data if screen rotated
        if (savedInstanceState != null) {
            ArrayList<String> saved = savedInstanceState.getStringArrayList(KEY_LIST);
            if (saved != null) {
                rows.clear();
                rows.addAll(saved);
                adapter.notifyDataSetChanged();
            }
            if (savedInstanceState.containsKey(KEY_NUMBER)) {
                currentNumber = savedInstanceState.getInt(KEY_NUMBER);
            }
        }

        // ✅ Button click
        btnGenerate.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Generating…", Toast.LENGTH_SHORT).show();
            generate();
        });

        // Tap a row to delete
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String item = rows.get(position);
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Delete row?")
                    .setMessage("Do you want to delete this row?\n\n" + item)
                    .setPositiveButton("Delete", (d, w) -> {
                        rows.remove(position);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "Deleted: " + item, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    // ✅ Generate multiplication table
    private void generate() {
        String text = inputNumber.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            inputNumber.setError("Enter a number");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            inputNumber.setError("Invalid number");
            return;
        }

        rows.clear();
        for (int i = 1; i <= 10; i++) {
            rows.add(n + " × " + i + " = " + (n * i));
        }
        adapter.notifyDataSetChanged();

        DataStore.addNumber(n, rows);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putStringArrayList(KEY_LIST, new ArrayList<>(rows));
        if (currentNumber != null) outState.putInt(KEY_NUMBER, currentNumber);
    }

    // Menu (History + Clear)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;
        } else if (id == R.id.action_clear) {
            if (rows.isEmpty()) {
                Toast.makeText(this, "Nothing to clear", Toast.LENGTH_SHORT).show();
                return true;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Clear all?")
                    .setMessage("Delete all rows from the current table?")
                    .setPositiveButton("Clear", (d, w) -> {
                        rows.clear();
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Cleared all rows", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}