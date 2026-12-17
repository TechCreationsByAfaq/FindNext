package com.mapbox.common;

import S0.r;
import android.os.SystemClock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class InitializerData {
    private final int currentInitAttempt;
    private final long firstInitElapsedTimeMs;
    private final InitializerState state;

    public InitializerData() {
        long r12 = 0;
        InitializerState r32 = null;
        int r42 = 0;
        this(r12, r32, r42, 7, null);
    }

    public static /* synthetic */ InitializerData copy$default(InitializerData r02, long r12, InitializerState r32, int r42, int r52, Object r6) {
        if ((r52 & 1) == 0) goto L6;
        r12 = r02.firstInitElapsedTimeMs;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r32 = r02.state;
    L9:
        if ((r52 & 4) == 0) goto L12;
        r42 = r02.currentInitAttempt;
    L12:
        return r02.copy(r12, r32, r42);
    }

    public final long component1() {
        return this.firstInitElapsedTimeMs;
    }

    public final InitializerState component2() {
        return this.state;
    }

    public final int component3() {
        return this.currentInitAttempt;
    }

    public final InitializerData copy(long r22, InitializerState r42, int r52) {
        l.g(r42, "state");
        return new InitializerData(r22, r42, r52);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof InitializerData) == true) goto L8;
        return false;
    L8:
        InitializerData r82 = (InitializerData) r8;
        if (this.firstInitElapsedTimeMs == r82.firstInitElapsedTimeMs) goto L12;
        return false;
    L12:
        if (this.state == r82.state) goto L15;
        return false;
    L15:
        if (this.currentInitAttempt == r82.currentInitAttempt) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getCurrentInitAttempt() {
        return this.currentInitAttempt;
    }

    public final long getFirstInitElapsedTimeMs() {
        return this.firstInitElapsedTimeMs;
    }

    public final InitializerState getState() {
        return this.state;
    }

    public int hashCode() {
        long r02 = this.firstInitElapsedTimeMs;
        int r12 = this.state.hashCode();
        return ((r12 + (((int) (r02 ^ (r02 >>> 32))) * 31)) * 31) + this.currentInitAttempt;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("InitializerData(firstInitElapsedTimeMs=");
        r02.append(this.firstInitElapsedTimeMs);
        r02.append(", state=");
        r02.append(this.state);
        r02.append(", currentInitAttempt=");
        return r.t(r02, this.currentInitAttempt, ')');
    }

    public InitializerData(long r22, InitializerState r42, int r52) {
        l.g(r42, "state");
        this.firstInitElapsedTimeMs = r22;
        this.state = r42;
        this.currentInitAttempt = r52;
    }

    public /* synthetic */ InitializerData(long r12, InitializerState r32, int r42, int r52, f r6) {
        if ((r52 & 1) == 0) goto L6;
        r12 = SystemClock.elapsedRealtime();
    L6:
        if ((r52 & 2) == 0) goto L9;
        r32 = InitializerState.IN_PROGRESS;
    L9:
        if ((r52 & 4) == 0) goto L11;
        r42 = 0;
    L11:
        this(r12, r32, r42);
    }
}
