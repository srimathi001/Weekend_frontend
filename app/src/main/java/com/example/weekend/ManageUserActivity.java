package com.example.weekend;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.weekend.adapters.UserAdapter;
import com.example.weekend.databinding.ActivityManageUsersBinding;
import com.example.weekend.models.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ManageUserActivity extends AppCompatActivity implements UserAdapter.OnUserStatusChangedListener, UserAdapter.OnViewDetailsClickListener {

    private ActivityManageUsersBinding binding;
    private UserAdapter adapter;
    private List<User> fullUserList;
    private ActivityResultLauncher<Intent> verifyProfileLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityManageUsersBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // This launcher handles the result sent back from Averifyprofile
        verifyProfileLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        // A change was made on the verify screen, so we need to refresh our data
                        refreshDataOnReturn(result.getData());
                    }
                });

        setupToolbar();
        setupRecyclerView();
        setupSearch();
    }

    private void setupToolbar() {
        binding.toolbarManageUsers.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        fullUserList = new ArrayList<>();
        fullUserList.add(new User("Suriya S", "suriya.s@email.com", "SS", true));
        fullUserList.add(new User("Michael Chen", "m.chen@email.com", "MC", true));
        fullUserList.add(new User("Emma Wilson", "emma.w@email.com", "EW", false));
        fullUserList.add(new User("James Rodriguez", "j.rodriguez@email.com", "JR", true));
        fullUserList.add(new User("Sarah Kim", "s.kim@email.com", "SK", false));

        adapter = new UserAdapter(this, new ArrayList<>(fullUserList), this, this);
        binding.recyclerViewUsers.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewUsers.setAdapter(adapter);

        updateSummaryCounts();
    }

    private void setupSearch() {
        binding.searchViewUsers.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });
    }

    private void filter(String text) {
        List<User> filteredList = new ArrayList<>();
        for (User item : fullUserList) {
            if (item.name.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)) ||
                    item.email.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                filteredList.add(item);
            }
        }

        if (filteredList.isEmpty()) {
            binding.recyclerViewUsers.setVisibility(View.GONE);
            binding.tvNotFound.setVisibility(View.VISIBLE);
        } else {
            binding.recyclerViewUsers.setVisibility(View.VISIBLE);
            binding.tvNotFound.setVisibility(View.GONE);
        }
        adapter.filterList(filteredList);
    }

    private void updateSummaryCounts() {
        int total = fullUserList.size();
        int active = 0;
        for (User user : fullUserList) {
            if (user.isActive) {
                active++;
            }
        }
        int blocked = total - active;

        binding.tvTotalUsersCount.setText(String.valueOf(total));
        binding.tvActiveUsersCount.setText(String.valueOf(active));
        binding.tvBlockedUsersCount.setText(String.valueOf(blocked));
    }

    // This is called by the adapter when the user is blocked/activated from the popup menu
    @Override
    public void onStatusChanged() {
        updateSummaryCounts();
    }

    // This is called by the adapter to launch the profile screen
    @Override
    public void onViewDetails(User user) {
        Intent intent = new Intent(this, Averifyprofile.class);
        intent.putExtra("USER_NAME", user.name);
        intent.putExtra("USER_EMAIL", user.email);
        intent.putExtra("USER_INITIALS", user.initials);
        intent.putExtra("USER_STATUS", user.isActive);
        verifyProfileLauncher.launch(intent);
    }

    // --- THIS IS THE UPDATED PART ---
    // This is called when we return from the Averifyprofile screen with a result
    private void refreshDataOnReturn(Intent data) {
        // Get the updated data from the result Intent
        String updatedUserName = data.getStringExtra("USER_NAME");
        boolean newStatus = data.getBooleanExtra("NEW_STATUS", false);

        // Find the user in our main list and update their status
        for (User user : fullUserList) {
            if (user.name.equals(updatedUserName)) {
                user.isActive = newStatus;
                break; // Exit loop once user is found and updated
            }
        }

        // Re-apply the current search filter to refresh the displayed list
        String currentSearch = binding.searchViewUsers.getQuery().toString();
        filter(currentSearch);

        // Update the summary card counts
        updateSummaryCounts();
    }
}