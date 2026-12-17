package com.google.android.gms.internal.mlkit_code_scanner;

import S0.r;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p3.b;
import p3.c;
import p3.d;
import p3.e;
import p3.f;

/* loaded from: classes.dex */
final class zzaj implements e {
    private static final Charset zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final d zzd = null;
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final d zzh;
    private final zzan zzi;

    static {
        zza = Charset.forName("UTF-8");
        zzah r02 = r.l(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "key");
        zzah r03 = r.l(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "value");
        zzd = zzai.zza;
    }

    public zzaj(OutputStream r22, Map r32, Map r42, d r52) {
        this.zzi = new zzan(this);
        this.zze = r22;
        this.zzf = r32;
        this.zzg = r42;
        this.zzh = r52;
    }

    public static /* synthetic */ void zzg(Map.Entry r22, e r32) {
        r32.add(zzb, r22.getKey());
        r32.add(zzc, r22.getValue());
    }

    private static int zzh(c r12) {
        zzah r13 = (zzah) r12.a(zzah.class);
        if (r13 == null) goto L7;
        return r13.zza();
    L7:
        throw new b("Field has no @Protobuf config");
    }

    private final long zzi(d r6, Object r7) {
        zzae r32 = new zzae();
        OutputStream r42 = this.zze;     // Catch: Throwable -> L8
        this.zze = r32;     // Catch: Throwable -> L8
        r6.encode(r7, this);     // Catch: Throwable -> L10
        this.zze = r42;     // Catch: Throwable -> L8
        long r62 = r32.zza();     // Catch: Throwable -> L8
        r32.close();
        return r62;
    L10:
        th = move-exception;
        this.zze = r42;     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r32.close();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Exception -> L18
        goto L17
    }

    private static zzah zzj(c r12) {
        zzah r13 = (zzah) r12.a(zzah.class);
        if (r13 == null) goto L6;
        return r13;
    L6:
        throw new b("Field has no @Protobuf config");
    }

    private final zzaj zzk(d r52, c r6, Object r7, boolean r8) {
        long r02 = zzi(r52, r7);
        if (r8 == true) goto L5;
    L7:
        zzn((zzh(r6) << 3) | 2);
        zzo(r02);
        r52.encode(r7, this);
        return this;
    L5:
        if (r02 != 0) goto L7;
        return this;
    }

    private final zzaj zzl(f r22, c r32, Object r42, boolean r52) {
        this.zzi.zza(r32, r52);
        r22.encode(r42, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int r12) {
        return ByteBuffer.allocate(r12).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int r52) {
    L3:
        if ((r52 & (-128)) == 0) goto L5;
        this.zze.write((r52 & 127) | 128);
        r52 = r52 >>> 7;
        goto L3
    L5:
        this.zze.write(r52 & 127);
    }

    private final void zzo(long r52) {
    L3:
        if (((-128) & r52) == 0) goto L5;
        this.zze.write((((int) r52) & 127) | 128);
        r52 = r52 >>> 7;
        goto L3
    L5:
        this.zze.write(((int) r52) & 127);
    }

    public final e add(c r22, double r32) {
        zza(r22, r32, true);
        return this;
    }

    public final e inline(Object r12) {
        zzf(r12);
        return this;
    }

    public final e nested(c r22) {
        throw new b("nested() is not implemented for protobuf encoding.");
    }

    public final e zza(c r32, double r42, boolean r6) {
        if (r6 == true) goto L4;
    L6:
        zzn((zzh(r32) << 3) | 1);
        this.zze.write(zzm(8).putDouble(r42).array());
        return this;
    L4:
        if (r42 != 0.0d) goto L6;
        return this;
    }

    public final e zzb(c r12, float r22, boolean r32) {
        if (r32 == true) goto L4;
    L6:
        zzn((zzh(r12) << 3) | 5);
        this.zze.write(zzm(4).putFloat(r22).array());
        return this;
    L4:
        if (r22 != 0.0f) goto L6;
        return this;
    }

    public final e zzc(c r32, Object r42, boolean r52) {
        if (r42 != null) goto L5;
        return this;
    L5:
        if ((r42 instanceof CharSequence) == false) goto L14;
        CharSequence r43 = (CharSequence) r42;
        if (r52 == true) goto L9;
    L11:
        zzn((zzh(r32) << 3) | 2);
        byte[] r33 = r43.toString().getBytes(zza);
        zzn(r33.length);
        this.zze.write(r33);
        return this;
    L9:
        if (r43.length() != 0) goto L11;
        return this;
    L14:
        if ((r42 instanceof Collection) == false) goto L21;
        Iterator r44 = ((Collection) r42).iterator();
    L17:
        if (r44.hasNext() == false) goto L19;
        zzc(r32, r44.next(), false);
        goto L17
    L19:
        return this;
    L21:
        if ((r42 instanceof Map) == false) goto L28;
        Iterator r45 = ((Map) r42).entrySet().iterator();
    L24:
        if (r45.hasNext() == false) goto L26;
        Map.Entry r53 = (Map.Entry) r45.next();
        zzk(zzd, r32, r53, false);
        goto L24
    L26:
        return this;
    L28:
        if ((r42 instanceof Double) == false) goto L32;
        zza(r32, ((Double) r42).doubleValue(), r52);
        return this;
    L32:
        if ((r42 instanceof Float) == false) goto L36;
        zzb(r32, ((Float) r42).floatValue(), r52);
        return this;
    L36:
        if ((r42 instanceof Number) == false) goto L40;
        zze(r32, ((Number) r42).longValue(), r52);
        return this;
    L40:
        if ((r42 instanceof Boolean) == false) goto L44;
        zzd(r32, ((Boolean) r42).booleanValue() ? 1 : 0, r52);
        return this;
    L44:
        if ((r42 instanceof byte[]) == false) goto L52;
        byte[] r46 = (byte[]) r42;
        if (r52 == true) goto L48;
    L50:
        zzn((zzh(r32) << 3) | 2);
        zzn(r46.length);
        this.zze.write(r46);
        return this;
    L48:
        if (r46.length != 0) goto L50;
        return this;
    L52:
        d r02 = (d) this.zzf.get(r42.getClass());
        if (r02 == null) goto L56;
        zzk(r02, r32, r42, r52);
        return this;
    L56:
        f r03 = (f) this.zzg.get(r42.getClass());
        if (r03 == null) goto L61;
        zzl(r03, r32, r42, r52);
        return this;
    L61:
        if ((r42 instanceof zzaf) == false) goto L65;
        zzd(r32, ((zzaf) r42).zza(), true);
        return this;
    L65:
        if ((r42 instanceof Enum) == false) goto L68;
        zzd(r32, ((Enum) r42).ordinal(), true);
        return this;
    L68:
        zzk(this.zzh, r32, r42, r52);
        return this;
    }

    public final zzaj zzd(c r22, int r32, boolean r42) {
        if (r42 == false) goto L6;
        if (r32 != 0) goto L6;
        return this;
    L6:
        zzah r23 = zzj(r22);
        zzag r43 = zzag.zza;
        int r44 = r23.zzb().ordinal();
        if (r44 != 0) goto L9;
        zzn(r23.zza() << 3);
        zzn(r32);
    L16:
        return this;
    L9:
        if (r44 != 1) goto L11;
        zzn(r23.zza() << 3);
        zzn((r32 + r32) ^ (r32 >> 31));
        goto L16
    L11:
        if (r44 != 2) goto L16;
        zzn((r23.zza() << 3) | 5);
        this.zze.write(zzm(4).putInt(r32).array());
        goto L16
    }

    public final zzaj zze(c r32, long r42, boolean r6) {
        if (r6 == true) goto L4;
    L7:
        zzah r33 = zzj(r32);
        zzag r62 = zzag.zza;
        int r63 = r33.zzb().ordinal();
        if (r63 != 0) goto L10;
        zzn(r33.zza() << 3);
        zzo(r42);
    L17:
        return this;
    L10:
        if (r63 != 1) goto L12;
        zzn(r33.zza() << 3);
        long r34 = r42 >> 63;
        zzo(r34 ^ (r42 + r42));
        goto L17
    L12:
        if (r63 != 2) goto L17;
        zzn((r33.zza() << 3) | 1);
        this.zze.write(zzm(8).putLong(r42).array());
        goto L17
    L4:
        if (r42 != 0) goto L7;
        return this;
    }

    public final zzaj zzf(Object r32) {
        if (r32 != null) goto L4;
        return this;
    L4:
        d r02 = (d) this.zzf.get(r32.getClass());
        if (r02 == null) goto L9;
        r02.encode(r32, this);
        return this;
    L9:
        throw new b("No encoder for ".concat(String.valueOf(r32.getClass())));
    }

    public final e add(c r22, float r32) {
        zzb(r22, r32, true);
        return this;
    }

    public final /* synthetic */ e add(c r22, int r32) {
        zzd(r22, r32, true);
        return this;
    }

    @Override // p3.e
    public final /* synthetic */ e add(c r22, long r32) {
        zze(r22, r32, true);
        return this;
    }

    public final e nested(String r12) {
        return nested(c.b(r12));
    }

    @Override // p3.e
    public final e add(c r22, Object r32) {
        zzc(r22, r32, true);
        return this;
    }

    public final /* synthetic */ e add(c r22, boolean r32) {
        zzd(r22, r32 ? 1 : 0, true);
        return this;
    }

    public final e add(String r22, double r32) {
        zza(c.b(r22), r32, true);
        return this;
    }

    public final e add(String r22, int r32) {
        zzd(c.b(r22), r32, true);
        return this;
    }

    public final e add(String r22, long r32) {
        zze(c.b(r22), r32, true);
        return this;
    }

    public final e add(String r22, Object r32) {
        zzc(c.b(r22), r32, true);
        return this;
    }

    public final e add(String r22, boolean r32) {
        zzd(c.b(r22), r32 ? 1 : 0, true);
        return this;
    }
}
