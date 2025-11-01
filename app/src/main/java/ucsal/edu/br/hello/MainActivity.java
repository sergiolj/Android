package ucsal.edu.br.hello;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    // Atributos criados no Hello World
    private Button btnChangeText;
    private Button btnChangeView;
    private TextView msg;
    private Boolean modified = false;
    private TextInputEditText input;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.recyclerView), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        msg = findViewById(R.id.textViewHelloW);
        btnChangeText = findViewById(R.id.btn_ChText);
        btnChangeView = findViewById(R.id.btn_MainChView);
        input = findViewById(R.id.txt_field);

        btnChangeText.setOnClickListener(v -> {
            if(!modified || input.getText().toString()!=""){
                String st = getString(R.string.hello_world) + Objects.requireNonNull(input.getText()).toString();
                msg.setText(st);
                modified = true;
                input.setText("");
            }else{
                msg.setText(R.string.hello_world);
                modified = false;
            }
        });

        btnChangeView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LayoutsActivity.class);
            startActivity(intent);
        });

    }


}