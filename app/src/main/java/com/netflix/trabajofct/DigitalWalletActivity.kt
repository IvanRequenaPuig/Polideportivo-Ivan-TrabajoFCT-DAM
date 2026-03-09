package com.netflix.trabajofct

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class DigitalWalletActivity : AppCompatActivity() {

    private lateinit var containerWallet: LinearLayout
    private lateinit var buttonAddToWallet: MaterialButton
    private lateinit var buttonClearWallet: MaterialButton

    private var paymentCards: MutableList<PaymentCard> = mutableListOf()
    private var documentPasses: MutableList<DocumentPass> = mutableListOf()
    private var currentDialog: AlertDialog? = null

    private val REQUEST_PICK_FRONT = 1001
    private val REQUEST_PICK_BACK  = 1002

    private var tempFrontUri: Uri? = null
    private var tempBackUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_digital_wallet)

        // 1) Encuentra vistas
        containerWallet    = findViewById(R.id.containerWallet)
        buttonAddToWallet  = findViewById(R.id.buttonAddToWallet)
        buttonClearWallet  = findViewById(R.id.buttonClearWallet)
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener { onBackPressed() }

        // 2) Carga listas desde SharedPreferences
        paymentCards    = SharedPrefManager.loadPaymentCards(this)
        documentPasses  = SharedPrefManager.loadDocumentPasses(this)

        // 3) Mostrar contenido guardado
        refreshWalletView()

        // 4) “Añadir a Wallet”
        buttonAddToWallet.setOnClickListener {
            showWalletOptionsDialog()
        }

        // 5) “Eliminar Wallet” borra todas las entradas guardadas
        buttonClearWallet.setOnClickListener {
            if (paymentCards.isEmpty() && documentPasses.isEmpty()) {
                Toast.makeText(this, "No hay nada que eliminar", Toast.LENGTH_SHORT).show()
            } else {
                paymentCards.clear()
                documentPasses.clear()
                SharedPrefManager.savePaymentCards(this, paymentCards)
                SharedPrefManager.saveDocumentPasses(this, documentPasses)
                refreshWalletView()
                Toast.makeText(this, "Wallet eliminada", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun refreshWalletView() {
        containerWallet.removeAllViews()
        val inflater = LayoutInflater.from(this)

        // ————————— Sección “Mis Tarjetas” —————————
        if (paymentCards.isNotEmpty()) {
            val tvSection = TextView(this).apply {
                text     = "Mis Tarjetas"
                textSize = 20f
                setPadding(0, 16, 0, 8)
            }
            containerWallet.addView(tvSection)

            paymentCards.forEach { card ->
                // Inflamos layout item
                val viewCard = inflater.inflate(R.layout.item_wallet_card, containerWallet, false) as LinearLayout

                // Determinamos recursos drawable frontal/trasero según tipo
                val frontRes = if (card.cardType == "VISA")
                    R.drawable.vistadelante else R.drawable.mastercardelante
                val backRes = if (card.cardType == "VISA")
                    R.drawable.vistadetras else R.drawable.mastercarddetras

                // ImageView frontal
                val ivFront = ImageView(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        (resources.displayMetrics.density * 160).toInt() // ≈160dp
                    )
                    adjustViewBounds = true
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    setImageResource(frontRes)
                }
                // ImageView trasero
                val ivBack = ImageView(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        (resources.displayMetrics.density * 160).toInt()
                    )
                    adjustViewBounds = true
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    setImageResource(backRes)
                    visibility = View.GONE
                }
                // Contenedor para animar “voltear”
                val frame = FrameLayout(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        (resources.displayMetrics.density * 160).toInt()
                    )
                    addView(ivFront)
                    addView(ivBack)
                }
                frame.setOnClickListener {
                    val fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
                    val fadeIn  = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
                    if (ivFront.visibility == View.VISIBLE) {
                        ivFront.startAnimation(fadeOut)
                        ivFront.visibility = View.GONE
                        ivBack.visibility  = View.VISIBLE
                        ivBack.startAnimation(fadeIn)
                    } else {
                        ivBack.startAnimation(fadeOut)
                        ivBack.visibility  = View.GONE
                        ivFront.visibility = View.VISIBLE
                        ivFront.startAnimation(fadeIn)
                    }
                }

                // Icono pequeño en la esquina
                val ivSmallIcon = viewCard.findViewById<ImageView>(R.id.ivSmallIcon).apply {
                    val iconRes = if (card.cardType == "VISA") R.drawable.iconovisa else R.drawable.iconomastercard
                    setImageResource(iconRes)
                    visibility = View.VISIBLE
                }
                // Texto de número enmascarado
                val tvNumber = viewCard.findViewById<TextView>(R.id.txtNumber).apply {
                    text = maskCardNumber(card.cardNumber)
                    textSize = 16f
                    setTextColor(resources.getColor(android.R.color.white, null))
                    visibility = View.VISIBLE
                }
                // Texto de caducidad
                val tvExpiry = viewCard.findViewById<TextView>(R.id.txtExpiry).apply {
                    text = String.format("%02d/%02d", card.expiryMonth, card.expiryYear)
                    textSize = 14f
                    setTextColor(resources.getColor(android.R.color.white, null))
                    visibility = View.VISIBLE
                    setPadding(0, 4, 0, 0)
                }

                // Reconstruimos el item completo
                viewCard.removeAllViews()
                viewCard.orientation = LinearLayout.VERTICAL
                viewCard.apply {
                    setBackgroundResource(R.drawable.card_background)
                    addView(ivSmallIcon)
                    addView(frame)
                    addView(tvNumber)
                    addView(tvExpiry)
                    setPadding(16, 16, 16, 16)
                }

                containerWallet.addView(viewCard)
            }
        }

        // ———————— Sección “Carnets” ————————
        if (documentPasses.isNotEmpty()) {
            val tvSection = TextView(this).apply {
                text     = "Carnets"
                textSize = 20f
                setPadding(0, 24, 0, 8)
            }
            containerWallet.addView(tvSection)

            documentPasses.forEach { doc ->
                val viewDoc = inflater.inflate(R.layout.item_wallet_card, containerWallet, false) as LinearLayout

                // Título del carnet
                val tvTitle = viewDoc.findViewById<TextView>(R.id.txtNumber).apply {
                    text     = doc.title
                    textSize = 18f
                    setTextColor(resources.getColor(android.R.color.black, null))
                    setPadding(0, 0, 0, 8)
                    visibility = View.VISIBLE
                }

                // FrameLayout con cara frontal/trasera del carnet
                val frame = FrameLayout(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        (resources.displayMetrics.density * 160).toInt()
                    )
                }
                val ivFront = ImageView(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                    )
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    adjustViewBounds = true
                    Glide.with(this@DigitalWalletActivity)
                        .load(Uri.parse(doc.frontImageUri))
                        .into(this)
                }
                val ivBack = ImageView(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                    )
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    adjustViewBounds = true
                    visibility = View.GONE
                    Glide.with(this@DigitalWalletActivity)
                        .load(Uri.parse(doc.backImageUri))
                        .into(this)
                }
                frame.apply {
                    addView(ivFront)
                    addView(ivBack)
                }
                frame.setOnClickListener {
                    val fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
                    val fadeIn  = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
                    if (ivFront.visibility == View.VISIBLE) {
                        ivFront.startAnimation(fadeOut)
                        ivFront.visibility = View.GONE
                        ivBack.visibility  = View.VISIBLE
                        ivBack.startAnimation(fadeIn)
                    } else {
                        ivBack.startAnimation(fadeOut)
                        ivBack.visibility  = View.GONE
                        ivFront.visibility = View.VISIBLE
                        ivFront.startAnimation(fadeIn)
                    }
                }

                // Eliminamos icono y fecha en este caso
                viewDoc.findViewById<ImageView?>(R.id.ivSmallIcon)?.visibility = View.GONE
                viewDoc.findViewById<TextView?>(R.id.txtExpiry)?.visibility = View.GONE

                // Reconstruimos item
                viewDoc.removeAllViews()
                viewDoc.orientation = LinearLayout.VERTICAL
                viewDoc.apply {
                    addView(tvTitle)
                    addView(frame)
                    setPadding(16, 16, 16, 16)
                }
                containerWallet.addView(viewDoc)
            }
        }

        // Si está vacío, mostrar mensaje
        if (paymentCards.isEmpty() && documentPasses.isEmpty()) {
            val tvEmpty = TextView(this).apply {
                text     = "Tu Wallet está vacío.\nPulsa “Añadir a Wallet” para empezar."
                textSize = 16f
                setPadding(0, 32, 0, 32)
                gravity  = Gravity.CENTER_HORIZONTAL
            }
            containerWallet.addView(tvEmpty)
        }
    }

    private fun maskCardNumber(fullNumber: String): String {
        return if (fullNumber.length >= 4) {
            val last4 = fullNumber.takeLast(4)
            "•••• •••• •••• $last4"
        } else {
            fullNumber
        }
    }

    private fun showWalletOptionsDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_wallet_options, null)
        val builder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(true)
        val dialog = builder.create()
        currentDialog = dialog

        // 1) Tarjeta de pago
        dialogView.findViewById<LinearLayout>(R.id.optionPaymentCard)
            .setOnClickListener {
                dialog.dismiss()
                showAddCardDialog()
            }
        // 2) Carnet de conducir
        dialogView.findViewById<LinearLayout>(R.id.optionTransportCard)
            .setOnClickListener {
                dialog.dismiss()
                showAddCarnetDialog()
            }
        // 3) Tarjeta de fidelización (solo toast)
        dialogView.findViewById<LinearLayout>(R.id.optionLoyaltyCard)
            .setOnClickListener {
                Toast.makeText(this, "Funcionalidad no implementada", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
        // 4) Tarjeta regalo
        dialogView.findViewById<LinearLayout>(R.id.optionGiftCard)
            .setOnClickListener {
                dialog.dismiss()
                showAddDocumentDialog("Tarjeta regalo")
            }
        // 5) Foto (solo decorativo)
        dialogView.findViewById<LinearLayout>(R.id.optionPhoto)
            .setOnClickListener {
                Toast.makeText(this, "Funcionalidad decorativa", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }

        dialog.show()
    }

    // Dialog para añadir una tarjeta de pago
    private fun showAddCardDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_card, null)
        val builder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
        val dialog = builder.create()
        currentDialog = dialog

        val etCardNumber = dialogView.findViewById<TextInputEditText>(R.id.etCardNumber)
        val etExpiry     = dialogView.findViewById<TextInputEditText>(R.id.etExpiry)
        val etCvv        = dialogView.findViewById<TextInputEditText>(R.id.etCvv)
        val btnSave      = dialogView.findViewById<MaterialButton>(R.id.btnSaveCard)
        val btnCancel    = dialogView.findViewById<MaterialButton>(R.id.btnCancelCard)

        // Formato automático: cada 4 dígitos añade espacio
        etCardNumber.addTextChangedListener(object : TextWatcher {
            private var isUpdating = false
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (isUpdating) return
                val raw = s.toString().replace(" ", "")
                val builderText = StringBuilder()
                raw.forEachIndexed { index, c ->
                    if (index > 0 && index % 4 == 0) {
                        builderText.append(' ')
                    }
                    builderText.append(c)
                }
                isUpdating = true
                etCardNumber.setText(builderText.toString())
                etCardNumber.setSelection(builderText.length)
                isUpdating = false
            }
        })

        // Formato automático “MM/AA”
        etExpiry.addTextChangedListener(object : TextWatcher {
            private var isUpdating = false
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (isUpdating) return
                val str = s.toString().replace("/", "").trim()
                if (str.length >= 2) {
                    isUpdating = true
                    val mes  = str.substring(0, 2)
                    val anio = if (str.length >= 4) str.substring(2, 4) else ""
                    val formatted = if (anio.isNotEmpty()) "$mes/$anio" else "$mes"
                    etExpiry.setText(formatted)
                    etExpiry.setSelection(formatted.length)
                    isUpdating = false
                }
            }
        })

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnSave.setOnClickListener {
            val numConEspacios = etCardNumber.text.toString()
            val num = numConEspacios.replace(" ", "").trim()
            val exp = etExpiry.text.toString().trim()
            val cvv = etCvv.text.toString().trim()

            if (num.length < 13 || num.length > 19) {
                etCardNumber.error = "Número inválido"
                return@setOnClickListener
            }
            if (!exp.matches(Regex("\\d{2}/\\d{2}"))) {
                etExpiry.error = "Formato MM/AA"
                return@setOnClickListener
            }
            if (cvv.length != 3) {
                etCvv.error = "CVV inválido"
                return@setOnClickListener
            }

            val cardType = when {
                num.startsWith("4") -> "VISA"
                num.startsWith("5") -> "MASTERCARD"
                else                -> "DESCONOCIDA"
            }
            val partes = exp.split("/")
            val month = partes[0].toIntOrNull() ?: 0
            val year  = partes[1].toIntOrNull() ?: 0

            val newCard = PaymentCard(num, month, year, cvv, cardType)
            paymentCards.add(newCard)
            SharedPrefManager.savePaymentCards(this, paymentCards)
            dialog.dismiss()
            refreshWalletView()
        }

        dialog.show()
    }

    // Dialog para añadir un carnet con nombre personalizado
    private fun showAddCarnetDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_document, null)
        val builder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
        val dialog = builder.create()
        currentDialog = dialog

        val etDocName    = dialogView.findViewById<TextInputEditText>(R.id.etDocName)
        val btnPickFront = dialogView.findViewById<MaterialButton>(R.id.btnPickFront)
        val btnPickBack  = dialogView.findViewById<MaterialButton>(R.id.btnPickBack)
        val imgFront     = dialogView.findViewById<ImageView>(R.id.imgFrontPreview)
        val imgBack      = dialogView.findViewById<ImageView>(R.id.imgBackPreview)
        val btnSaveDoc   = dialogView.findViewById<MaterialButton>(R.id.btnSaveDoc)
        val btnCancelDoc = dialogView.findViewById<MaterialButton>(R.id.btnCancelDoc)

        btnSaveDoc.isEnabled = false
        var hasName = false

        etDocName.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                hasName = !s.isNullOrBlank()
                btnSaveDoc.isEnabled = hasName && tempFrontUri != null && tempBackUri != null
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Elegir foto frontal desde cualquier proveedor
        btnPickFront.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, REQUEST_PICK_FRONT)
        }
        // Elegir foto trasera
        btnPickBack.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, REQUEST_PICK_BACK)
        }

        btnSaveDoc.setOnClickListener {
            val enteredName = etDocName.text.toString().trim().ifEmpty { "Carnet" }
            if (tempFrontUri != null && tempBackUri != null) {
                val newDoc = DocumentPass(
                    title         = enteredName,
                    frontImageUri = tempFrontUri.toString(),
                    backImageUri  = tempBackUri.toString()
                )
                documentPasses.add(newDoc)
                SharedPrefManager.saveDocumentPasses(this, documentPasses)
                dialog.dismiss()
                refreshWalletView()
                tempFrontUri = null
                tempBackUri  = null
            }
        }

        btnCancelDoc.setOnClickListener {
            dialog.dismiss()
            tempFrontUri = null
            tempBackUri  = null
        }

        dialog.show()
    }

    // Dialog genérico para “añadir documento” (gidtarjeta regalo, etc.)
    private fun showAddDocumentDialog(title: String) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_document, null)
        val builder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
        val dialog = builder.create()
        currentDialog = dialog

        val etDocName    = dialogView.findViewById<TextInputEditText>(R.id.etDocName)
        val btnPickFront = dialogView.findViewById<MaterialButton>(R.id.btnPickFront)
        val btnPickBack  = dialogView.findViewById<MaterialButton>(R.id.btnPickBack)
        val imgFront     = dialogView.findViewById<ImageView>(R.id.imgFrontPreview)
        val imgBack      = dialogView.findViewById<ImageView>(R.id.imgBackPreview)
        val btnSaveDoc   = dialogView.findViewById<MaterialButton>(R.id.btnSaveDoc)
        val btnCancelDoc = dialogView.findViewById<MaterialButton>(R.id.btnCancelDoc)

        btnSaveDoc.isEnabled = false
        var hasName = false

        etDocName.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                hasName = !s.isNullOrBlank()
                btnSaveDoc.isEnabled = hasName && tempFrontUri != null && tempBackUri != null
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        btnPickFront.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, REQUEST_PICK_FRONT)
        }
        btnPickBack.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, REQUEST_PICK_BACK)
        }

        btnSaveDoc.setOnClickListener {
            val enteredName = etDocName.text.toString().trim().ifEmpty { "Documento" }
            if (tempFrontUri != null && tempBackUri != null) {
                val newDoc = DocumentPass(
                    title         = enteredName,
                    frontImageUri = tempFrontUri.toString(),
                    backImageUri  = tempBackUri.toString()
                )
                documentPasses.add(newDoc)
                SharedPrefManager.saveDocumentPasses(this, documentPasses)
                dialog.dismiss()
                refreshWalletView()
                tempFrontUri = null
                tempBackUri  = null
            }
        }

        btnCancelDoc.setOnClickListener {
            dialog.dismiss()
            tempFrontUri = null
            tempBackUri  = null
        }

        dialog.show()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK && data != null) {
            val selectedUri: Uri? = data.data
            if (requestCode == REQUEST_PICK_FRONT) {
                tempFrontUri = selectedUri
                val imgFront = currentDialog?.findViewById<ImageView>(R.id.imgFrontPreview)
                imgFront?.visibility = View.VISIBLE
                Glide.with(this).load(tempFrontUri).into(imgFront!!)
            } else if (requestCode == REQUEST_PICK_BACK) {
                tempBackUri = selectedUri
                val imgBack = currentDialog?.findViewById<ImageView>(R.id.imgBackPreview)
                imgBack?.visibility = View.VISIBLE
                Glide.with(this).load(tempBackUri).into(imgBack!!)
            }
            val btnSaveDoc = currentDialog?.findViewById<MaterialButton>(R.id.btnSaveDoc)
            if (tempFrontUri != null && tempBackUri != null) {
                btnSaveDoc?.isEnabled = true
            }
        }
    }
}
