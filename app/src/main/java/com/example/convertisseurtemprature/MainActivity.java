package com.example.convertisseurtemperature;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Initialiser les composants de l'interface utilisateur
        EditText etInput = findViewById(R.id.et_input);
        RadioButton rbToCelsius = findViewById(R.id.rb_to_celsius);
        RadioButton rbToFahrenheit = findViewById(R.id.rb_to_fahrenheit);
        Button btnConvert = findViewById(R.id.btn_convert);
        TextView tvResult = findViewById(R.id.tv_result);
        // Gérer le clic sur le bouton de conversion
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = etInput.getText().toString();
                // Vérifier que l'utilisateur a bien entré une valeur
                if (!input.isEmpty()) {
                    double temperature = Double.parseDouble(input);
                    double result;
                    // Conversion selon le choix de l'utilisateur
                    if (rbToCelsius.isChecked()) {
                        result = (temperature - 32) / 1.8;
                        tvResult.setText("Résultat : " + result + " °C");
                    } else if (rbToFahrenheit.isChecked()) {
                        result = (temperature * 1.8) + 32;
                        tvResult.setText("Résultat : " + result + " °F");
                    } else {
                        tvResult.setText("Veuillez sélectionner une option.");
                    }
                } else {
                    tvResult.setText("Veuillez entrer une température.");
                }
            }
        });
    }
}
