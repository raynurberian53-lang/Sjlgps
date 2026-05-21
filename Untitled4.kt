// Tambahkan import ini di bagian atas file MainActivity.kt
import android.location.Location
import android.os.SystemClock
import com.google.android.gms.location.LocationServices

// ... di dalam kelas MainActivity ...

private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

private fun setMockLocation(lat: Double, lng: Double) {
    try {
        // 1. Membuat objek lokasi palsu
        val mockLocation = Location("gps").apply {
            latitude = lat
            longitude = lng
            accuracy = 1.0f // Tingkat akurasi (semakin kecil semakin akurat)
            altitude = 0.0
            time = System.currentTimeMillis()
            elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos()
        }

        // 2. Mengirim ke sistem (Membutuhkan akses sebagai Mock Location App)
        fusedLocationClient.setMockMode(true)
        fusedLocationClient.setMockLocation(mockLocation)
    } catch (e: Exception) {
        // Jika gagal, pastikan aplikasi terpilih sebagai Mock Location App di Setting HP
        e.printStackTrace()
    }
}
