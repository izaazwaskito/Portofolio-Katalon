package report

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ResponseObject
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import java.io.File

public class ReportCLI {

    // Global Instance untuk diakses oleh Page Class tanpa passing parameter
    public static ReportCLI INSTANCE = null
    
    private Map reportData = [:]

    // =========================================================================
    // INITIALIZATION & STRUCTURES
    // =========================================================================

    @Keyword
    def initReport(String tcId, String projectName, String docType) {
        reportData = [
            tcId       : tcId,
            projectName: projectName,
            docType    : docType,
            preparedBy : "Izaaz Warkito",
            prepDate   : new Date().format("dd-MM-yyyy HH:mm:ss"),
            status     : "Passed", // Default status awal global
            steps      : []
        ]
        
        // Daftarkan class ini ke RAM Static sewaktu di-initiate di Test Case
        INSTANCE = this
        println("✅ ReportCLI Berhasil Di-inisialisasi ke Memory Static.")
    }

    @Keyword
    def addSection(String sectionName) {
        int nextNum = reportData.steps.count { it.level == 1 } + 1
        reportData.steps.add([
            level : 1, 
            number: String.valueOf(nextNum), 
            name  : sectionName
        ])
        println("📝 Section Ditambahkan: [${nextNum}] ${sectionName}")
    }

    // =========================================================================
    // AUTOMATED STEP TRACKERS (UI & API)
    // =========================================================================

    /**
     * Otomatis ambil screenshot lewat WebUI Katalon dan catat ke JSON.
     */
    @Keyword
    def addStepUI(String stepName, String status, String notes) {
        // Pembuatan nama file gambar unik agar tidak saling tumpang tindih
        String timestamp = new Date().format("yyyyMMdd_HHmmssSSS")
        String relativePath = "Reports/Screenshots/Screenshot_${timestamp}.png"
        String fullPath = "${RunConfiguration.getProjectDir()}/${relativePath}"
        
        // Eksekusi screenshot bawaan Katalon
        try {
            WebUI.takeScreenshot(fullPath)
            println("📸 Screenshot Berhasil Disimpan: ${relativePath}")
        } catch (Exception e) {
            println("⚠️ Gagal mengambil screenshot: " + e.getMessage())
        }

        // Lempar ke pemroses data internal
        injectStep(stepName, status, notes, [imagePath: relativePath])
    }

    /**
     * Otomatis membaca objek response API dari Katalon, tentukan status HTTP, dan bongkar JSON.
     */
    @Keyword
    def addStepAPI(String stepName, ResponseObject response, String notes = "") {
        String status = "Passed"
        def jsonBody = [:]
        
        // Validasi HTTP status code secara otomatis (200 & 201 dianggap lulus)
        int statusCode = response.getStatusCode()
        if (statusCode != 200 && statusCode != 201) {
            status = "Failed"
        }

        // Bongkar response body data string menjadi objek Map JSON asli
        try {
            String bodyText = response.getResponseBodyContent()
            if (bodyText && !bodyText.trim().isEmpty()) {
                jsonBody = new JsonSlurper().parseText(bodyText)
            }
        } catch (Exception e) {
            jsonBody = [error: "Gagal memproses parsing data JSON: " + e.getMessage()]
        }

        String finalNotes = "[HTTP ${statusCode}] ${notes}".trim()

        // Lempar ke pemroses data internal
        injectStep(stepName, status, finalNotes, [json: jsonBody])
    }

    // =========================================================================
    // INTERNAL UTILITY ENGINE
    // =========================================================================

    private void injectStep(String stepName, String status, String notes, Map extraData) {
        def sections = reportData.steps.findAll { it.level == 1 }
        if (sections.isEmpty()) {
            System.err.println("❌ Gagal simpan step! Anda harus membuat 'addSection' terlebih dahulu.")
            return
        }

        String parentNum = sections.last().number
        int childCount = reportData.steps.count { it.level == 2 && it.number.startsWith("${parentNum}.") }

        // Jika ada minimal satu step yang Failed, maka status global report ikut Failed
        if (status.equalsIgnoreCase("Failed")) {
            reportData.status = "Failed"
        }

        // Mapping skema data level 2 sesuai standarisasi JSON CLI kamu
        def stepMap = [
            level  : 2,
            number : "${parentNum}.${childCount + 1}",
            name   : stepName,
            status : status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase(), // Format 'Passed' / 'Failed'
            notes  : notes
        ]

        // Masukkan data opsional jika ada
        if (extraData.containsKey("imagePath")) stepMap.put("imagePath", extraData.imagePath)
        if (extraData.containsKey("json"))      stepMap.put("json", extraData.json)

        reportData.steps.add(stepMap)
        println("🔹 Step Tercatat: [${stepMap.number}] -> Status: ${stepMap.status}")
    }

    // =========================================================================
    // EXECUTE GENERATOR PDF CLI
    // =========================================================================

    @Keyword
	
	def generatePDF() {
		String projectDir = RunConfiguration.getProjectDir()
		String jsonPath = "${projectDir}/temp_report.json"
		
		// 💡 OTOMATISASI NAMA FILE: Ambil nama TC ID + Timestamp eksekusi
		String tcIdClean = reportData.tcId ? reportData.tcId : "REPORT"
		String timestamp = new Date().format("yyyyMMdd_HHmmss")
		String outputPdfPath = "${projectDir}/Reports/${tcIdClean}_${timestamp}.pdf"
		
		// Menulis data ke JSON sementara
		new File(jsonPath).write(JsonOutput.toJson(reportData))

		// Sambungkan ke executable cli.exe
		String exePath = "${projectDir}/Tools/cli.exe"
		String command = "cmd.exe /c \"\"${exePath}\" \"${jsonPath}\" \"${outputPdfPath}\"\""

		println("🚀 Menjalankan Generator Engine PDF via CLI...")
		Process process = Runtime.getRuntime().exec(command)
		process.waitFor()

		if (process.exitValue() == 0) {
			println("✅ [SUCCESS] PDF Berhasil Dibuat di folder Reports: ${outputPdfPath}")
			new File(jsonPath).delete() // Bersihkan temp file
		} else {
			String errorMessage = process.getErrorStream().getText()
			System.err.println("❌ [ERROR] Generator CLI Gagal Memproses PDF: ${errorMessage}")
		}
	}
}