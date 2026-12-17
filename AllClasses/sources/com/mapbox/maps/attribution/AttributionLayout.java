package com.mapbox.maps.attribution;

import android.graphics.Bitmap;
import android.graphics.PointF;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AttributionLayout {
    private final PointF anchorPoint;
    private final boolean isShortText;
    private final Bitmap logo;

    public AttributionLayout(Bitmap r12, PointF r22, boolean r32) {
        this.logo = r12;
        this.anchorPoint = r22;
        this.isShortText = r32;
    }

    public static /* synthetic */ AttributionLayout copy$default(AttributionLayout r02, Bitmap r12, PointF r22, boolean r32, int r42, Object r52) {
        if ((r42 & 1) == 0) goto L6;
        r12 = r02.logo;
    L6:
        if ((r42 & 2) == 0) goto L9;
        r22 = r02.anchorPoint;
    L9:
        if ((r42 & 4) == 0) goto L12;
        r32 = r02.isShortText;
    L12:
        return r02.copy(r12, r22, r32);
    }

    public final Bitmap component1() {
        return this.logo;
    }

    public final PointF component2() {
        return this.anchorPoint;
    }

    public final boolean component3() {
        return this.isShortText;
    }

    public final AttributionLayout copy(Bitmap r22, PointF r32, boolean r42) {
        return new AttributionLayout(r22, r32, r42);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof AttributionLayout) == true) goto L8;
        return false;
    L8:
        AttributionLayout r53 = (AttributionLayout) r52;
        if (l.c(this.logo, r53.logo) == true) goto L12;
        return false;
    L12:
        if (l.c(this.anchorPoint, r53.anchorPoint) == true) goto L15;
        return false;
    L15:
        if (this.isShortText == r53.isShortText) goto L17;
        return false;
    L17:
        return true;
    }

    public final PointF getAnchorPoint() {
        return this.anchorPoint;
    }

    public final Bitmap getLogo() {
        return this.logo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Bitmap r02 = this.logo;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = r03 * 31;
        PointF r22 = this.anchorPoint;
        if (r22 == null) goto L10;
        r12 = r22.hashCode();
    L10:
        int r05 = (r04 + r12) * 31;
        boolean r13 = this.isShortText;
        int r14 = r13;
        if (r13 == 0) goto L14;
        r14 = 1;
    L14:
        return r05 + r14;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final boolean isShortText() {
        return this.isShortText;
    }

    public String toString() {
        return "AttributionLayout(logo=" + this.logo + ", anchorPoint=" + this.anchorPoint + ", isShortText=" + this.isShortText + ')';
    }
}
