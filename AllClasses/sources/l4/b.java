package L4;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.QueryRenderedFeaturesCallback;
import com.mapbox.maps.QuerySourceFeaturesCallback;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.SourceQueryOptions;

/* loaded from: classes.dex */
public interface b {
    Cancelable queryRenderedFeatures(RenderedQueryGeometry r12, RenderedQueryOptions r22, QueryRenderedFeaturesCallback r32);

    Cancelable querySourceFeatures(String r12, SourceQueryOptions r22, QuerySourceFeaturesCallback r32);
}
