package com.mapbox.common;

import com.mapbox.common.LifecycleService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class LifecycleService$getLifecycleState$3$1 extends m implements B5.c {
    final /* synthetic */ B5.c $callback;
    final /* synthetic */ LifecycleService $this_runCatching;

    public LifecycleService$getLifecycleState$3$1(LifecycleService r12, B5.c r22) {
        this.$this_runCatching = r12;
        this.$callback = r22;
        super(1);
    }

    @Override // B5.c
    public /* bridge */ /* synthetic */ Object invoke(Object r12) {
        invoke(((Boolean) r12).booleanValue());
        return C1514n.f14137a;
    }

    public final void invoke(boolean r8) {
        int r12 = 0;
        if (r8 == false) goto L5;
        LifecycleService r82 = this.$this_runCatching;
        LifecycleState r02 = LifecycleState.FOREGROUND;
        LifecycleService.access$updateLifecycleState(r82, r02);
        this.$callback.invoke(r02);
        return;
    L5:
        Collection r83 = LifecycleService.access$getRegisteredActivities$p(this.$this_runCatching).values();
        l.f(r83, "registeredActivities.values");
        Collection r84 = r83;
        LifecycleService r32 = this.$this_runCatching;
        ArrayList r42 = new ArrayList(AbstractC1547m.i0(r84));
        Iterator r85 = r84.iterator();
    L7:
        if (r85.hasNext() == false) goto L9;
        LifecycleService.ActivityState r52 = (LifecycleService.ActivityState) r85.next();
        l.f(r52, "it");
        r42.add(LifecycleService.access$toLifecycleState(r32, r52));
        goto L7
    L9:
        LifecycleState[] r86 = {LifecycleState.FOREGROUND, LifecycleState.MOVING_FOREGROUND, LifecycleState.INACTIVE, LifecycleState.MOVING_BACKGROUND};
    L10:
        if (r12 >= 4) goto L16;
        LifecycleState r33 = r86[r12];
        if (r42.contains(r33) == true) goto L13;
        r12 = r12 + 1;
        goto L10
    L13:
        LifecycleService.access$updateLifecycleState(this.$this_runCatching, r33);
        this.$callback.invoke(r33);
        return;
    L16:
        LifecycleService r87 = this.$this_runCatching;
        LifecycleState r03 = LifecycleState.BACKGROUND;
        LifecycleService.access$updateLifecycleState(r87, r03);
        this.$callback.invoke(r03);
    }
}
