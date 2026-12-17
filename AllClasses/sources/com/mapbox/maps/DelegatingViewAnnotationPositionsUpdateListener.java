package com.mapbox.maps;

import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public abstract class DelegatingViewAnnotationPositionsUpdateListener implements ViewAnnotationPositionsUpdateListener {
    public DelegatingViewAnnotationPositionsUpdateListener() {
    }

    public abstract void onDelegatingViewAnnotationPositionsUpdate(List<DelegatingViewAnnotationPositionDescriptor> r12);

    @Override // com.mapbox.maps.ViewAnnotationPositionsUpdateListener
    public final void onViewAnnotationPositionsUpdate(List<ViewAnnotationPositionDescriptor> r13) {
        kotlin.jvm.internal.l.g(r13, "positions");
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r13));
        Iterator<T> r132 = r13.iterator();
    L4:
        if (r132.hasNext() == false) goto L6;
        ViewAnnotationPositionDescriptor r12 = (ViewAnnotationPositionDescriptor) r132.next();
        String r32 = r12.getIdentifier();
        kotlin.jvm.internal.l.f(r32, "it.identifier");
        double r42 = r12.getWidth();
        double r6 = r12.getHeight();
        ScreenCoordinate r8 = r12.getLeftTopCoordinate();
        kotlin.jvm.internal.l.f(r8, "it.leftTopCoordinate");
        Point r9 = r12.getAnchorCoordinate();
        kotlin.jvm.internal.l.f(r9, "it.anchorCoordinate");
        ViewAnnotationAnchorConfig r10 = r12.getAnchorConfig();
        kotlin.jvm.internal.l.f(r10, "it.anchorConfig");
        r02.add(new DelegatingViewAnnotationPositionDescriptor(r32, r42, r6, r8, r9, r10));
        goto L4
    L6:
        onDelegatingViewAnnotationPositionsUpdate(r02);
    }
}
