package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int quantidade = 0; // Variável global para contar os hambúrgueres

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Função para o botão "+"
    public void somar(View view) {
        quantidade = quantidade + 1;
        atualizarTela();
    }

    // Função para o botão "-"
    public void subtrair(View view) {
        if (quantidade > 0) { // Trava matemática para não ficar negativo
            quantidade = quantidade - 1;
            atualizarTela();
        }
    }

    // Função auxiliar para atualizar o número na tela
    private void atualizarTela() {
        TextView textoQuantidade = findViewById(R.id.text_quantidade);
        textoQuantidade.setText(String.valueOf(quantidade));
    }

    // Função principal do botão "Fazer Pedido"
    public void enviarPedido(View view) {
        EditText campoNome = findViewById(R.id.edit_nome);
        CheckBox checkBacon = findViewById(R.id.check_bacon);
        CheckBox checkQueijo = findViewById(R.id.check_queijo);
        CheckBox checkOnion = findViewById(R.id.check_onion);
        TextView textoResumo = findViewById(R.id.text_resumo);

        boolean temBacon = checkBacon.isChecked();
        boolean temQueijo = checkQueijo.isChecked();
        boolean temOnion = checkOnion.isChecked();

        // Cálculo do preço
        int precoBase = 20;
        if (temBacon) precoBase += 2;
        if (temQueijo) precoBase += 2;
        if (temOnion) precoBase += 3;
        int precoTotal = precoBase * quantidade;

        // Montando o texto exato pedido no roteiro
        String resumo = "Nome do cliente: " + campoNome.getText().toString() + "\n" +
                "Tem Bacon? " + (temBacon ? "Sim" : "Não") + "\n" +
                "Tem Queijo? " + (temQueijo ? "Sim" : "Não") + "\n" +
                "Tem Onion Rings? " + (temOnion ? "Sim" : "Não") + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Preço final: R$ " + precoTotal;

        textoResumo.setText(resumo); // Mostra o resumo final na tela

        // Configurando o envio por e-mail (Intent)
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + campoNome.getText().toString());
        intent.putExtra(Intent.EXTRA_TEXT, resumo);

        // Se o celular do usuário tiver um app de e-mail, ele abre
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}