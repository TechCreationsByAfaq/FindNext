package com.mapbox.common.logger;

import A.AbstractC0028w;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class LogEntry {
    private final String message;
    private final String tag;
    private final Throwable throwable;

    public LogEntry(String r22, String r32, Throwable r42) {
        l.g(r32, "message");
        this.tag = r22;
        this.message = r32;
        this.throwable = r42;
    }

    public static /* synthetic */ LogEntry copy$default(LogEntry r02, String r12, String r22, Throwable r32, int r42, Object r52) {
        if ((r42 & 1) == 0) goto L6;
        r12 = r02.tag;
    L6:
        if ((r42 & 2) == 0) goto L9;
        r22 = r02.message;
    L9:
        if ((r42 & 4) == 0) goto L12;
        r32 = r02.throwable;
    L12:
        return r02.copy(r12, r22, r32);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.message;
    }

    public final Throwable component3() {
        return this.throwable;
    }

    public final LogEntry copy(String r22, String r32, Throwable r42) {
        l.g(r32, "message");
        return new LogEntry(r22, r32, r42);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof LogEntry) == true) goto L8;
        return false;
    L8:
        LogEntry r53 = (LogEntry) r52;
        if (l.c(this.tag, r53.tag) == true) goto L12;
        return false;
    L12:
        if (l.c(this.message, r53.message) == true) goto L15;
        return false;
    L15:
        if (l.c(this.throwable, r53.throwable) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        String r02 = this.tag;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = AbstractC0028w.m(r03 * 31, 31, this.message);
        Throwable r22 = this.throwable;
        if (r22 == null) goto L11;
        r12 = r22.hashCode();
    L11:
        return r04 + r12;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public String toString() {
        return "LogEntry(tag=" + this.tag + ", message=" + this.message + ", throwable=" + this.throwable + ')';
    }
}
