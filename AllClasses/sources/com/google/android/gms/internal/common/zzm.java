package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzm extends zzl {
    private final char zza;

    public zzm(char r12) {
        this.zza = r12;
    }

    public final String toString() {
        char[] r02 = new char[6];
        int r22 = 0;
        r02[0] = '\\';
        r02[1] = 'u';
        r02[2] = 0;
        r02[3] = 0;
        r02[4] = 0;
        r02[5] = 0;
        int r32 = this.zza;
    L3:
        if (r22 >= 4) goto L5;
        r02[5 - r22] = "0123456789ABCDEF".charAt(r32 & 15);
        r32 = r32 >> 4;
        r22 = r22 + 1;
        goto L3
    L5:
        String r03 = String.copyValueOf(r02);
        StringBuilder r23 = new StringBuilder(String.valueOf(r03).length() + 18);
        r23.append("CharMatcher.is('");
        r23.append(r03);
        r23.append("')");
        return r23.toString();
    }

    @Override // com.google.android.gms.internal.common.zzp
    public final boolean zza(char r22) {
        if (r22 != this.zza) goto L6;
        return true;
    L6:
        return false;
    }
}
