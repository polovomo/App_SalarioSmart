package br.ulbra.appsalariosmart;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup rdGroup;
    RadioButton rb40, rb45, rb50;
    Button btnCalcular;
    EditText edtSalario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSalario = findViewById(R.id.edtSalario);
        rdGroup = findViewById(R.id.rdGroup);
        rb40 = findViewById(R.id.rb40);
        rb45 = findViewById(R.id.rb45);
        rb50 = findViewById(R.id.rb50);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edtSalario.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Digite o salário!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double salario = Double.parseDouble(edtSalario.getText().toString());
                double novoSalario;

                int checkedId = rdGroup.getCheckedRadioButtonId();

                if (checkedId == -1) {
                    Toast.makeText(MainActivity.this, "Selecione uma opção de aumento!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (checkedId == R.id.rb40) {
                    novoSalario = salario + (salario * 0.40);
                } else if (checkedId == R.id.rb45) {
                    novoSalario = salario + (salario * 0.45);
                } else {
                    novoSalario = salario + (salario * 0.50);
                }

                AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
                dialog.setTitle("Novo Salário");
                dialog.setMessage("Seu novo salário é: R$ " + String.format("%.2f", novoSalario));
                dialog.setNeutralButton("OK", null);
                dialog.show();
            }
        });
    }
}
