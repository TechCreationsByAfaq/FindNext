package com.mapbox.maps.viewannotation;

import android.view.View;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.mapbox.maps.AnnotatedLayerFeature;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ViewAnnotationOptions;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface ViewAnnotationManager {
    public static final Companion Companion = null;
    public static final ViewAnnotationUpdateMode DEFAULT_UPDATE_MODE = null;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        static {
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ CameraOptions cameraForAnnotations$default(ViewAnnotationManager r12, List r22, EdgeInsets r32, Double r42, Double r52, int r6, Object r7) {
            if (r7 != null) goto L15;
            if ((r6 & 2) == 0) goto L7;
            r32 = null;
        L7:
            if ((r6 & 4) == 0) goto L10;
            r42 = null;
        L10:
            if ((r6 & 8) == 0) goto L13;
            r52 = null;
        L13:
            return r12.cameraForAnnotations(r22, r32, r42, r52);
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForAnnotations");
        }

        public static /* synthetic */ void getViewAnnotationAvoidLayers$annotations() {
        }

        public static /* synthetic */ void cameraForAnnotations$default(ViewAnnotationManager r7, List r8, EdgeInsets r9, Double r10, Double r11, B5.c r12, int r13, Object r14) {
            if (r14 != null) goto L18;
            if ((r13 & 2) == 0) goto L6;
            EdgeInsets r32 = null;
        L8:
            if ((r13 & 4) == 0) goto L10;
            Double r42 = null;
        L12:
            if ((r13 & 8) == 0) goto L14;
            Double r52 = null;
        L15:
            r7.cameraForAnnotations(r8, r32, r42, r52, r12);
            return;
        L14:
            r52 = r11;
            goto L15
        L10:
            r42 = r10;
            goto L12
        L6:
            r32 = r9;
            goto L8
        L18:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForAnnotations");
        }
    }

    static {
        Companion = Companion.$$INSTANCE;
        DEFAULT_UPDATE_MODE = ViewAnnotationUpdateMode.MAP_SYNCHRONIZED;
    }

    void addOnViewAnnotationUpdatedListener(OnViewAnnotationUpdatedListener r12);

    View addViewAnnotation(int r12, ViewAnnotationOptions r22);

    void addViewAnnotation(int r12, ViewAnnotationOptions r22, AsyncLayoutInflater r32, B5.c r42);

    void addViewAnnotation(View r12, ViewAnnotationOptions r22);

    CameraOptions cameraForAnnotations(List<? extends View> r12, EdgeInsets r22, Double r32, Double r42);

    void cameraForAnnotations(List<? extends View> r12, EdgeInsets r22, Double r32, Double r42, B5.c r52);

    Map<View, ViewAnnotationOptions> getAnnotations();

    View getViewAnnotation(AnnotatedLayerFeature r12);

    HashSet<String> getViewAnnotationAvoidLayers();

    ViewAnnotationOptions getViewAnnotationOptions(View r12);

    ViewAnnotationOptions getViewAnnotationOptions(AnnotatedLayerFeature r12);

    ViewAnnotationUpdateMode getViewAnnotationUpdateMode();

    void removeAllViewAnnotations();

    void removeOnViewAnnotationUpdatedListener(OnViewAnnotationUpdatedListener r12);

    boolean removeViewAnnotation(View r12);

    void setViewAnnotationAvoidLayers(HashSet<String> r12);

    void setViewAnnotationUpdateMode(ViewAnnotationUpdateMode r12);

    boolean updateViewAnnotation(View r12, ViewAnnotationOptions r22);
}
