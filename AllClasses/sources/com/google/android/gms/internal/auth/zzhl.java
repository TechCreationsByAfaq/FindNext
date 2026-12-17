package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzhl extends zzhk {
    public zzhl() {
    }

    @Override // com.google.android.gms.internal.auth.zzhk
    public final int zza(int r8, byte[] r9, int r10, int r11) {
    L2:
        if (r10 >= r11) goto L7;
        if (r9[r10] < 0) goto L7;
        r10 = r10 + 1;
    L7:
        if (r10 >= r11) goto L82;
    L9:
        if (r10 >= r11) goto L83;
        int r02 = r10 + 1;
        byte r12 = r9[r10];
        if (r12 < 0) goto L14;
        r10 = r02;
        goto L9
    L14:
        if (r12 < (-32)) goto L15;
        if (r12 < (-16)) goto L25;
        if (r02 >= (r11 - 2)) goto L81;
        int r22 = r10 + 2;
        byte r03 = r9[r02];
        if (r03 > (-65)) goto L50;
        if ((((r03 + 112) + (r12 << 28)) >> 30) != 0) goto L50;
        int r04 = r10 + 3;
        if (r9[r22] > (-65)) goto L50;
        r10 = r10 + 4;
        if (r9[r04] <= (-65)) goto L9;
    L50:
        return -1;
    L81:
        return zzhm.zza(r9, r02, r11);
    L25:
        if (r02 >= (r11 - 1)) goto L80;
        int r52 = r10 + 2;
        byte r05 = r9[r02];
        if (r05 > (-65)) goto L50;
        if (r12 != (-32)) goto L33;
        if (r05 < (-96)) goto L50;
    L33:
        if (r12 != (-19)) goto L35;
        if (r05 >= (-96)) goto L50;
    L35:
        r10 = r10 + 3;
        if (r9[r52] <= (-65)) goto L9;
    L80:
        return zzhm.zza(r9, r02, r11);
    L15:
        if (r02 >= r11) goto L79;
        if (r12 < (-62)) goto L50;
        r10 = r10 + 2;
        if (r9[r02] <= (-65)) goto L9;
    L79:
        return r12;
    L83:
        return 0;
    L82:
        return 0;
    }
}
