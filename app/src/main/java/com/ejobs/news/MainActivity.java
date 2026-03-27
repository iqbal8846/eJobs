package com.ejobs.news;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.ejobs.news.adapters.JobAdapter;
import com.ejobs.news.adapters.SliderAdapter;
import com.ejobs.news.models.JobModel;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ViewPager2 viewPager;
    private RecyclerView recyclerView;
    private TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();
        setupCustomActionBar();
        setupNavigationDrawer();
        setupBackPressedHandler();
        setupSlider();
        setupTabs();
        setupRecyclerView();
    }

    private void initViews() {
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        viewPager = findViewById(R.id.slider);
        recyclerView = findViewById(R.id.jobRecycler);
        tabLayout = findViewById(R.id.tabLayout);
    }

    private void setupCustomActionBar() {
        ActionBar actionBar = getSupportActionBar();

        if (actionBar != null) {
            // Enable custom view
            actionBar.setDisplayShowCustomEnabled(true);
            actionBar.setDisplayShowTitleEnabled(false);
            actionBar.setDisplayHomeAsUpEnabled(false);

            // Inflate custom view
            View customView = getLayoutInflater().inflate(R.layout.actionbar_custom, null);

            // Set LayoutParams with no margins
            ActionBar.LayoutParams layoutParams = new ActionBar.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );

            // Remove any margins
            layoutParams.setMargins(0, 0, 0, 0);

            // Set custom view
            actionBar.setCustomView(customView, layoutParams);

            // CRITICAL: Remove insets from the parent view of custom view
            if (customView.getParent() != null) {
                View parent = (View) customView.getParent();
                parent.setPadding(0, 0, 0, 0);

                // Force set background color
                parent.setBackgroundColor(getColor(R.color.primaryDark)); // Your primary color
            }

            // Get references
            ImageView menuIcon = customView.findViewById(R.id.menuIcon);
            ImageView searchIcon = customView.findViewById(R.id.searchIcon);
            TextView appName = customView.findViewById(R.id.appName);

            // Set click listeners
            menuIcon.setOnClickListener(v -> {
                if (drawerLayout != null) {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            });

            searchIcon.setOnClickListener(v -> {
                Toast.makeText(this, "Search", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void setupNavigationDrawer() {
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_saved_jobs) {
                Toast.makeText(this, "Saved Jobs", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_applied_jobs) {
                Toast.makeText(this, "Applied Jobs", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_settings) {
                Toast.makeText(this, "Settings", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_share) {
                Toast.makeText(this, "Share App", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_rate_us) {
                Toast.makeText(this, "Rate Us", Toast.LENGTH_SHORT).show();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    private void setupBackPressedHandler() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    finish();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void setupSlider() {
        int[] images = {
                R.drawable.grameen_logo,
                R.drawable.bkash_logo,
                R.drawable.robi_logo,
                R.drawable.sample_1
        };

        SliderAdapter sliderAdapter = new SliderAdapter(images);
        viewPager.setAdapter(sliderAdapter);

        viewPager.postDelayed(new Runnable() {
            int current = 0;

            @Override
            public void run() {
                if (current == images.length) current = 0;
                viewPager.setCurrentItem(current++, true);
                viewPager.postDelayed(this, 3000);
            }
        }, 3000);
    }

    private void setupTabs() {
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String category = tab.getText().toString();
                filterJobsByCategory(category);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void filterJobsByCategory(String category) {
        Toast.makeText(this, "Showing: " + category, Toast.LENGTH_SHORT).show();
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<JobModel> jobList = new ArrayList<>();

        jobList.add(new JobModel("Grameenphone", "Software Engineer", "50k-70k", "3+ Years",
                "Dhaka", "Full-time", "16 days left"));
        jobList.add(new JobModel("bKash", "Android Developer", "40k-60k", "2+ Years",
                "Dhaka", "Full-time", "12 days left"));
        jobList.add(new JobModel("Robi", "Backend Developer", "45k-65k", "3+ Years",
                "Dhaka", "Full-time", "8 days left"));
        jobList.add(new JobModel("Dutch-Bangla Bank", "Bank Officer", "35k-45k", "1+ Years",
                "Dhaka", "Full-time", "5 days left"));
        jobList.add(new JobModel("BRAC", "Program Manager", "40k-55k", "3+ Years",
                "Dhaka", "Full-time", "10 days left"));
        jobList.add(new JobModel("Foodpanda", "iOS Developer", "55k-75k", "3+ Years",
                "Dhaka", "Full-time", "3 days left"));
        jobList.add(new JobModel("Pathao", "Flutter Developer", "35k-55k", "2+ Years",
                "Dhaka", "Full-time", "7 days left"));
        jobList.add(new JobModel("Daraz", "UI/UX Designer", "30k-50k", "1+ Years",
                "Dhaka", "Full-time", "20 days left"));

        JobAdapter adapter = new JobAdapter(jobList);
        recyclerView.setAdapter(adapter);
    }
}