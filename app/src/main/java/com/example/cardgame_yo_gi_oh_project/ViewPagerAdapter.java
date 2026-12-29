package com.example.cardgame_yo_gi_oh_project;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter {
    public class ViewPagerLogAdapter extends FragmentStateAdapter {
        public ViewPagerLogAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        public ViewPagerLogAdapter(@NonNull Fragment fragment) {
            super(fragment);
        }

        public ViewPagerLogAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0:
                    return new Duel();
                case 1:
                    return new SignUp();
                default:
                    return new Duel();

            }
        }

        @Override
        public int getItemCount() {
            return 2;
        }
    }
}
