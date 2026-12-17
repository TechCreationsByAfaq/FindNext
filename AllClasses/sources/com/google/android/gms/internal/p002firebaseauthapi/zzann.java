package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzann {
    public static String zza(zzajv r52) {
        zzanq r02 = new zzanq(r52);
        StringBuilder r53 = new StringBuilder(r02.zza());
        int r12 = 0;
    L4:
        if (r12 >= r02.zza()) goto L30;
        byte r22 = r02.zza(r12);
        if (r22 != 34) goto L8;
        r53.append("\\\"");
    L28:
        r12 = r12 + 1;
        goto L4
    L8:
        if (r22 != 39) goto L10;
        r53.append("\\'");
        goto L28
    L10:
        if (r22 == 92) goto L25;
        switch(r22) {
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            case 12: goto L19;
            case 13: goto L18;
            default: goto L13;
        };
    L18:
        r53.append("\\r");
        goto L28
    L19:
        r53.append("\\f");
        goto L28
    L20:
        r53.append("\\v");
        goto L28
    L21:
        r53.append("\\n");
        goto L28
    L22:
        r53.append("\\t");
        goto L28
    L23:
        r53.append("\\b");
        goto L28
    L24:
        r53.append("\\a");
        goto L28
    L13:
        if (r22 >= 32) goto L15;
    L17:
        r53.append('\\');
        r53.append((char) (((r22 >>> 6) & 3) + 48));
        r53.append((char) (((r22 >>> 3) & 7) + 48));
        r53.append((char) ((r22 & 7) + 48));
        goto L28
    L15:
        if (r22 > 126) goto L17;
        r53.append((char) r22);
        goto L28
    L25:
        r53.append("\\\\");
        goto L28
    L30:
        return r53.toString();
    }
}
