package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.common.internal.C0875j;
import com.google.android.gms.common.internal.C0884t;
import com.google.android.gms.common.internal.C0885u;
import com.google.android.gms.common.internal.C0886v;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class Q implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final C0849i f10206a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10207b;

    /* renamed from: c, reason: collision with root package name */
    public final C0842b f10208c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10209d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10210e;

    public Q(C0849i r12, int r22, C0842b r32, long r42, long r6) {
        this.f10206a = r12;
        this.f10207b = r22;
        this.f10208c = r32;
        this.f10209d = r42;
        this.f10210e = r6;
    }

    public static C0875j a(I r42, AbstractC0871f r52, int r6) {
        C0875j r53 = r52.getTelemetryConfiguration();
        if (r53 != null) goto L5;
    L26:
        return null;
    L5:
        if (r53.f10400b == false) goto L26;
        int r12 = 0;
        int[] r22 = r53.f10402d;
        if (r22 != null) goto L18;
        int[] r23 = r53.f10404f;
        if (r23 == null) goto L22;
    L12:
        if (r12 >= r23.length) goto L22;
        if (r23[r12] == r6) goto L26;
        r12 = r12 + 1;
    L22:
        if (r42.f10198m >= r53.f10403e) goto L24;
        return r53;
    L24:
        return null;
    L18:
        if (r12 >= r22.length) goto L26;
        if (r22[r12] == r6) goto L22;
        r12 = r12 + 1;
        goto L18
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task r31) {
        C0849i r12 = this.f10206a;
        if (r12.c() == false) goto L57;
        C0886v r22 = (C0886v) C0885u.b().f10441a;
        if (r22 != null) goto L8;
    L9:
        I r32 = (I) r12.j.get(this.f10208c);
        if (r32 == null) goto L54;
        Object r42 = r32.f10189b;
        if ((r42 instanceof AbstractC0871f) == false) goto L55;
        AbstractC0871f r43 = (AbstractC0871f) r42;
        long r52 = this.f10209d;
        boolean r10 = true;
        if (r52 <= 0) goto L16;
        boolean r122 = true;
    L17:
        int r23 = r43.getGCoreServiceId();
        if (r22 == null) goto L33;
        r122 = r122 & r22.f10444c;
        boolean r14 = r43.hasConnectionInfo();
        int r15 = r22.f10445d;
        int r7 = r22.f10442a;
        if (r14 == true) goto L22;
    L32:
        int r29 = r22.f10446e;
        int r26 = r7;
    L31:
        int r24 = r15;
        if (r31.isSuccessful() == false) goto L38;
        int r33 = 0;
        int r152 = 0;
    L48:
        if (r122 == false) goto L50;
        long r72 = System.currentTimeMillis();
        int r242 = (int) (SystemClock.elapsedRealtime() - this.f10210e);
        long r17 = r52;
        long r19 = r72;
    L51:
        S r44 = new S(new C0884t(this.f10207b, r152, r33, r17, r19, null, null, r23, r242), r26, r24, r29);
        zau r13 = r12.f10274n;
        r13.sendMessage(r13.obtainMessage(18, r44));
        return;
    L50:
        r242 = -1;
        r17 = 0;
        r19 = 0;
        goto L51
    L38:
        if (r31.isCanceled() == false) goto L40;
        r33 = -1;
        r152 = 100;
        goto L48
    L40:
        Exception r34 = r31.getException();
        if ((r34 instanceof com.google.android.gms.common.api.j) == false) goto L47;
        Status r35 = ((com.google.android.gms.common.api.j) r34).getStatus();
        int r11 = r35.f10163a;
        com.google.android.gms.common.a r36 = r35.f10166d;
        if (r36 != null) goto L46;
    L44:
        r33 = -1;
    L45:
        r152 = r11;
        goto L48
    L46:
        r33 = r36.f10148b;
        goto L45
    L47:
        r11 = 101;
        goto L44
    L22:
        if (r43.isConnecting() == true) goto L32;
        C0875j r25 = a(r32, r43, this.f10207b);
        if (r25 != null) goto L26;
        return;
    L26:
        if (r25.f10401c == false) goto L29;
        if (r52 <= 0) goto L29;
    L30:
        r29 = r25.f10403e;
        r26 = r7;
        r122 = r10;
    L29:
        r10 = false;
        goto L30
    L33:
        r15 = 5000;
        r26 = 0;
        r29 = 100;
        goto L31
    L16:
        r122 = false;
        goto L17
    L55:
        return;
    L54:
        return;
    L8:
        if (r22.f10443b == true) goto L9;
        return;
    }
}
