package com.skinsync.ai.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.skinsync.ai.R;

public class AdminActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private TextView tvTotalUsers;
    private androidx.recyclerview.widget.RecyclerView recyclerViewUsers;
    private UserAdapter adapter;
    private java.util.List<java.util.Map<String, Object>> userList = new java.util.ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        db = FirebaseFirestore.getInstance();
        tvTotalUsers = findViewById(R.id.tvTotalUsers);
        recyclerViewUsers = findViewById(R.id.recyclerViewUsers);
        
        recyclerViewUsers.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        adapter = new UserAdapter(userList);
        recyclerViewUsers.setAdapter(adapter);

        loadStatistics();
    }

    private void loadStatistics() {
        db.collection("Users").get().addOnCompleteListener(task -> {
            if(task.isSuccessful() && task.getResult() != null) {
                userList.clear();
                for (com.google.firebase.firestore.DocumentSnapshot doc : task.getResult()) {
                    userList.add(doc.getData());
                }
                tvTotalUsers.setText("Total Users: " + userList.size());
                adapter.notifyDataSetChanged();
            }
        });
    }
}
