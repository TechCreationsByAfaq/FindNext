
@Composable
private fun PinnedMap(token: String, pins: Map<Point, Profile>, camera: CameraOptions) {
    val density = androidx.compose.ui.platform.LocalDensity.current
    val pad = with(density) { 54.dp.toPx().toDouble() }
    val points = pins.keys.toList()
    var projected by remember(points) { mutableStateOf(emptyList<com.mapbox.maps.ScreenCoordinate>()) }
    Box(Modifier.fillMaxSize()) {
        key(token, points) {
            AndroidView(modifier = Modifier.matchParentSize(), factory = { context ->
                MapboxOptions.accessToken = token
                val theme = ContextThemeWrapper(context, androidx.appcompat.R.style.Theme_AppCompat_Light_NoActionBar)
                MapView(theme).apply {
                    gestures.updateSettings {
                        scrollEnabled = false
                        pinchToZoomEnabled = false
                        rotateEnabled = false
                        pitchEnabled = false
                        doubleTapToZoomInEnabled = false
                        doubleTouchToZoomOutEnabled = false
                        quickZoomEnabled = false
                    }
                    fun centerPins() {
                        if (width == 0 || height == 0) return
                        val frame = if (points.size == 1) camera else mapboxMap.cameraForCoordinates(
                            points, com.mapbox.maps.EdgeInsets(pad, pad, pad, pad), 0.0, 0.0)
                        mapboxMap.setCamera(frame)
                        projected = points.map { mapboxMap.pixelForCoordinate(it) }
                    }
                    addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> centerPins() }
                    mapboxMap.loadStyle(Style.MAPBOX_STREETS) { centerPins() }
                }
            })
        }
        projected.forEachIndexed { index, pixel ->
            val x = with(density) { pixel.x.toFloat().toDp() } - 50.dp
            val y = with(density) { pixel.y.toFloat().toDp() } - 46.dp
            DashboardPin(pins.getValue(points[index]), Modifier.absoluteOffset(x, y))
        }
    }
}

@Composable
internal fun ReportMap(token: String?, report: FamilyLocation, name: String, height: Int) {
    Box(Modifier.fillMaxWidth().height(height.dp).then(Modifier.previewClip())) {
        StreetGrid(Modifier.matchParentSize())
        if (token != null) PinnedMap(token, mapOf(report.point to Profile(name, "", 0, null)),
            CameraOptions.Builder().center(report.point).zoom(14.0).build())
        else Caption("Map unavailable", Modifier.align(Alignment.Center))
        SharingBadge(true)
    }
}
