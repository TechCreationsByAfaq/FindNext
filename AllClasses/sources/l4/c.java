package L4;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.PlatformEventInfo;

/* loaded from: classes.dex */
public interface c {
    Cancelable addInteraction(MapInteraction r12);

    void dispatch(PlatformEventInfo r12);
}
