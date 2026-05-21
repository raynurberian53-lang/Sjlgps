private val pergerakanRunnable = object : Runnable {
    override fun run() {
        if (isRunning) {
            currentLat += 0.0001
            currentLng += 0.0001
            
            // Perbarui visual di peta
            val posisiBaru = LatLng(currentLat, currentLng)
            marker?.position = posisiBaru
            
            // PENTING: Perbarui lokasi di sistem Android
            setMockLocation(currentLat, currentLng)

            handler.postDelayed(this, 1000)
        }
    }
}
