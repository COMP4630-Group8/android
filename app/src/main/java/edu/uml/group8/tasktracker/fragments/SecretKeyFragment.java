package edu.uml.group8.tasktracker.fragments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import edu.uml.group8.tasktracker.MainActivity;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.databinding.FragmentSecretKeyBinding;

public class SecretKeyFragment extends Fragment {
    private FragmentSecretKeyBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSecretKeyBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        //KeyGenParameterSpec keySpec = new KeyGenParameterSpec.Builder(
        //);
        //KeyGenerator keyGen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        KeyGenerator keyGen = null;
        try {
            keyGen = KeyGenerator.getInstance("AES");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        //keyGen.init(256);
        try {
            keyGen.init(
                    new KeyGenParameterSpec.Builder("key2",
                            KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                            .build()
            );
        } catch (InvalidAlgorithmParameterException e) {
            throw new RuntimeException(e);
        }
        SecretKey key = keyGen.generateKey();
        String keyString = key.toString();
        binding.textViewSecretKey.setText(keyString);

        // TODO: Save secret key?

        Button buttonSecretKeyCopyToClipboard = binding.buttonSecretKeyCopyToClipboard;
        buttonSecretKeyCopyToClipboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                assert getActivity() != null;
                ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("SecretKey", binding.textViewSecretKey.getText());
                clipboard.setPrimaryClip(clip);
            }
        });

        Button buttonSecretKeyEnterApp = binding.buttonSecretKeyEnterApp;
        buttonSecretKeyEnterApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                assert getActivity() != null;
                Intent intent = new Intent(getActivity().getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });
    }
}