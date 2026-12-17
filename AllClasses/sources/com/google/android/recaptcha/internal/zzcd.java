package com.google.android.recaptcha.internal;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import u4.c;
import v.x0;
import z5.C1991a;

/* loaded from: classes.dex */
public final class zzcd {
    public zzcd(Context r12) {
    }

    public static final byte[] zza(File r9) {
        l.g(r9, "<this>");
        FileInputStream r02 = new FileInputStream(r9);
        long r12 = r9.length();     // Catch: Throwable -> L12
        if (r12 > 2147483647L) goto L28;
        int r13 = (int) r12;
        byte[] r22 = new byte[r13];     // Catch: Throwable -> L12
        int r52 = r13;
        int r6 = 0;
    L8:
        if (r52 <= 0) goto L15;
        int r7 = r02.read(r22, r6, r52);     // Catch: Throwable -> L12
        if (r7 < 0) goto L15;
        r52 = r52 - r7;
        r6 = r6 + r7;
    L15:
        if (r52 <= 0) goto L17;
        r22 = Arrays.copyOf(r22, r6);     // Catch: Throwable -> L12
        l.f(r22, "copyOf(...)");     // Catch: Throwable -> L12
    L23:
        c.b(r02, null);
        return r22;
    L17:
        int r53 = r02.read();     // Catch: Throwable -> L12
        if (r53 == (-1)) goto L23;
        C1991a r62 = new C1991a(8193);     // Catch: Throwable -> L12
        r62.write(r53);     // Catch: Throwable -> L12
        x0.b(r02, r62);     // Catch: Throwable -> L12
        int r54 = r62.size() + r13;     // Catch: Throwable -> L12
        if (r54 < 0) goto L26;
        byte[] r92 = r62.b();     // Catch: Throwable -> L12
        r22 = Arrays.copyOf(r22, r54);     // Catch: Throwable -> L12
        l.f(r22, "copyOf(...)");     // Catch: Throwable -> L12
        AbstractC1544j.W(r92, r13, r22, 0, r62.size());     // Catch: Throwable -> L12
        goto L23
    L26:
        throw new OutOfMemoryError("File " + r9 + " is too big to fit in memory.");     // Catch: Throwable -> L12
    L28:
        throw new OutOfMemoryError("File " + r9 + " is too big (" + r12 + " bytes) to fit in memory.");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        c.b(r02, th);
        throw th;
    }

    public static final void zzb(File r12, byte[] r22) {
        if (r12.exists() == true) goto L5;
    L9:
        l.g(r22, "array");
        FileOutputStream r02 = new FileOutputStream(r12);
        r02.write(r22);     // Catch: Throwable -> L13
        c.b(r02, null);
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        c.b(r02, th);
        throw th;
    L5:
        if (r12.delete() == true) goto L9;
        throw new IOException("Unable to delete existing encrypted file");
    }
}
