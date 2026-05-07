import java.io.File
import java.io.FileOutputStream

fun main() {
    val file = File("casa.pdf")
    val out = FileOutputStream(file)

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
        pdf.append("startxref\n")K
        pdf.append("$xrefStart\n")
        pdf.append("%%EOF")

        out.write(pdf.toString().toByteArray())
        println("PDF creado: ${file.absolutePath}")

    } finally {
        out.close()   // cerramos manualmente
    }
}
