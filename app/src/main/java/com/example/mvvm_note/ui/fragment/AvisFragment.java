package com.example.mvvm_note.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.mvvm_note.databinding.FragmentAvisBinding;
import com.example.mvvm_note.logique.AvisSeance;
import com.example.mvvm_note.viewmodel.MeteoViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AvisFragment extends Fragment {

    private FragmentAvisBinding binding;
    private MeteoViewModel viewModel;

    // Les deux données nécessaires au calcul.
    // "null" tant qu'elles ne sont pas encore chargées.
    private Integer aqi;
    private Double temperature;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAvisBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this)
                .get(MeteoViewModel.class);

        // Température actuelle (déjà chargée par l'accueil)
        viewModel.getMeteo().observe(getViewLifecycleOwner(), meteo -> {
            temperature = meteo.getMain().getTemperature();
            afficher();
        });

        // Indice de qualité de l'air (déjà chargé par l'accueil)
        viewModel.getQualiteAir().observe(getViewLifecycleOwner(), air -> {
            if (air == null || air.getList() == null
                    || air.getList().isEmpty()) {
                return;
            }
            aqi = air.getList().get(0).getMain().getAqi();
            afficher();
        });

        // Erreur réseau
        viewModel.getErreur().observe(getViewLifecycleOwner(), msg -> {
            binding.textErreur.setText(msg);
            binding.textErreur.setVisibility(
                    msg == null ? View.GONE : View.VISIBLE);
        });
    }

    // Le calcul est fait par la classe testable AvisSeance.
    // On n'affiche que quand les deux données sont arrivées.
    private void afficher() {
        if (aqi == null || temperature == null) {
            return;
        }
        binding.textAvisTerre.setText(
                AvisSeance.avisTerre(aqi, temperature));
        binding.textAvisEau.setText(
                AvisSeance.avisEau(aqi, temperature));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
