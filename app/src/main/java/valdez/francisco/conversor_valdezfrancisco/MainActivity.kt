package valdez.francisco.conversor_valdezfrancisco

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.findViewTreeViewModelStoreOwner

class MainActivity : AppCompatActivity() {

    //declaramos la variable de entrada,, salida y el tipo
    lateinit var num: EditText
    lateinit var numConver: TextView
    lateinit var tipo: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //referencias al editText y al textView
        num = findViewById(R.id.inputNumber)
        numConver = findViewById(R.id.txtConvert)

        //referencias a los botones del xml
        val btnDistance: Button =    findViewById(R.id.btnDistance)
        val btnWeight: Button =      findViewById(R.id.btnWeight)
        val btnTemperature: Button = findViewById(R.id.btnTemperature)
        val btnVolume: Button =      findViewById(R.id.btnVolume)
        val btnConvert: Button =     findViewById(R.id.btnConvert)


        // cambiamos el String de la variable TIPO dependiendo de el conversor con Listeners.

        //distancia
        btnDistance.setOnClickListener{
            tipo = "distance"
        }

        //peso
        btnWeight.setOnClickListener{
            tipo = "weight"
        }

        //temperatura
        btnTemperature.setOnClickListener{
            tipo = "temperature"
        }

        //volumen
        btnVolume.setOnClickListener{
            tipo = "volume"
        }

        /* Lsitener del btnConversor
           Si recibe un NULL regresa un text de error, en cambio
           si es un digito valido llama a la funcion "convert"
        */
        btnConvert.setOnClickListener{
            val num = num.text.toString().toFloatOrNull()
            if (num != null && num > 0){
                val result = convert(num, tipo)
                numConver.text = result
            } else{
                numConver.text = "INVALID NUMBER"
            }
        }

    }

    /* la funcion conver donde recibe los parametros de num y tipo, posterior
       devuelve un String.
     */
    fun convert(num: Float, tipo: String ): String{
        //usamos el when para cada caso del conversor dependiendo del String del parametro tipo
        return when (tipo){
            "distance" -> "${num * 0.62137119} miles"
            "weight" -> "${num * 2.20462262} lb"
            "temperature" -> "${num * 33.8} F"
            "volume" -> "${num * 33.8140227} Oz"
            else -> "ERROR DURING THE CONVERTION"
        }
    }
}