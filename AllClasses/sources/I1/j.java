package I1;

import B.O;
import T3.A;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import r.C1597f;

/* loaded from: classes.dex */
public final class j {
    public static final Object j = null;

    /* renamed from: k, reason: collision with root package name */
    public static volatile j f2944k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f2945a;

    /* renamed from: b, reason: collision with root package name */
    public final C1597f f2946b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f2947c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f2948d;

    /* renamed from: e, reason: collision with root package name */
    public final f f2949e;

    /* renamed from: f, reason: collision with root package name */
    public final i f2950f;
    public final Z3.a g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2951h;

    /* renamed from: i, reason: collision with root package name */
    public final d f2952i;

    static {
        j = new Object();
    }

    public j(s r6) {
        ReentrantReadWriteLock r02 = new ReentrantReadWriteLock();
        this.f2945a = r02;
        this.f2947c = 3;
        i r12 = r6.f2975a;
        this.f2950f = r12;
        int r22 = r6.f2976b;
        this.f2951h = r22;
        this.f2952i = r6.f2977c;
        this.f2948d = new Handler(Looper.getMainLooper());
        this.f2946b = new C1597f(0);
        this.g = new Z3.a(1);
        f r62 = new f(this);
        this.f2949e = r62;
        r02.writeLock().lock();
        if (r22 == 0) goto L16;
    L9:
        r02.writeLock().unlock();
        if (b() != 0) goto L20;
        r12.a(new e(r62));     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        e(th);
        return;
    L20:
        return;
    L16:
        this.f2947c = 0;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        this.f2945a.writeLock().unlock();
        throw th;
    }

    public static j a() {
        Object r02 = j;
        monitor-enter(r02);
        j r12 = f2944k;     // Catch: Throwable -> L12
        if (r12 == null) goto L7;
        boolean r22 = true;
    L9:
        if (r22 == false) goto L15;
        monitor-exit(r02);     // Catch: Throwable -> L12
        return r12;
    L15:
        throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");     // Catch: Throwable -> L12
    L7:
        r22 = false;
    L12:
        th = move-exception;
        throw th;
    }

    public static boolean c() {
        if (f2944k == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final int b() {
        this.f2945a.readLock().lock();
        int r02 = this.f2947c;     // Catch: Throwable -> L6
        this.f2945a.readLock().unlock();
        return r02;
    L6:
        th = move-exception;
        this.f2945a.readLock().unlock();
        throw th;
    }

    public final void d() {
        if (this.f2951h != 1) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L26;
        if (b() != 1) goto L10;
        return;
    L10:
        this.f2945a.writeLock().lock();
    L22:
        th = move-exception;
        this.f2945a.writeLock().unlock();
        throw th;
    L12:
        if (this.f2947c != 0) goto L15;
        this.f2945a.writeLock().unlock();
        return;
    L15:
        this.f2947c = 0;     // Catch: Throwable -> L22
        this.f2945a.writeLock().unlock();
        f r03 = this.f2949e;
        j r12 = r03.f2938a;
        r12.f2950f.a(new e(r03));     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        r12.e(th);
        return;
    L26:
        throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    L5:
        r02 = false;
        goto L6
    }

    public final void e(Throwable r52) {
        ArrayList r02 = new ArrayList();
        this.f2945a.writeLock().lock();
        this.f2947c = 2;     // Catch: Throwable -> L6
        r02.addAll(this.f2946b);     // Catch: Throwable -> L6
        this.f2946b.clear();     // Catch: Throwable -> L6
        this.f2945a.writeLock().unlock();
        this.f2948d.post(new h(r02, this.f2947c, r52));
        return;
    L6:
        th = move-exception;
        this.f2945a.writeLock().unlock();
        throw th;
    }

    public final CharSequence f(int r12, int r13, int r14, CharSequence r15) {
        int r16 = 0;
        if (b() != 1) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L82;
        if (r12 < 0) goto L80;
        if (r13 < 0) goto L78;
        if (r12 > r13) goto L11;
        boolean r03 = true;
    L12:
        A.o("start should be <= than end", r03);
        z r04 = null;
        if (r15 != null) goto L16;
        return null;
    L16:
        if (r12 > r15.length()) goto L18;
        boolean r32 = true;
    L19:
        A.o("start should be < than charSequence length", r32);
        if (r13 > r15.length()) goto L22;
        boolean r33 = true;
    L23:
        A.o("end should be < than charSequence length", r33);
        if (r15.length() == 0) goto L76;
        if (r12 == r13) goto L76;
        if (r14 == 1) goto L29;
        boolean r9 = false;
    L30:
        O r42 = this.f2949e.f2939b;
        r42.getClass();
        boolean r142 = r15 instanceof v;
        if (r142 == false) goto L34;
        ((v) r15).a();
    L34:
        if (r142 == false) goto L83;
    L45:
        r04 = new z((Spannable) r15);     // Catch: Throwable -> L43
    L46:
        if (r04 == null) goto L57;
        x[] r22 = (x[]) r04.f2994b.getSpans(r12, r13, x.class);     // Catch: Throwable -> L43
        if (r22 == null) goto L57;
        if (r22.length <= 0) goto L57;
        int r34 = r22.length;     // Catch: Throwable -> L43
    L52:
        if (r16 >= r34) goto L57;
        x r52 = r22[r16];     // Catch: Throwable -> L43
        int r6 = r04.f2994b.getSpanStart(r52);     // Catch: Throwable -> L43
        int r7 = r04.f2994b.getSpanEnd(r52);     // Catch: Throwable -> L43
        if (r6 == r13) goto L56;
        r04.removeSpan(r52);     // Catch: Throwable -> L43
    L56:
        r12 = Math.min(r6, r12);     // Catch: Throwable -> L43
        r13 = Math.max(r7, r13);     // Catch: Throwable -> L43
        r16 = r16 + 1;     // Catch: Throwable -> L43
    L57:
        int r62 = r12;
        int r72 = r13;
        if (r62 != r72) goto L60;
    L70:
        if (r142 == false) goto L90;
    L69:
        ((v) r15).b();
        return r15;
    L90:
        return r15;
    L60:
        if (r62 >= r15.length()) goto L70;
        z r122 = (z) r42.I(r15, r62, r72, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, r9, new I.v(13, r04, (Z3.a) r42.f318b));     // Catch: Throwable -> L43
        if (r122 == null) goto L68;
        Spannable r123 = r122.f2994b;     // Catch: Throwable -> L43
        if (r142 == false) goto L72;
        ((v) r15).b();
    L72:
        return r123;
    L43:
        th = move-exception;
        if (r142 == false) goto L75;
        ((v) r15).b();
    L75:
        throw th;
    L68:
        if (r142 == true) goto L69;
        return r15;
    L83:
        if ((r15 instanceof Spannable) == true) goto L45;
        if ((r15 instanceof Spanned) == false) goto L46;
        if (((Spanned) r15).nextSpanTransition(r12 - 1, r13 + 1, x.class) > r13) goto L46;
        r04 = new z();     // Catch: Throwable -> L43
        r04.f2993a = false;     // Catch: Throwable -> L43
        r04.f2994b = new SpannableString(r15);     // Catch: Throwable -> L43
        goto L46
    L29:
        r9 = true;
    L76:
        return r15;
    L22:
        r33 = false;
        goto L23
    L18:
        r32 = false;
        goto L19
    L11:
        r03 = false;
        goto L12
    L78:
        throw new IllegalArgumentException("end cannot be negative");
    L80:
        throw new IllegalArgumentException("start cannot be negative");
    L82:
        throw new IllegalStateException("Not initialized yet");
    L5:
        r02 = false;
        goto L6
    }

    public final void g(g r6) {
        A.q(r6, "initCallback cannot be null");
        this.f2945a.writeLock().lock();
    L9:
        th = move-exception;
        this.f2945a.writeLock().unlock();
        throw th;
    L4:
        if (this.f2947c != 1) goto L6;
    L11:
        this.f2948d.post(new h(Arrays.asList(new g[]{r6}), this.f2947c, null));     // Catch: Throwable -> L9
    L12:
        this.f2945a.writeLock().unlock();
        return;
    L6:
        if (this.f2947c == 2) goto L11;
        this.f2946b.add(r6);     // Catch: Throwable -> L9
        goto L12
    }

    public final void h(EditorInfo r7) {
        if (b() != 1) goto L15;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.extras != null) goto L9;
        r7.extras = new Bundle();
    L9:
        f r02 = this.f2949e;
        r02.getClass();
        Bundle r12 = r7.extras;
        J1.b r22 = (J1.b) r02.f2940c.f649c;
        int r32 = r22.a(4);
        if (r32 == 0) goto L12;
        int r23 = ((ByteBuffer) r22.f3110d).getInt(r32 + r22.f3107a);
    L13:
        r12.putInt("android.support.text.emoji.emojiCompat_metadataVersion", r23);
        Bundle r72 = r7.extras;
        r02.f2938a.getClass();
        r72.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        return;
    L12:
        r23 = 0;
        goto L13
    }
}
