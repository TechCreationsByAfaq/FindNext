package com.mapbox.maps.viewannotation;

import android.view.View;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.ViewAnnotationAnchorConfig;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public interface OnViewAnnotationUpdatedListener {

    public static final class DefaultImpls {
        public static void onViewAnnotationAnchorCoordinateUpdated(OnViewAnnotationUpdatedListener r02, View r12, Point r22) {
            l.g(r12, "view");
            l.g(r22, "anchorCoordinate");
        }

        public static void onViewAnnotationAnchorUpdated(OnViewAnnotationUpdatedListener r02, View r12, ViewAnnotationAnchorConfig r22) {
            l.g(r12, "view");
            l.g(r22, "anchor");
        }

        public static void onViewAnnotationPositionUpdated(OnViewAnnotationUpdatedListener r02, View r12, ScreenCoordinate r22, double r32, double r52) {
            l.g(r12, "view");
            l.g(r22, "leftTopCoordinate");
        }

        public static void onViewAnnotationVisibilityUpdated(OnViewAnnotationUpdatedListener r02, View r12, boolean r22) {
            l.g(r12, "view");
        }
    }

    void onViewAnnotationAnchorCoordinateUpdated(View r12, Point r22);

    void onViewAnnotationAnchorUpdated(View r12, ViewAnnotationAnchorConfig r22);

    void onViewAnnotationPositionUpdated(View r12, ScreenCoordinate r22, double r32, double r52);

    void onViewAnnotationVisibilityUpdated(View r12, boolean r22);
}
