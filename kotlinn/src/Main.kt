import java.awt.BorderLayout
import java.awt.EventQueue
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import javax.swing.JButton
import javax.swing.JFrame
import javax.swing.JPanel

fun main() {
    EventQueue.invokeLater {
        crearUI()
    }
}

// ---------------------
// FUNCIONES DE LOG
// ---------------------
fun registrarMovimiento(texto: String) {
    val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Date())
    val linea = "$fecha - $texto\n"

    val basePath = "C:\\Users\\vital\\IdeaProjects\\kotlinn\\casa"
    val logFile = File(basePath, "movimientos.log")

    if (!logFile.parentFile.exists()) logFile.parentFile.mkdirs()
    logFile.appendText(linea)
}

// ---------------------
// INTERFAZ
// ---------------------
fun crearUI() {
    val frame = JFrame("Generador de PDF")
    frame.setSize(300, 150)
    frame.layout = BorderLayout()
    frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE

    val panel = JPanel()
    val boton = JButton("Generar PDF")

    boton.addActionListener {
        registrarMovimiento("Botón 'Generar PDF' presionado")
        generarPDF()
        registrarMovimiento("PDF generado")
        abrirPDF()
        registrarMovimiento("PDF abierto")
        abrirGoogle()
        registrarMovimiento("Google abierto")
    }

    panel.add(boton)
    frame.add(panel, BorderLayout.CENTER)
    frame.isVisible = true
}

// ---------------------
// FUNCIONES PDF
// ---------------------
fun generarPDF() {
    val basePath = "C:\\Users\\vital\\IdeaProjects\\kotlinn\\casa"
    val baseDir = File(basePath)
    if (!baseDir.exists()) baseDir.mkdirs()

    val pdfFile = File(baseDir, "casa.pdf")
    val out = FileOutputStream(pdfFile)

    try {
        val pdf = StringBuilder()

        pdf.append("%PDF-1.4\n")

        val content = """
            0.2 0.2 0.2 rg
            100 100 200 150 re
            f

            0.2 0.2 0.2 rg
            100 250 m
            200 330 l
            300 250 l
            h
            f

            0 0 0 rg
            185 100 30 60 re
            f

            0 0 0 rg
            120 200 40 40 re
            f
        """.trimIndent()

        val contentBytes = content.toByteArray()
        val length = contentBytes.size

        pdf.append("1 0 obj\n")
        pdf.append("<< /Length $length >>\n")
        pdf.append("stream\n")
        pdf.append(content)
        pdf.append("\nendstream\n")
        pdf.append("endobj\n")

        pdf.append("2 0 obj\n")
        pdf.append("<< /Type /Page /Parent 3 0 R /Contents 1 0 R >>\n")
        pdf.append("endobj\n")

        pdf.append("3 0 obj\n")
        pdf.append("<< /Type /Pages /Kids [2 0 R] /Count 1 /MediaBox [0 0 400 400] >>\n")
        pdf.append("endobj\n")

        pdf.append("4 0 obj\n")
        pdf.append("<< /Type /Catalog /Pages 3 0 R >>\n")
        pdf.append("endobj\n")

        val xrefStart = pdf.length
        pdf.append("xref\n")
        pdf.append("0 5\n")
        pdf.append("0000000000 65535 f \n")

        fun offsetOf(s: String) =
            pdf.indexOf(s).toString().padStart(10, '0') + " 00000 n \n"

        pdf.append(offsetOf("1 0 obj"))
        pdf.append(offsetOf("2 0 obj"))
        pdf.append(offsetOf("3 0 obj"))
        pdf.append(offsetOf("4 0 obj"))

        pdf.append("trailer\n")
        pdf.append("<< /Size 5 /Root 4 0 R >>\n")
        pdf.append("startxref\n")
        pdf.append("$xrefStart\n")
        pdf.append("%%EOF")

        out.write(pdf.toString().toByteArray())

    } finally {
        out.close()
    }

    println("PDF generado en: ${pdfFile.absolutePath}")
}

// ---------------------
// FUNCIONES ABRIR
// ---------------------
fun abrirPDF() {
    val pdfFile = "C:\\Users\\vital\\IdeaProjects\\kotlinn\\casa\\casa.pdf"
    Runtime.getRuntime().exec(arrayOf("cmd", "/c", "start", pdfFile))
}

fun abrirGoogle() {
    val url = "https://www.google.com"
    Runtime.getRuntime().exec(arrayOf("cmd", "/c", "start", url))
}
