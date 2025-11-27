package mx.tecnm.cdhidalgo.sicenetapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityPaymentBinding

class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibimos los datos enviados desde MainActivity
        val concepto = intent.getStringExtra("CONCEPTO_ADEUDO") ?: "Concepto no disponible"
        val monto = intent.getDoubleExtra("MONTO_ADEUDO", 0.0)

        // Mostramos los datos en la UI
        binding.paymentConcept.text = "Concepto: $concepto"
        binding.paymentAmount.text = "Monto a pagar: $${String.format("%.2f", monto)}"

        // Configuramos el botón de confirmación de pago
        binding.confirmPaymentButton.setOnClickListener {
            // Validamos que los campos de la tarjeta no estén vacíos
            val nameTit = binding.nameTitEditText.text.toString()
            val cardNumber = binding.cardNumberEditText.text.toString()
            val expiryDate = binding.expiryDateEditText.text.toString()
            val cvv = binding.cvvEditText.text.toString()

            if (nameTit.isNotBlank() && cardNumber.isNotBlank() && expiryDate.isNotBlank() && cvv.isNotBlank())
            {
                // Si TODOS los campos están llenos, simulamos el pago
                simularPago(concepto, monto)
            } else {
                // Si falta algún dato, mostramos una alerta
                Toast.makeText(this, "Por favor, complete todos los datos de la tarjeta.", Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun simularPago(concepto: String, monto: Double) {
        //1. Mostramos el mensaje flotante de éxito
        Toast.makeText(this, "¡Felicidades, ya no debes nada!", Toast.LENGTH_LONG).show()
        // 2. Creamos y mostramos un diálogo con el "recibo"
        val recibo = "Pago Exitoso\n\n" +
                "Concepto: $concepto\n" +
                "Monto Pagado: $${String.format("%.2f", monto)}"

        AlertDialog.Builder(this)
            .setTitle("Recibo de Pago")
            .setMessage(recibo)
            .setPositiveButton("Aceptar") { dialog, _ ->
                // 3. Cuando el usuario presiona "Aceptar", preparamos el resultado
                val resultIntent = Intent()
                resultIntent.putExtra("PAGO_REALIZADO", true)
                setResult(Activity.RESULT_OK, resultIntent)

                // 4. Y cerramos la pantalla para volver a MainActivity
                finish()
            }
            .setCancelable(false)
            .show()
    }
}







