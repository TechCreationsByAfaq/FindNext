package com.mapbox.maps.renderer;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class RenderEvent {
    private final boolean needRender;
    private final Runnable runnable;

    public RenderEvent(Runnable r12, boolean r22) {
        this.runnable = r12;
        this.needRender = r22;
    }

    public static /* synthetic */ RenderEvent copy$default(RenderEvent r02, Runnable r12, boolean r22, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L6;
        r12 = r02.runnable;
    L6:
        if ((r32 & 2) == 0) goto L9;
        r22 = r02.needRender;
    L9:
        return r02.copy(r12, r22);
    }

    public final Runnable component1() {
        return this.runnable;
    }

    public final boolean component2() {
        return this.needRender;
    }

    public final RenderEvent copy(Runnable r22, boolean r32) {
        return new RenderEvent(r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof RenderEvent) == true) goto L8;
        return false;
    L8:
        RenderEvent r53 = (RenderEvent) r52;
        if (l.c(this.runnable, r53.runnable) == true) goto L12;
        return false;
    L12:
        if (this.needRender == r53.needRender) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getNeedRender() {
        return this.needRender;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Runnable r02 = this.runnable;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = r03 * 31;
        boolean r12 = this.needRender;
        int r13 = r12;
        if (r12 == 0) goto L10;
        r13 = 1;
    L10:
        return r04 + r13;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public String toString() {
        return "RenderEvent(runnable=" + this.runnable + ", needRender=" + this.needRender + ')';
    }
}
