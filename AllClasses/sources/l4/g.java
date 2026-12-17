package L4;

import com.mapbox.maps.CameraAnimationHint;
import com.mapbox.maps.MapOptions;
import com.mapbox.maps.Size;

/* loaded from: classes.dex */
public interface g {
    MapOptions getMapOptions();

    Size getSize();

    void setCameraAnimationHint(CameraAnimationHint r12);

    void setGestureInProgress(boolean r12);

    void setUserAnimationInProgress(boolean r12);
}
