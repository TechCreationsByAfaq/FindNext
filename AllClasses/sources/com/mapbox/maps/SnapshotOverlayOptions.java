package com.mapbox.maps;

/* loaded from: classes.dex */
public final class SnapshotOverlayOptions {
    private final boolean showAttributes;
    private final boolean showLogo;

    public SnapshotOverlayOptions() {
        boolean r22 = false;
        this(r22, r22, 3, null);
    }

    public static /* synthetic */ SnapshotOverlayOptions copy$default(SnapshotOverlayOptions r02, boolean r12, boolean r22, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L6;
        r12 = r02.showLogo;
    L6:
        if ((r32 & 2) == 0) goto L9;
        r22 = r02.showAttributes;
    L9:
        return r02.copy(r12, r22);
    }

    public final boolean component1() {
        return this.showLogo;
    }

    public final boolean component2() {
        return this.showAttributes;
    }

    public final SnapshotOverlayOptions copy(boolean r22, boolean r32) {
        return new SnapshotOverlayOptions(r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof SnapshotOverlayOptions) == true) goto L8;
        return false;
    L8:
        SnapshotOverlayOptions r53 = (SnapshotOverlayOptions) r52;
        if (this.showLogo == r53.showLogo) goto L12;
        return false;
    L12:
        if (this.showAttributes == r53.showAttributes) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getShowAttributes() {
        return this.showAttributes;
    }

    public final boolean getShowLogo() {
        return this.showLogo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r02 = this.showLogo;
        int r12 = 1;
        ?? r03 = r02;
        if (r02 == false) goto L5;
        r03 = 1;
    L5:
        int r04 = r03 * 31;
        boolean r22 = this.showAttributes;
        if (r22 == true) goto L10;
        r12 = r22 ? 1 : 0;
    L10:
        return r04 + r12;
    }

    public String toString() {
        return "SnapshotOverlayOptions(showLogo=" + this.showLogo + ", showAttributes=" + this.showAttributes + ')';
    }

    public SnapshotOverlayOptions(boolean r42) {
        boolean r22 = false;
        this(r42, r22, 2, null);
    }

    public SnapshotOverlayOptions(boolean r12, boolean r22) {
        this.showLogo = r12;
        this.showAttributes = r22;
    }

    public /* synthetic */ SnapshotOverlayOptions(boolean r22, boolean r32, int r42, kotlin.jvm.internal.f r52) {
        if ((r42 & 1) == 0) goto L6;
        r22 = true;
    L6:
        if ((r42 & 2) == 0) goto L8;
        r32 = true;
    L8:
        this(r22, r32);
    }
}
