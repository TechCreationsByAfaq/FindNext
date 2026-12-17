package com.mapbox.maps;

import android.graphics.Canvas;
import com.mapbox.geojson.Point;
import java.util.List;

/* loaded from: classes.dex */
public abstract class SnapshotOverlay {
    public SnapshotOverlay() {
    }

    public abstract Point coordinate(ScreenCoordinate r12);

    public abstract List<String> getAttributions();

    public abstract Canvas getCanvas();

    public abstract ScreenCoordinate screenCoordinate(Point r12);
}
