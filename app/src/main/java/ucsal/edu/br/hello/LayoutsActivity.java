package ucsal.edu.br.hello;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ucsal.edu.br.hello.adapter.ContactAdapter;
import ucsal.edu.br.hello.dao.ContactDao;
import ucsal.edu.br.hello.model.Contact;

public class LayoutsActivity extends AppCompatActivity {
    private Button btnExit;
    private Button btnReset;

    // Atributos da RecyclerView
    private RecyclerView recyclerView;
    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_layouts);


        recyclerView = findViewById(R.id.recyclerviewXML);
        ContactDao dao = ContactDao.getInstance();
        List<Contact> contactList = dao.getContactsList();

        adapter = new ContactAdapter(contactList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnExit = findViewById(R.id.btn_exit);
        btnExit.setOnClickListener(v -> finish());

        btnReset = findViewById(R.id.btn_reset);
        btnReset.setOnClickListener(v -> {
            dao.reset();
            if(adapter != null){
                adapter.notifyDataSetChanged();
            }
        });

    }
}
