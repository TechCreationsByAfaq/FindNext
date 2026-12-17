package androidx.core.app;

import Z1.a;
import Z1.b;
import Z1.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
    }

    public static RemoteActionCompat read(a r52) {
        RemoteActionCompat r02 = new RemoteActionCompat();
        c r12 = r02.f9102a;
        boolean r22 = true;
        if (r52.e(1) == false) goto L6;
        r12 = r52.g();
    L6:
        r02.f9102a = (IconCompat) r12;
        CharSequence r13 = r02.f9103b;
        if (r52.e(2) == false) goto L10;
        r13 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) r52).f7606e);
    L10:
        r02.f9103b = r13;
        CharSequence r14 = r02.f9104c;
        if (r52.e(3) == false) goto L14;
        r14 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) r52).f7606e);
    L14:
        r02.f9104c = r14;
        r02.f9105d = (PendingIntent) r52.f(r02.f9105d, 4);
        boolean r15 = r02.f9106e;
        if (r52.e(5) == true) goto L18;
    L21:
        r02.f9106e = r15;
        boolean r16 = r02.f9107f;
        if (r52.e(6) == true) goto L25;
    L29:
        r02.f9107f = r16;
        return r02;
    L25:
        if (((b) r52).f7606e.readInt() != 0) goto L28;
        r22 = false;
    L28:
        r16 = r22;
        goto L29
    L18:
        if (((b) r52).f7606e.readInt() == 0) goto L20;
        r15 = true;
        goto L21
    L20:
        r15 = false;
        goto L21
    }

    public static void write(RemoteActionCompat r42, a r52) {
        r52.getClass();
        IconCompat r02 = r42.f9102a;
        r52.h(1);
        r52.i(r02);
        CharSequence r03 = r42.f9103b;
        r52.h(2);
        Parcel r12 = ((b) r52).f7606e;
        TextUtils.writeToParcel(r03, r12, 0);
        CharSequence r04 = r42.f9104c;
        r52.h(3);
        TextUtils.writeToParcel(r04, r12, 0);
        PendingIntent r05 = r42.f9105d;
        r52.h(4);
        r12.writeParcelable(r05, 0);
        boolean r06 = r42.f9106e;
        r52.h(5);
        r12.writeInt(r06 ? 1 : 0);
        boolean r43 = r42.f9107f;
        r52.h(6);
        r12.writeInt(r43 ? 1 : 0);
    }
}
