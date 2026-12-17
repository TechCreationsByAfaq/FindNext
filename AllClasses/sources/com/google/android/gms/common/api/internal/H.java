package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.base.zau;
import java.util.Objects;

/* loaded from: classes.dex */
public final class H implements InterfaceC0843c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10186a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10187b;

    public H(C0849i r22) {
        this.f10186a = 0;
        this.f10187b = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0843c
    public final void a(boolean r32) {
        switch(this.f10186a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        if (r32 == false) goto L6;
        ((j3.q) this.f10187b).f12769c = true;
        j3.h r33 = ((j3.q) this.f10187b).f12768b;
        r33.f12756d.removeCallbacks(r33.f12757e);
        return;
    L6:
        ((j3.q) this.f10187b).f12769c = false;
        j3.q r34 = (j3.q) this.f10187b;
        if (r34.f12767a > 0) goto L9;
        return;
    L9:
        if (r34.f12769c == true) goto L16;
        ((j3.q) this.f10187b).f12768b.a();
        return;
    L16:
        return;
    L12:
        zau r02 = ((C0849i) this.f10187b).f10274n;
        r02.sendMessage(r02.obtainMessage(1, Boolean.valueOf(r32)));
    }

    public H(j3.q r22) {
        this.f10186a = 1;
        Objects.requireNonNull(r22);
        this.f10187b = r22;
    }
}
