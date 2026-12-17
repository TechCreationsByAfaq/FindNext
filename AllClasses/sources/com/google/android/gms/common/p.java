package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f10467b;

    public p(byte[] r32) {
        super(Arrays.copyOfRange(r32, 0, 25));
        this.f10467b = r32;
    }

    @Override // com.google.android.gms.common.o
    public final byte[] b() {
        return this.f10467b;
    }
}
