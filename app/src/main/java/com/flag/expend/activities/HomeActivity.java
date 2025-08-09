package com.flag.expend.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import com.flag.expend.R;
import com.flag.expend.fragments.CategoriesFragment;
import com.flag.expend.fragments.DailyFragment;
import com.flag.expend.fragments.LendingsFragment;
import com.flag.expend.fragments.ProfileFragment;
import com.flag.expend.fragments.StatsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initializeViews();

        bottomNavigationView.setOnItemSelectedListener(bottomNavigationListener);
        bottomNavigationView.setSelectedItemId(R.id.bnav_daily);
    }

    private void initializeViews() {
        bottomNavigationView = findViewById(R.id.bottom_navigation_view);
    }

    private NavigationBarView.OnItemSelectedListener bottomNavigationListener = new NavigationBarView.OnItemSelectedListener() {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {

            Fragment selectedFragment = null;
            
            switch (item.getItemId()){
                case R.id.bnav_daily:
                    selectedFragment = new DailyFragment();
                    break;
                    
                case R.id.bnav_stats:
                    selectedFragment = new StatsFragment();
                    break;

                case R.id.bnav_categories:
                    selectedFragment = new CategoriesFragment();
                    break;

                case R.id.bnav_lendings:
                    selectedFragment = new LendingsFragment();
                    break;

                case R.id.bnav_profile:
                    selectedFragment = new ProfileFragment();
                    break;
                    
                default:
                    Toast.makeText(HomeActivity.this, "No fragment selected", Toast.LENGTH_SHORT).show();
            }

            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, selectedFragment).commit();
            
            return true;
        }
    };
}