package id.aliansyah.faraidh;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String[][] PANDUAN_FARAIDH = {
        {
            "Suami",
            "Pasangan",
            "1/2 atau 1/4",
            "Mendapat 1/2 jika pewaris tidak meninggalkan anak/cucu, dan 1/4 jika meninggalkan anak/cucu."
        },
        {
            "Istri",
            "Pasangan",
            "1/4 atau 1/8",
            "Mendapat 1/4 jika tidak ada anak/cucu, dan 1/8 jika ada anak/cucu (dibagi rata jika istri lebih dari satu)."
        },
        {
            "Ibu",
            "Orang Tua",
            "1/3 atau 1/6",
            "Mendapat 1/3 jika tidak ada anak/cucu dan tidak ada beberapa saudara, serta 1/6 jika ada anak/cucu atau beberapa saudara."
        },
        {
            "Ayah",
            "Orang Tua",
            "1/6 dan/atau Ashabah",
            "Mendapat 1/6 bila ada anak laki-laki; 1/6 + sisa (ashabah) bila hanya ada anak perempuan; dan ashabah penuh bila tidak ada anak."
        },
        {
            "Anak Laki-laki & Perempuan",
            "Keturunan",
            "Ashabah (2 : 1)",
            "Jika ada anak laki-laki, mereka menjadi ashabah dengan perbandingan 2 bagian anak laki-laki : 1 bagian anak perempuan. Jika hanya anak perempuan: 1 orang = 1/2, 2 atau lebih = 2/3."
        }
    };

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }

    private GradientDrawable cardBg(String bgHex, String strokeHex) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor(bgHex));
        gd.setCornerRadius(dp(12));
        gd.setStroke(dp(1), Color.parseColor(strokeHex));
        return gd;
    }

    private String rupiah(double amount) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        nf.setMaximumFractionDigits(0);
        return nf.format(Math.max(0, Math.round(amount)));
    }

    private double parseDouble(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) return 0;
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private int parseInt(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) return 0;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private EditText makeNumberInput(String hint, String defaultVal) {
        EditText et = new EditText(this);
        et.setHint(hint);
        et.setText(defaultVal);
        et.setInputType(InputType.TYPE_CLASS_NUMBER);
        et.setTextColor(Color.parseColor("#F8FAFC"));
        et.setHintTextColor(Color.parseColor("#64748B"));
        et.setTextSize(14.5f);
        et.setPadding(dp(12), dp(10), dp(12), dp(10));
        et.setBackground(cardBg("#0F172A", "#334155"));
        return et;
    }

    private TextView makeLabel(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.parseColor("#CBD5E1"));
        tv.setTextSize(13f);
        tv.setTypeface(null, Typeface.BOLD);
        tv.setPadding(0, dp(8), 0, dp(4));
        return tv;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.parseColor("#0F1115"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(20), dp(16), dp(28));
        scroll.addView(root);

        TextView tvHeader = new TextView(this);
        tvHeader.setText("Faraidh");
        tvHeader.setTextColor(Color.parseColor("#F8FAFC"));
        tvHeader.setTextSize(25f);
        tvHeader.setTypeface(null, Typeface.BOLD);
        root.addView(tvHeader);

        TextView tvSub = new TextView(this);
        tvSub.setText("Kalkulator & Ringkasan Bagian Waris Islam");
        tvSub.setTextColor(Color.parseColor("#94A3B8"));
        tvSub.setTextSize(13.5f);
        tvSub.setPadding(0, dp(2), 0, dp(14));
        root.addView(tvSub);

        // Kartu Input Harta & Ahli Waris
        LinearLayout formCard = new LinearLayout(this);
        formCard.setOrientation(LinearLayout.VERTICAL);
        formCard.setPadding(dp(14), dp(14), dp(14), dp(14));
        formCard.setBackground(cardBg("#161B22", "#263040"));
        root.addView(formCard);

        EditText etTotal = makeNumberInput("Contoh: 100000000", "");
        EditText etJenazah = makeNumberInput("Biaya jenazah", "0");
        EditText etUtang = makeNumberInput("Utang pewaris", "0");
        EditText etWasiat = makeNumberInput("Wasiat (maks. 1/3 sisa)", "0");

        formCard.addView(makeLabel("Total Harta Kotor (Rp)"));
        formCard.addView(etTotal);
        formCard.addView(makeLabel("Biaya Pengurusan Jenazah (Rp)"));
        formCard.addView(etJenazah);
        formCard.addView(makeLabel("Utang Pewaris (Rp)"));
        formCard.addView(etUtang);
        formCard.addView(makeLabel("Wasiat (Rp)"));
        formCard.addView(etWasiat);

        formCard.addView(makeLabel("Pewaris yang Wafat"));
        Spinner spPewaris = new Spinner(this);
        ArrayAdapter<String> pewarisAdapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            new String[]{"Laki-laki (Istri)", "Perempuan (Suami)"}
        );
        spPewaris.setAdapter(pewarisAdapter);
        formCard.addView(spPewaris);

        EditText etPasangan = makeNumberInput("0", "0");
        formCard.addView(makeLabel("Jumlah Istri / Suami (0-4 / 0-1)"));
        formCard.addView(etPasangan);

        formCard.addView(makeLabel("Ayah Ada?"));
        Spinner spAyah = new Spinner(this);
        spAyah.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Tidak", "Ya"}));
        formCard.addView(spAyah);

        formCard.addView(makeLabel("Ibu Ada?"));
        Spinner spIbu = new Spinner(this);
        spIbu.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Tidak", "Ya"}));
        formCard.addView(spIbu);

        EditText etAnakL = makeNumberInput("0", "0");
        EditText etAnakP = makeNumberInput("0", "0");
        formCard.addView(makeLabel("Jumlah Anak Laki-laki"));
        formCard.addView(etAnakL);
        formCard.addView(makeLabel("Jumlah Anak Perempuan"));
        formCard.addView(etAnakP);

        Button btnHitung = new Button(this);
        btnHitung.setText("Hitung Pembagian Waris");
        btnHitung.setTextColor(Color.parseColor("#0F1115"));
        btnHitung.setTypeface(null, Typeface.BOLD);
        btnHitung.setBackground(cardBg("#34D399", "#34D399"));
        LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        btnLp.topMargin = dp(14);
        btnHitung.setLayoutParams(btnLp);
        formCard.addView(btnHitung);

        // Kotak Hasil
        LinearLayout hasilCard = new LinearLayout(this);
        hasilCard.setOrientation(LinearLayout.VERTICAL);
        hasilCard.setPadding(dp(14), dp(14), dp(14), dp(14));
        hasilCard.setBackground(cardBg("#161B22", "#34D399"));
        hasilCard.setVisibility(View.GONE);
        LinearLayout.LayoutParams hasilLp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        hasilLp.topMargin = dp(14);
        hasilCard.setLayoutParams(hasilLp);
        root.addView(hasilCard);

        TextView tvHasil = new TextView(this);
        tvHasil.setTextColor(Color.parseColor("#E2E8F0"));
        tvHasil.setTextSize(13.5f);
        hasilCard.addView(tvHasil);

        btnHitung.setOnClickListener(v -> {
            double total = parseDouble(etTotal);
            double jenazah = parseDouble(etJenazah);
            double utang = parseDouble(etUtang);
            double wasiatInput = parseDouble(etWasiat);

            double sisaSetelahUtang = Math.max(0, total - jenazah - utang);
            double wasiatSah = Math.min(wasiatInput, sisaSetelahUtang / 3.0);
            double hartaBagi = Math.max(0, sisaSetelahUtang - wasiatSah);

            boolean pewarisLaki = spPewaris.getSelectedItemPosition() == 0;
            int jmlPasangan = Math.max(0, parseInt(etPasangan));
            boolean adaAyah = spAyah.getSelectedItemPosition() == 1;
            boolean adaIbu = spIbu.getSelectedItemPosition() == 1;
            int anakL = Math.max(0, parseInt(etAnakL));
            int anakP = Math.max(0, parseInt(etAnakP));
            boolean punyaAnak = (anakL + anakP) > 0;

            double porsiTetap = 0;
            StringBuilder sb = new StringBuilder();
            sb.append("Harta Siap Bagi: ").append(rupiah(hartaBagi)).append("\n");
            sb.append("Wasiat Sah (maks 1/3): ").append(rupiah(wasiatSah)).append("\n\n");

            if (pewarisLaki && jmlPasangan > 0) {
                int jmlIstri = Math.min(jmlPasangan, 4);
                double p = punyaAnak ? (1.0 / 8.0) : (1.0 / 4.0);
                porsiTetap += p;
                double nom = hartaBagi * p;
                sb.append("• Istri (").append(jmlIstri).append("): ").append(rupiah(nom))
                  .append(" [").append(punyaAnak ? "1/8" : "1/4").append("]\n");
            } else if (!pewarisLaki && jmlPasangan > 0) {
                double p = punyaAnak ? (1.0 / 4.0) : (1.0 / 2.0);
                porsiTetap += p;
                sb.append("• Suami: ").append(rupiah(hartaBagi * p))
                  .append(" [").append(punyaAnak ? "1/4" : "1/2").append("]\n");
            }

            if (adaIbu) {
                double p = punyaAnak ? (1.0 / 6.0) : (1.0 / 3.0);
                porsiTetap += p;
                sb.append("• Ibu: ").append(rupiah(hartaBagi * p))
                  .append(" [").append(punyaAnak ? "1/6" : "1/3").append("]\n");
            }

            boolean ayahAshabah = false;
            double nominalAyahTetap = 0;
            if (adaAyah) {
                if (anakL > 0) {
                    porsiTetap += (1.0 / 6.0);
                    nominalAyahTetap = hartaBagi * (1.0 / 6.0);
                    sb.append("• Ayah: ").append(rupiah(nominalAyahTetap)).append(" [1/6]\n");
                } else if (anakP > 0) {
                    porsiTetap += (1.0 / 6.0);
                    ayahAshabah = true;
                    nominalAyahTetap = hartaBagi * (1.0 / 6.0);
                } else {
                    ayahAshabah = true;
                }
            }

            if (anakL == 0 && anakP > 0) {
                double p = (anakP == 1) ? (1.0 / 2.0) : (2.0 / 3.0);
                porsiTetap += p;
                sb.append("• Anak Perempuan (").append(anakP).append("): ").append(rupiah(hartaBagi * p))
                  .append(" [").append(anakP == 1 ? "1/2" : "2/3").append("]\n");
            }

            double sisaPorsi = Math.max(0, 1.0 - porsiTetap);
            double sisaNominal = hartaBagi * sisaPorsi;

            if (anakL > 0) {
                int bobot = (anakL * 2) + anakP;
                double satuBagian = sisaNominal / bobot;
                sb.append("• Anak Laki-laki (").append(anakL).append("): ").append(rupiah(satuBagian * 2 * anakL))
                  .append(" [Ashabah]\n");
                if (anakP > 0) {
                    sb.append("• Anak Perempuan (").append(anakP).append("): ").append(rupiah(satuBagian * anakP))
                      .append(" [Ashabah]\n");
                }
            } else if (ayahAshabah) {
                double totalAyah = nominalAyahTetap + sisaNominal;
                sb.append("• Ayah: ").append(rupiah(totalAyah))
                  .append(anakP > 0 ? " [1/6 + Ashabah]\n" : " [Ashabah]\n");
            }

            tvHasil.setText(sb.toString().trim());
            hasilCard.setVisibility(View.VISIBLE);
        });

        // Judul Panduan
        TextView tvPanduan = new TextView(this);
        tvPanduan.setText("Ringkasan Bagian Ahli Waris");
        tvPanduan.setTextColor(Color.parseColor("#F8FAFC"));
        tvPanduan.setTextSize(17f);
        tvPanduan.setTypeface(null, Typeface.BOLD);
        tvPanduan.setPadding(0, dp(20), 0, dp(8));
        root.addView(tvPanduan);

        for (String[] item : PANDUAN_FARAIDH) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(12), dp(12), dp(12), dp(12));
            card.setBackground(cardBg("#161B22", "#263040"));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            lp.bottomMargin = dp(8);
            card.setLayoutParams(lp);

            TextView tvTitle = new TextView(this);
            tvTitle.setText(item[0] + " — " + item[2]);
            tvTitle.setTextColor(Color.parseColor("#34D399"));
            tvTitle.setTextSize(14.5f);
            tvTitle.setTypeface(null, Typeface.BOLD);
            card.addView(tvTitle);

            TextView tvDesc = new TextView(this);
            tvDesc.setText(item[3]);
            tvDesc.setTextColor(Color.parseColor("#CBD5E1"));
            tvDesc.setTextSize(13f);
            tvDesc.setPadding(0, dp(4), 0, 0);
            card.addView(tvDesc);

            root.addView(card);
        }

        setContentView(scroll);
    }
}
