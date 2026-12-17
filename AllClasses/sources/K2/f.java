package K2;

import E0.C0195j0;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.internal.common.zzc;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import m5.C1380c;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final Z3.a f3453b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1380c f3454c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f3455d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f3456e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f3457f = false;
    public static int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f3458h;

    /* renamed from: i, reason: collision with root package name */
    public static final ThreadLocal f3459i = null;
    public static final C0195j0 j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final W3.a f3460k = null;

    /* renamed from: l, reason: collision with root package name */
    public static l f3461l;

    /* renamed from: m, reason: collision with root package name */
    public static m f3462m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f3463a;

    static {
        f3459i = new ThreadLocal();
        j = new C0195j0(2);
        f3460k = new W3.a();
        f3453b = new Z3.a(3);
        f3454c = new C1380c();
    }

    public f(Context r12) {
        this.f3463a = r12;
    }

    public static int a(Context r9, String r10) {
        ClassLoader r92 = r9.getApplicationContext().getClassLoader();     // Catch: Exception -> L7 ClassNotFoundException -> L12
        StringBuilder r8 = new StringBuilder(r10.length() + 61);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append("com.google.android.gms.dynamite.descriptors.");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append(r10);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r8.append(".ModuleDescriptor");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Class<?> r93 = r92.loadClass(r8.toString());     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Field r42 = r93.getDeclaredField("MODULE_ID");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Field r94 = r93.getDeclaredField("MODULE_VERSION");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        if (I.j(r42.get(null), r10) == true) goto L10;
        String r95 = String.valueOf(r42.get(null));     // Catch: Exception -> L7 ClassNotFoundException -> L12
        StringBuilder r52 = new StringBuilder(((r95.length() + 50) + r10.length()) + 1);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r52.append("Module descriptor id '");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r52.append(r95);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r52.append("' didn't match expected id '");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r52.append(r10);     // Catch: Exception -> L7 ClassNotFoundException -> L12
        r52.append("'");     // Catch: Exception -> L7 ClassNotFoundException -> L12
        Log.e("DynamiteModule", r52.toString());     // Catch: Exception -> L7 ClassNotFoundException -> L12
        return 0;
    L10:
        return r94.getInt(null);
    L12:
        StringBuilder r12 = new StringBuilder(r10.length() + 45);
        r12.append("Local module descriptor class for ");
        r12.append(r10);
        r12.append(" not found.");
        Log.w("DynamiteModule", r12.toString());
    L13:
        return 0;
    L7:
        e = move-exception;
        Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [K2.e] */
    /* JADX WARN: Type inference failed for: r7v1, types: [E0.j0, java.lang.ThreadLocal] */
    public static f b(Context r28, e r29, String r30) {
        Context r12 = r28.getApplicationContext();
        if (r12 == null) goto L161;
        ThreadLocal r13 = f3459i;
        j r14 = (j) r13.get();
        j r15 = new j();
        r13.set(r15);
        ?? r7 = j;
        Long r8 = (Long) r7.get();
        long r19 = r8.longValue();
        r7.set(Long.valueOf(SystemClock.uptimeMillis()));     // Catch: Throwable -> L13
        d r9 = r29.g(r28, r30, f3460k);     // Catch: Throwable -> L13
        int r6 = r9.f3450a;     // Catch: Throwable -> L13
        int r22 = r9.f3451b;     // Catch: Throwable -> L13
        StringBuilder r16 = new StringBuilder((((((r30.length() + 26) + String.valueOf(r6).length()) + 19) + r30.length()) + 1) + String.valueOf(r22).length());     // Catch: Throwable -> L13
        r16.append("Considering local module ");     // Catch: Throwable -> L13
        r16.append(r30);     // Catch: Throwable -> L13
        r16.append(":");     // Catch: Throwable -> L13
        r16.append(r6);     // Catch: Throwable -> L13
        r16.append(" and remote module ");     // Catch: Throwable -> L13
        r16.append(r30);     // Catch: Throwable -> L13
        r16.append(":");     // Catch: Throwable -> L13
        r16.append(r22);     // Catch: Throwable -> L13
        Log.i("DynamiteModule", r16.toString());     // Catch: Throwable -> L13
        int r02 = r9.f3452c;     // Catch: Throwable -> L13
        if (r02 != 0) goto L8;
    L149:
        int r17 = r9.f3450a;     // Catch: Throwable -> L13
        int r23 = r9.f3451b;     // Catch: Throwable -> L13
        StringBuilder r52 = new StringBuilder(((((r30.length() + 46) + String.valueOf(r17).length()) + 23) + String.valueOf(r23).length()) + 1);     // Catch: Throwable -> L13
        r52.append("No acceptable module ");     // Catch: Throwable -> L13
        r52.append(r30);     // Catch: Throwable -> L13
        r52.append(" found. Local version is ");     // Catch: Throwable -> L13
        r52.append(r17);     // Catch: Throwable -> L13
        r52.append(" and remote version is ");     // Catch: Throwable -> L13
        r52.append(r23);     // Catch: Throwable -> L13
        r52.append(".");     // Catch: Throwable -> L13
        throw new b(r52.toString());     // Catch: Throwable -> L13
    L8:
        if (r02 != (-1)) goto L15;
        if (r9.f3450a == 0) goto L149;
        r02 = -1;
    L15:
        if (r02 == 1) goto L17;
    L18:
        if (r02 != (-1)) goto L30;
        Log.i("DynamiteModule", "Selected local version of ".concat(r30));     // Catch: Throwable -> L13
        f r03 = new f(r12);     // Catch: Throwable -> L13
        if (r19 != 0) goto L23;
        r7.remove();
    L24:
        Cursor r18 = r15.f3471a;
        if (r18 == null) goto L27;
        r18.close();
    L27:
        r13.set(r14);
        return r03;
    L23:
        r7.set(r8);
        goto L24
    L30:
        if (r02 == 1) goto L166;
        StringBuilder r32 = new StringBuilder(String.valueOf(r02).length() + 36);     // Catch: Throwable -> L13
        r32.append("VersionPolicy returned invalid code:");     // Catch: Throwable -> L13
        r32.append(r02);     // Catch: Throwable -> L13
        throw new b(r32.toString());     // Catch: Throwable -> L13
    L166:
        int r04 = r9.f3451b;     // Catch: Throwable -> L13 b -> L129
        monitor-enter(f.class);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L114:
        th = th;
    L120:
        monitor-exit(f.class);     // Catch: Throwable -> L119
        throw th;     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L35:
        if (d(r28) == false) goto L118;
        Boolean r42 = f3455d;     // Catch: Throwable -> L114
        monitor-exit(f.class);     // Catch: Throwable -> L114
        if (r42 == null) goto L113;
        if (r42.booleanValue() == false) goto L84;
        StringBuilder r10 = new StringBuilder((r30.length() + 40) + String.valueOf(r04).length());     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r10.append("Selected remote version of ");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r10.append(r30);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r10.append(", version >= ");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r10.append(r04);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        Log.i("DynamiteModule", r10.toString());     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        monitor-enter(f.class);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        m r53 = f3462m;     // Catch: Throwable -> L81
        monitor-exit(f.class);     // Catch: Throwable -> L81
        if (r53 == null) goto L80;
        j r24 = (j) r13.get();     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        if (r24 == null) goto L78;
        if (r24.f3471a == null) goto L78;
        Context r62 = r28.getApplicationContext();     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        Cursor r25 = r24.f3471a;     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        new J2.b(null);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        monitor-enter(f.class);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L74:
        th = move-exception;
        throw th;     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L53:
        if (g < 2) goto L55;
        boolean r11 = true;
    L56:
        monitor-exit(f.class);     // Catch: Throwable -> L74
        if (r11 == false) goto L68;
        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        J2.a r05 = r53.c(new J2.b(r62), r30, r04, new J2.b(r25));     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L69:
        Context r06 = (Context) J2.b.c(r05);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        if (r06 == null) goto L73;
        f r26 = new f(r06);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L137:
        if (r19 != 0) goto L139;
        j.remove();
    L140:
        Cursor r07 = r15.f3471a;
        if (r07 == null) goto L143;
        r07.close();
    L143:
        f3459i.set(r14);
        return r26;
    L139:
        j.set(r8);
        goto L140
    L73:
        throw new b("Failed to get module context");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L68:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r05 = r53.b(new J2.b(r62), r30, r04, new J2.b(r25));     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        goto L69
    L55:
        r11 = false;
    L78:
        throw new b("No result cursor");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L80:
        throw new b("DynamiteLoaderV2 was not cached.");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L81:
        th = move-exception;
        throw th;     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
    L84:
        StringBuilder r102 = new StringBuilder((r30.length() + 40) + String.valueOf(r04).length());     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r102.append("Selected remote version of ");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r102.append(r30);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r102.append(", version >= ");     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r102.append(r04);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        Log.i("DynamiteModule", r102.toString());     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        l r27 = g(r28);     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        if (r27 == null) goto L111;
        Parcel r54 = r27.zzB(6, r27.zza());     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        int r63 = r54.readInt();     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        r54.recycle();     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        if (r63 < 3) goto L102;
        j r43 = (j) r13.get();     // Catch: Throwable -> L62 b -> L64 RemoteException -> L66
        if (r43 == null) goto L100;
        J2.a r08 = r27.g(new J2.b(r28), r30, r04, new J2.b(r43.f3471a));     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L105:
        Object r09 = J2.b.c(r08);     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        if (r09 == null) goto L109;
        r26 = new f((Context) r09);     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        goto L137
    L109:
        throw new b("Failed to load remote module.");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L100:
        throw new b("No cached result cursor holder");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L102:
        if (r63 != 2) goto L104;
        Log.w("DynamiteModule", "IDynamite loader version = 2");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        r08 = r27.c(new J2.b(r28), r30, r04);     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        goto L105
    L104:
        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        r08 = r27.b(new J2.b(r28), r30, r04);     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
        goto L105
    L111:
        throw new b("Failed to create IDynamiteLoader.");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L113:
        throw new b("Failed to determine which loading route to use.");     // Catch: Throwable -> L93 b -> L95 RemoteException -> L97
    L118:
        throw new b("Remote loading disabled");     // Catch: Throwable -> L119
    L119:
        th = th;
    L95:
        e = move-exception;
        throw e;     // Catch: Throwable -> L13 b -> L124
    L97:
        e = e;
    L128:
        throw new b("Failed to load remote module.", e);     // Catch: Throwable -> L13 b -> L124
    L93:
        th = th;
    L123:
        throw new b("Failed to load remote module.", th);     // Catch: Throwable -> L13 b -> L124
    L64:
        e = move-exception;
        throw e;     // Catch: Throwable -> L13 b -> L124
    L66:
        e = e;
    L62:
        th = th;
    L129:
        e = e;
        Context r72 = r28;
    L131:
        String r44 = e.getMessage();     // Catch: Throwable -> L13
        StringBuilder r64 = new StringBuilder(String.valueOf(r44).length() + 30);     // Catch: Throwable -> L13
        r64.append("Failed to load remote module: ");     // Catch: Throwable -> L13
        r64.append(r44);     // Catch: Throwable -> L13
        Log.w("DynamiteModule", r64.toString());     // Catch: Throwable -> L13
        int r210 = r9.f3450a;     // Catch: Throwable -> L13
        if (r210 == 0) goto L146;
        k r45 = new k();     // Catch: Throwable -> L13
        r45.f3472a = r210;     // Catch: Throwable -> L13
        if (r29.g(r72, r30, r45).f3452c != (-1)) goto L146;
        Log.i("DynamiteModule", "Selected local version of ".concat(r30));     // Catch: Throwable -> L13
        r26 = new f(r12);     // Catch: Throwable -> L13
    L146:
        throw new b("Remote load failed. No local fallback found.", e);     // Catch: Throwable -> L13
    L124:
        e = e;
        r72 = r7;
        goto L131
    L17:
        if (r9.f3451b == 0) goto L149;
    L13:
        th = move-exception;
        if (r19 != 0) goto L154;
        j.remove();
    L155:
        Cursor r110 = r15.f3471a;
        if (r110 == null) goto L158;
        r110.close();
    L158:
        f3459i.set(r14);
        throw th;
    L154:
        j.set(r8);
        goto L155
    L161:
        throw new b("null application Context");
    }

    public static int c(Context r13, String r14, boolean r15) {
        monitor-enter(f.class);     // Catch: Throwable -> L68
        Boolean r32 = f3455d;     // Catch: Throwable -> L24
        boolean r42 = true;
        Cursor r6 = null;
        if (r32 == null) goto L152;
    L63:
        monitor-exit(f.class);     // Catch: Throwable -> L24
        if (r32.booleanValue() == true) goto L139;
        l r7 = g(r13);     // Catch: Throwable -> L68
        if (r7 == null) goto L159;
        Parcel r12 = r7.zzB(6, r7.zza());     // Catch: RemoteException -> L83 Throwable -> L126
        int r22 = r12.readInt();     // Catch: RemoteException -> L83 Throwable -> L126
        r12.recycle();     // Catch: RemoteException -> L83 Throwable -> L126
        if (r22 < 3) goto L116;
        ThreadLocal r16 = f3459i;     // Catch: RemoteException -> L83 Throwable -> L126
        j r23 = (j) r16.get();     // Catch: RemoteException -> L83 Throwable -> L126
        if (r23 == null) goto L85;
        Cursor r24 = r23.f3471a;     // Catch: RemoteException -> L83 Throwable -> L126
        if (r24 == null) goto L85;
        return r24.getInt(0);
    L85:
        Cursor r142 = (Cursor) J2.b.c(r7.e(new J2.b(r13), r14, r15, ((Long) j.get()).longValue()));     // Catch: RemoteException -> L83 Throwable -> L126
        if (r142 != null) goto L154;
    L109:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Throwable -> L105 RemoteException -> L107
        if (r142 == null) goto L157;
        r142.close();     // Catch: Throwable -> L68
        return 0;
    L157:
        return 0;
    L154:
    L107:
        RemoteException e6 = e;
        r6 = r142;
    L122:
        String r152 = e6.getMessage();     // Catch: Throwable -> L126
        StringBuilder r25 = new StringBuilder(String.valueOf(r152).length() + 42);     // Catch: Throwable -> L126
        r25.append("Failed to retrieve remote module version: ");     // Catch: Throwable -> L126
        r25.append(r152);     // Catch: Throwable -> L126
        Log.w("DynamiteModule", r25.toString());     // Catch: Throwable -> L126
        if (r6 == null) goto L158;
        r6.close();     // Catch: Throwable -> L68
        return 0;
    L158:
        return 0;
    L105:
        Throwable th = th;
        r6 = r142;
    L128:
        if (r6 == null) goto L130;
        r6.close();     // Catch: Throwable -> L68
    L130:
        throw th;     // Catch: Throwable -> L68
    L88:
        if (r142.moveToFirst() == false) goto L109;
        int r153 = r142.getInt(0);     // Catch: Throwable -> L105 RemoteException -> L107
        if (r153 <= 0) goto L101;
        j r17 = (j) r16.get();     // Catch: Throwable -> L105 RemoteException -> L107
        if (r17 != null) goto L95;
    L98:
        r42 = false;
    L99:
        if (r42 == false) goto L101;
    L102:
        if (r6 == null) goto L156;
        r6.close();     // Catch: Throwable -> L68
    L156:
        return r153;
    L95:
        if (r17.f3471a != null) goto L98;
        r17.f3471a = r142;     // Catch: Throwable -> L105 RemoteException -> L107
    L101:
        r6 = r142;
        goto L102
    L116:
        if (r22 != 2) goto L118;
        Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");     // Catch: RemoteException -> L83 Throwable -> L126
        J2.b r18 = new J2.b(r13);     // Catch: RemoteException -> L83 Throwable -> L126
        Parcel r26 = r7.zza();     // Catch: RemoteException -> L83 Throwable -> L126
        zzc.zze(r26, r18);     // Catch: RemoteException -> L83 Throwable -> L126
        r26.writeString(r14);     // Catch: RemoteException -> L83 Throwable -> L126
        r26.writeInt(r15 ? 1 : 0);     // Catch: RemoteException -> L83 Throwable -> L126
        Parcel r143 = r7.zzB(5, r26);     // Catch: RemoteException -> L83 Throwable -> L126
        r153 = r143.readInt();     // Catch: RemoteException -> L83 Throwable -> L126
        r143.recycle();     // Catch: RemoteException -> L83 Throwable -> L126
        goto L156
    L118:
        Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");     // Catch: RemoteException -> L83 Throwable -> L126
        J2.b r27 = new J2.b(r13);     // Catch: RemoteException -> L83 Throwable -> L126
        Parcel r33 = r7.zza();     // Catch: RemoteException -> L83 Throwable -> L126
        zzc.zze(r33, r27);     // Catch: RemoteException -> L83 Throwable -> L126
        r33.writeString(r14);     // Catch: RemoteException -> L83 Throwable -> L126
        r33.writeInt(r15 ? 1 : 0);     // Catch: RemoteException -> L83 Throwable -> L126
        Parcel r144 = r7.zzB(3, r33);     // Catch: RemoteException -> L83 Throwable -> L126
        r153 = r144.readInt();     // Catch: RemoteException -> L83 Throwable -> L126
        r144.recycle();     // Catch: RemoteException -> L83 Throwable -> L126
    L83:
        e = move-exception;
        e6 = e;
        goto L122
    L159:
        return 0;
    L126:
        th = move-exception;
        th = th;
        goto L128
    L139:
        return e(r13, r14, r15, false);
    L70:
        e = move-exception;
        String r145 = e.getMessage();     // Catch: Throwable -> L68
        StringBuilder r28 = new StringBuilder(String.valueOf(r145).length() + 42);     // Catch: Throwable -> L68
        r28.append("Failed to retrieve remote module version: ");     // Catch: Throwable -> L68
        r28.append(r145);     // Catch: Throwable -> L68
        Log.w("DynamiteModule", r28.toString());     // Catch: Throwable -> L68
        return 0;
    L152:
        Field r34 = r13.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");     // Catch: Throwable -> L24 Throwable -> L56 IllegalAccessException -> L58 ClassNotFoundException -> L60
        Class<?> r72 = r34.getDeclaringClass();     // Catch: Throwable -> L24 Throwable -> L56 IllegalAccessException -> L58 ClassNotFoundException -> L60
        monitor-enter(r72);     // Catch: Throwable -> L24 Throwable -> L56 IllegalAccessException -> L58 ClassNotFoundException -> L60
        ClassLoader r8 = (ClassLoader) r34.get(null);     // Catch: Throwable -> L14
        if (r8 != ClassLoader.getSystemClassLoader()) goto L16;
        r32 = Boolean.FALSE;     // Catch: Throwable -> L14
    L52:
        monitor-exit(r72);     // Catch: Throwable -> L14
    L62:
        f3455d = r32;     // Catch: Throwable -> L24
        goto L63
    L16:
        if (r8 == null) goto L20;
        f(r8);     // Catch: Throwable -> L14 b -> L138
    L18:
        r32 = Boolean.TRUE;     // Catch: Throwable -> L14
        goto L52
    L20:
        if (d(r13) == true) goto L27;
        monitor-exit(r72);     // Catch: Throwable -> L14
        monitor-exit(f.class);     // Catch: Throwable -> L24
        return 0;
    L27:
        if (f3457f == true) goto L51;
        Boolean r82 = Boolean.TRUE;     // Catch: Throwable -> L14
        if (r82.equals(null) == true) goto L51;
        int r9 = e(r13, r14, r15, true);     // Catch: Throwable -> L14 b -> L50
        String r10 = f3456e;     // Catch: Throwable -> L14 b -> L50
        if (r10 != null) goto L34;
    L47:
        monitor-exit(r72);     // Catch: Throwable -> L14
        monitor-exit(f.class);     // Catch: Throwable -> L24
        return r9;
    L34:
        if (r10.isEmpty() == true) goto L47;
        ClassLoader r102 = h.X();     // Catch: Throwable -> L14 b -> L50
        if (r102 == null) goto L40;
    L43:
        f(r102);     // Catch: Throwable -> L14 b -> L50
        r34.set(null, r102);     // Catch: Throwable -> L14 b -> L50
        f3455d = r82;     // Catch: Throwable -> L14 b -> L50
        monitor-exit(r72);     // Catch: Throwable -> L14
        monitor-exit(f.class);     // Catch: Throwable -> L24
        return r9;
    L40:
        if (Build.VERSION.SDK_INT < 29) goto L42;
        a.b();     // Catch: Throwable -> L14 b -> L50
        String r103 = f3456e;     // Catch: Throwable -> L14 b -> L50
        I.g(r103);     // Catch: Throwable -> L14 b -> L50
        r102 = a.a(ClassLoader.getSystemClassLoader(), r103);     // Catch: Throwable -> L14 b -> L50
        goto L43
    L42:
        String r11 = f3456e;     // Catch: Throwable -> L14 b -> L50
        I.g(r11);     // Catch: Throwable -> L14 b -> L50
        r102 = new i(r11, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14 b -> L50
    L50:
        r34.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14
        r32 = Boolean.FALSE;     // Catch: Throwable -> L14
    L51:
        r34.set(null, ClassLoader.getSystemClassLoader());     // Catch: Throwable -> L14
        r32 = Boolean.FALSE;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24 Throwable -> L56 IllegalAccessException -> L58 ClassNotFoundException -> L60
    L56:
        e = move-exception;
        String r35 = e.toString();     // Catch: Throwable -> L24
        StringBuilder r92 = new StringBuilder(r35.length() + 30);     // Catch: Throwable -> L24
        r92.append("Failed to load module via V2: ");     // Catch: Throwable -> L24
        r92.append(r35);     // Catch: Throwable -> L24
        Log.w("DynamiteModule", r92.toString());     // Catch: Throwable -> L24
        r32 = Boolean.FALSE;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L68
    L68:
        th = move-exception;
        I.g(r13);     // Catch: Exception -> L135
    L137:
        throw th;
    L135:
        e = move-exception;
        Log.e("CrashUtils", "Error adding exception to DropBox!", e);
        goto L137
    }

    public static boolean d(Context r6) {
        Boolean r02 = Boolean.TRUE;
        if (r02.equals(null) == false) goto L6;
        return true;
    L6:
        if (r02.equals(f3458h) == false) goto L8;
        return true;
    L8:
        boolean r32 = false;
        if (f3458h != null) goto L27;
        PackageManager r03 = r6.getPackageManager();
        if (Build.VERSION.SDK_INT < 29) goto L13;
        int r42 = 268435456;
    L14:
        ProviderInfo r04 = r03.resolveContentProvider("com.google.android.gms.chimera", r42);
        if (com.google.android.gms.common.d.getInstance().isGooglePlayServicesAvailable(r6, 10000000) != 0) goto L20;
        if (r04 == null) goto L20;
        if ("com.google.android.gms".equals(r04.packageName) == false) goto L20;
        r32 = true;
    L20:
        f3458h = Boolean.valueOf(r32);
        if (r32 == false) goto L27;
        ApplicationInfo r62 = r04.applicationInfo;
        if (r62 == null) goto L27;
        if ((r62.flags & 129) != 0) goto L27;
        Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
        f3457f = true;
        goto L27
    L13:
        r42 = 0;
    L27:
        if (r32 == true) goto L29;
        Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
    L29:
        return r32;
    }

    public static int e(Context r15, String r16, boolean r17, boolean r18) {
        MatrixCursor r22 = null;
        long r32 = ((Long) j.get()).longValue();     // Catch: Throwable -> L98 Exception -> L100
        String r02 = "api_force_staging";
        boolean r6 = true;
        if (true == r17) goto L6;
        r02 = "api";
    L6:
        Uri r8 = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(r02).appendPath(r16).appendQueryParameter("requestStartUptime", String.valueOf(r32)).build();     // Catch: Throwable -> L98 Exception -> L100
        ContentProviderClient r33 = r15.getContentResolver().acquireUnstableContentProviderClient(r8);     // Catch: Throwable -> L98 Exception -> L100
        boolean r42 = false;
        if (r33 != null) goto L125;
    L9:
        MatrixCursor r9 = null;
    L55:
        if (r9 != null) goto L124;
    L105:
        Log.w("DynamiteModule", "Failed to retrieve remote module version.");     // Catch: Throwable -> L89 Exception -> L91
        throw new b("Failed to connect to dynamite module ContentResolver.");     // Catch: Throwable -> L89 Exception -> L91
    L124:
    L91:
        e = e;
    L110:
        if ((e instanceof b) == true) goto L113;
        String r43 = e.getMessage();     // Catch: Throwable -> L98
        StringBuilder r62 = new StringBuilder(String.valueOf(r43).length() + 25);     // Catch: Throwable -> L98
        r62.append("V2 version check failed: ");     // Catch: Throwable -> L98
        r62.append(r43);     // Catch: Throwable -> L98
        throw new b(r62.toString(), e);     // Catch: Throwable -> L98
    L113:
        throw e;     // Catch: Throwable -> L98
    L89:
        th = th;
        r22 = r9;
    L114:
        if (r22 == null) goto L116;
        r22.close();
    L116:
        throw th;
    L57:
        if (r9.moveToFirst() == false) goto L105;
        int r03 = r9.getInt(0);     // Catch: Throwable -> L89 Exception -> L91
        if (r03 > 0) goto L61;
    L86:
        r22 = r9;
    L93:
        if (r18 == false) goto L102;
        if (r42 == false) goto L102;
        throw new b("forcing fallback to container DynamiteLoader impl");     // Catch: Throwable -> L98 Exception -> L100
    L102:
        if (r22 == null) goto L104;
        r22.close();
    L104:
        return r03;
    L61:
        monitor-enter(f.class);     // Catch: Throwable -> L89 Exception -> L91
        f3456e = r9.getString(2);     // Catch: Throwable -> L65
        int r52 = r9.getColumnIndex("loaderVersion");     // Catch: Throwable -> L65
        if (r52 < 0) goto L67;
        g = r9.getInt(r52);     // Catch: Throwable -> L65
    L67:
        int r53 = r9.getColumnIndex("disableStandaloneDynamiteLoader2");     // Catch: Throwable -> L65
        if (r53 >= 0) goto L70;
        boolean r54 = false;
    L75:
        monitor-exit(f.class);     // Catch: Throwable -> L65
        j r34 = (j) f3459i.get();     // Catch: Throwable -> L89 Exception -> L91
        if (r34 != null) goto L79;
    L82:
        r6 = false;
    L83:
        r42 = r54;
        if (r6 == false) goto L86;
    L79:
        if (r34.f3471a != null) goto L82;
        r34.f3471a = r9;     // Catch: Throwable -> L89 Exception -> L91
        goto L83
    L70:
        if (r9.getInt(r53) == 0) goto L72;
        r54 = true;
    L73:
        f3457f = r54;     // Catch: Throwable -> L65
        goto L75
    L72:
        r54 = false;
    L65:
        th = move-exception;
        throw th;     // Catch: Throwable -> L89 Exception -> L91
    L125:
        Cursor r7 = r33.query(r8, null, null, null, null);     // Catch: RemoteException -> L117 Throwable -> L45
        if (r7 == null) goto L13;
        int r04 = r7.getCount();     // Catch: Throwable -> L30
        int r82 = r7.getColumnCount();     // Catch: Throwable -> L30
        r9 = new MatrixCursor(r7.getColumnNames(), r04);     // Catch: Throwable -> L30
        int r10 = 0;
    L16:
        if (r10 >= r04) goto L42;
        if (r7.moveToPosition(r10) == false) goto L41;
        Object[] r11 = new Object[r82];     // Catch: Throwable -> L30
        int r12 = 0;
    L20:
        if (r12 >= r82) goto L39;
        int r13 = r7.getType(r12);     // Catch: Throwable -> L30
        if (r13 == 0) goto L37;
        if (r13 == 1) goto L36;
        if (r13 != 2) goto L26;
        r11[r12] = Double.valueOf(r7.getDouble(r12));     // Catch: Throwable -> L30
    L38:
        r12 = r12 + 1;     // Catch: Throwable -> L30
        goto L20
    L26:
        if (r13 != 3) goto L28;
        r11[r12] = r7.getString(r12);     // Catch: Throwable -> L30
        goto L38
    L28:
        if (r13 != 4) goto L33;
        r11[r12] = r7.getBlob(r12);     // Catch: Throwable -> L30
        goto L38
    L33:
        throw new RemoteException("Unknown column type");     // Catch: Throwable -> L30
    L36:
        r11[r12] = Long.valueOf(r7.getLong(r12));     // Catch: Throwable -> L30
        goto L38
    L37:
        r11[r12] = null;     // Catch: Throwable -> L30
        goto L38
    L39:
        r9.addRow(r11);     // Catch: Throwable -> L30
        r10 = r10 + 1;     // Catch: Throwable -> L30
        goto L16
    L41:
        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");     // Catch: Throwable -> L30
    L42:
        r7.close();     // Catch: RemoteException -> L117 Throwable -> L45
        r33.release();     // Catch: Throwable -> L98 Exception -> L100
    L30:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L49
        goto L13
    L135:
        throw th;     // Catch: RemoteException -> L117 Throwable -> L45
    L49:
        th = move-exception;
        th.addSuppressed(th);     // Catch: RemoteException -> L117 Throwable -> L45
        throw th;     // Catch: RemoteException -> L117 Throwable -> L45
    L45:
        th = move-exception;
        r33.release();     // Catch: Throwable -> L98 Exception -> L100
        throw th;     // Catch: Throwable -> L98 Exception -> L100
    L13:
        r33.release();     // Catch: Throwable -> L98 Exception -> L100
    L98:
        th = th;
    L100:
        e = e;
        goto L110
    }

    public static void f(ClassLoader r32) {
        IBinder r33 = (IBinder) r32.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        if (r33 != null) goto L6;
        m r34 = null;
    L20:
        f3462m = r34;     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        return;
    L6:
        IInterface r12 = r33.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        if ((r12 instanceof m) == false) goto L19;
        r34 = (m) r12;     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
        goto L20
    L19:
        r34 = new m(r33, "com.google.android.gms.dynamite.IDynamiteLoaderV2");     // Catch: NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
    L17:
        e = e;
    L23:
        throw new b("Failed to instantiate dynamite loader", e);
    L15:
        e = e;
    L13:
        e = e;
    L9:
        e = e;
    L11:
        e = e;
        goto L23
    }

    public static l g(Context r6) {
        monitor-enter(f.class);
        l r22 = f3461l;     // Catch: Throwable -> L8
        if (r22 == null) goto L29;
        monitor-exit(f.class);     // Catch: Throwable -> L8
        return r22;
    L29:
        IBinder r62 = (IBinder) r6.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();     // Catch: Throwable -> L8 Exception -> L17
        if (r62 != null) goto L14;
        l r32 = null;
    L20:
        if (r32 == null) goto L25;
        f3461l = r32;     // Catch: Throwable -> L8 Exception -> L17
        monitor-exit(f.class);     // Catch: Throwable -> L8
        return r32;
    L25:
        monitor-exit(f.class);     // Catch: Throwable -> L8
        return null;
    L14:
        IInterface r33 = r62.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");     // Catch: Throwable -> L8 Exception -> L17
        if ((r33 instanceof l) == false) goto L19;
        r32 = (l) r33;     // Catch: Throwable -> L8 Exception -> L17
        goto L20
    L19:
        r32 = new l(r62, "com.google.android.gms.dynamite.IDynamiteLoader");     // Catch: Throwable -> L8 Exception -> L17
    L17:
        e = move-exception;
        String r63 = e.getMessage();     // Catch: Throwable -> L8
        StringBuilder r52 = new StringBuilder(String.valueOf(r63).length() + 45);     // Catch: Throwable -> L8
        r52.append("Failed to load IDynamiteLoader from GmsCore: ");     // Catch: Throwable -> L8
        r52.append(r63);     // Catch: Throwable -> L8
        Log.e("DynamiteModule", r52.toString());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
