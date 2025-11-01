package ucsal.edu.br.hello;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private Button btn_ChView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.recyclerView), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_ChView = findViewById(R.id.btn_secondChView);

        // Para "voltar", você não precisa de uma nova Intent.
        // Você simplesmente "termina" (finish) a Activity atual.
        // O Android automaticamente te leva de volta para a
        // Activity anterior na "pilha" (que era a MainActivity).
        btn_ChView.setOnClickListener(v -> {
            finish();
        });
    }
}