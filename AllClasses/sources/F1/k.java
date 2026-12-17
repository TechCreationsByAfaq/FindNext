package f1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import c5.p0;
import java.util.ArrayList;
import java.util.Iterator;
import k1.AbstractC1249c;
import r.C1597f;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11913a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f11914b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11915c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f11916d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f11917e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f11918f;
    public PendingIntent g;

    /* renamed from: h, reason: collision with root package name */
    public int f11919h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f11920i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public p0 f11921k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11922l;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f11923m;

    /* renamed from: n, reason: collision with root package name */
    public String f11924n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11925o;

    /* renamed from: p, reason: collision with root package name */
    public final Notification f11926p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f11927q;

    public k(Context r42, String r52) {
        this.f11914b = new ArrayList();
        this.f11915c = new ArrayList();
        this.f11916d = new ArrayList();
        this.f11920i = true;
        this.f11922l = false;
        Notification r22 = new Notification();
        this.f11926p = r22;
        this.f11913a = r42;
        this.f11924n = r52;
        r22.when = System.currentTimeMillis();
        r22.audioStreamType = -1;
        this.f11919h = 0;
        this.f11927q = new ArrayList();
        this.f11925o = true;
    }

    public static CharSequence b(String r22) {
        if (r22 != null) goto L5;
        return r22;
    L5:
        if (r22.length() > 5120) goto L7;
        return r22;
    L7:
        return r22.subSequence(0, 5120);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, long[]] */
    public final Notification a() {
        new ArrayList();
        Bundle r12 = new Bundle();
        Context r22 = this.f11913a;
        if (Build.VERSION.SDK_INT < 26) goto L5;
        Notification.Builder r23 = p.a(r22, this.f11924n);
    L6:
        Notification r32 = this.f11926p;
        Notification.Builder r52 = r23.setWhen(r32.when).setSmallIcon(r32.icon, r32.iconLevel).setContent(r32.contentView).setTicker(r32.tickerText, null).setVibrate(r32.vibrate).setLights(r32.ledARGB, r32.ledOnMS, r32.ledOffMS);
        boolean r8 = true;
        if ((r32.flags & 2) == 0) goto L9;
        boolean r6 = true;
    L10:
        Notification.Builder r53 = r52.setOngoing(r6);
        if ((r32.flags & 8) == 0) goto L13;
        boolean r62 = true;
    L14:
        Notification.Builder r54 = r53.setOnlyAlertOnce(r62);
        if ((r32.flags & 16) == 0) goto L17;
        boolean r63 = true;
    L18:
        Notification.Builder r55 = r54.setAutoCancel(r63).setDefaults(r32.defaults).setContentTitle(this.f11917e).setContentText(this.f11918f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(r32.deleteIntent);
        if ((r32.flags & 128) != 0) goto L22;
        r8 = false;
    L22:
        r55.setFullScreenIntent(null, r8).setNumber(0).setProgress(0, 0, false);
        n.b(r23, null);
        r23.setSubText(null).setUsesChronometer(this.j).setPriority(this.f11919h);
        Iterator r56 = this.f11914b.iterator();
    L24:
        if (r56.hasNext() == false) goto L50;
        j r64 = (j) r56.next();
        if (r64.f11908b != null) goto L30;
        int r13 = r64.f11911e;
        if (r13 == 0) goto L30;
        r64.f11908b = IconCompat.b(r13);
    L30:
        IconCompat r132 = r64.f11908b;
        if (r132 == null) goto L33;
        Icon r133 = AbstractC1249c.c(r132, null);
    L34:
        Notification.Action.Builder r134 = n.a(r133, r64.f11912f, r64.g);
        Bundle r14 = r64.f11907a;
        if (r14 == null) goto L37;
        Bundle r15 = new Bundle(r14);
    L38:
        boolean r142 = r64.f11909c;
        r15.putBoolean("android.support.allowGeneratedReplies", r142);
        int r122 = Build.VERSION.SDK_INT;
        if (r122 < 24) goto L41;
        o.a(r134, r142);
    L41:
        r15.putInt("android.support.action.semanticAction", 0);
        if (r122 < 28) goto L44;
        q.b(r134, 0);
    L44:
        if (r122 < 29) goto L47;
        r.c(r134, false);
    L47:
        if (r122 < 31) goto L49;
        s.a(r134, false);
    L49:
        r15.putBoolean("android.support.action.showsUserInterface", r64.f11910d);
        l.b(r134, r15);
        l.a(r23, l.d(r134));
        goto L24
    L37:
        r15 = new Bundle();
        goto L38
    L33:
        r133 = null;
        goto L34
    L50:
        Bundle r57 = this.f11923m;
        if (r57 == null) goto L53;
        r12.putAll(r57);
    L53:
        int r58 = Build.VERSION.SDK_INT;
        r23.setShowWhen(this.f11920i);
        l.i(r23, this.f11922l);
        l.g(r23, null);
        l.j(r23, null);
        l.h(r23, false);
        m.b(r23, null);
        m.c(r23, 0);
        m.f(r23, 0);
        m.d(r23, null);
        m.e(r23, r32.sound, r32.audioAttributes);
        ArrayList r33 = this.f11927q;
        ArrayList r65 = this.f11915c;
        if (r58 >= 28) goto L66;
        if (r65 != null) goto L57;
        ArrayList r59 = null;
    L59:
        if (r59 == null) goto L66;
        if (r33 != null) goto L63;
        r33 = r59;
        goto L66
    L63:
        C1597f r135 = new C1597f(r33.size() + r59.size());
        r135.addAll(r59);
        r135.addAll(r33);
        r33 = new ArrayList(r135);
        goto L66
    L57:
        r59 = new ArrayList(r65.size());
        Iterator r136 = r65.iterator();
        if (r136.hasNext() == false) goto L59;
        throw S0.r.o(r136);
    L66:
        if (r33 != null) goto L68;
    L73:
        ArrayList r34 = this.f11916d;
        if (r34.size() > 0) goto L76;
    L102:
        int r35 = Build.VERSION.SDK_INT;
        if (r35 < 24) goto L106;
        r23.setExtras(this.f11923m);
        ?? r42 = 0;
        o.e(r23, null);
    L107:
        if (r35 < 26) goto L112;
        p.b(r23, 0);
        p.e(r23, r42);
        p.f(r23, r42);
        p.g(r23, 0);
        p.d(r23, 0);
        if (TextUtils.isEmpty(this.f11924n) == true) goto L112;
        r23.setSound(r42).setDefaults(0).setLights(0, 0, 0).setVibrate(r42);
    L112:
        if (r35 < 28) goto L118;
        Iterator r43 = r65.iterator();
        if (r43.hasNext() == false) goto L118;
        throw S0.r.o(r43);
    L118:
        if (r35 < 29) goto L120;
        r.a(r23, this.f11925o);
        CharSequence r36 = null;
        r.b(r23, null);
    L121:
        p0 r44 = this.f11921k;
        if (r44 == null) goto L124;
        new Notification.BigTextStyle(r23).setBigContentTitle(r36).bigText((CharSequence) r44.f10033c);
    L124:
        int r37 = Build.VERSION.SDK_INT;
        if (r37 < 26) goto L128;
        Notification r16 = r23.build();
    L131:
        if (r44 == null) goto L133;
        this.f11921k.getClass();
    L133:
        if (r44 == null) goto L137;
        Bundle r24 = r16.extras;
        if (r24 == null) goto L137;
        r24.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
    L137:
        return r16;
    L128:
        if (r37 < 24) goto L130;
        r16 = r23.build();
        goto L131
    L130:
        r23.setExtras(r12);
        r16 = r23.build();
        goto L131
    L120:
        r36 = null;
        goto L121
    L106:
        r42 = 0;
        goto L107
    L76:
        if (this.f11923m != null) goto L78;
        this.f11923m = new Bundle();
    L78:
        Bundle r510 = this.f11923m.getBundle("android.car.EXTENSIONS");
        if (r510 != null) goto L81;
        r510 = new Bundle();
    L81:
        Bundle r143 = new Bundle(r510);
        Bundle r152 = new Bundle();
        int r10 = 0;
    L83:
        if (r10 >= r34.size()) goto L98;
        String r11 = Integer.toString(r10);
        j r45 = (j) r34.get(r10);
        Bundle r82 = new Bundle();
        if (r45.f11908b != null) goto L89;
        int r9 = r45.f11911e;
        if (r9 == 0) goto L89;
        r45.f11908b = IconCompat.b(r9);
    L89:
        IconCompat r92 = r45.f11908b;
        if (r92 == null) goto L92;
        int r93 = r92.c();
    L93:
        r82.putInt("icon", r93);
        r82.putCharSequence("title", r45.f11912f);
        r82.putParcelable("actionIntent", r45.g);
        Bundle r7 = r45.f11907a;
        if (r7 == null) goto L96;
        Bundle r94 = new Bundle(r7);
    L97:
        r94.putBoolean("android.support.allowGeneratedReplies", r45.f11909c);
        r82.putBundle("extras", r94);
        r82.putParcelableArray("remoteInputs", null);
        r82.putBoolean("showsUserInterface", r45.f11910d);
        r82.putInt("semanticAction", 0);
        r152.putBundle(r11, r82);
        r10 = r10 + 1;
        goto L83
    L96:
        r94 = new Bundle();
        goto L97
    L92:
        r93 = 0;
        goto L93
    L98:
        r510.putBundle("invisible_actions", r152);
        r143.putBundle("invisible_actions", r152);
        if (this.f11923m != null) goto L101;
        this.f11923m = new Bundle();
    L101:
        this.f11923m.putBundle("android.car.EXTENSIONS", r510);
        r12.putBundle("android.car.EXTENSIONS", r143);
        goto L102
    L68:
        if (r33.isEmpty() == true) goto L73;
        Iterator r38 = r33.iterator();
    L71:
        if (r38.hasNext() == false) goto L73;
        m.a(r23, (String) r38.next());
        goto L71
    L17:
        r63 = false;
        goto L18
    L13:
        r62 = false;
        goto L14
    L9:
        r6 = false;
        goto L10
    L5:
        r23 = new Notification.Builder(this.f11913a);
        goto L6
    }

    public final void c(int r32) {
        Notification r02 = this.f11926p;
        r02.flags = r32 | r02.flags;
    }

    public final void d(p0 r22) {
        if (this.f11921k == r22) goto L8;
        this.f11921k = r22;
        if (((k) r22.f10032b) == this) goto L9;
        r22.f10032b = this;
        d(r22);
        return;
    L9:
        return;
    }
}
