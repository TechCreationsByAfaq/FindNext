package androidx.core.graphics.drawable;

import Z1.a;
import Z1.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public IconCompatParcelizer() {
    }

    public static IconCompat read(a r52) {
        IconCompat r02 = new IconCompat();
        int r12 = r02.f9109a;
        if (r52.e(1) == false) goto L6;
        r12 = ((b) r52).f7606e.readInt();
    L6:
        r02.f9109a = r12;
        byte[] r13 = r02.f9111c;
        if (r52.e(2) == false) goto L13;
        Parcel r14 = ((b) r52).f7606e;
        int r32 = r14.readInt();
        if (r32 >= 0) goto L12;
        r13 = null;
        goto L13
    L12:
        byte[] r33 = new byte[r32];
        r14.readByteArray(r33);
        r13 = r33;
    L13:
        r02.f9111c = r13;
        r02.f9112d = r52.f(r02.f9112d, 3);
        int r15 = r02.f9113e;
        if (r52.e(4) == false) goto L17;
        r15 = ((b) r52).f7606e.readInt();
    L17:
        r02.f9113e = r15;
        int r16 = r02.f9114f;
        if (r52.e(5) == false) goto L21;
        r16 = ((b) r52).f7606e.readInt();
    L21:
        r02.f9114f = r16;
        r02.g = (ColorStateList) r52.f(r02.g, 6);
        String r17 = r02.f9116i;
        if (r52.e(7) == false) goto L25;
        r17 = ((b) r52).f7606e.readString();
    L25:
        r02.f9116i = r17;
        String r18 = r02.j;
        if (r52.e(8) == false) goto L29;
        r18 = ((b) r52).f7606e.readString();
    L29:
        r02.j = r18;
        r02.f9115h = PorterDuff.Mode.valueOf(r02.f9116i);
        switch(r02.f9109a) {
            case -1: goto L42;
            case 0: goto L45;
            case 1: goto L38;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L33;
            case 5: goto L38;
            case 6: goto L33;
            default: goto L45;
        };
    L32:
        r02.f9110b = r02.f9111c;
        goto L45
    L33:
        String r53 = new String(r02.f9111c, Charset.forName("UTF-16"));
        r02.f9110b = r53;
        if (r02.f9109a != 2) goto L45;
        if (r02.j != null) goto L45;
        r02.j = r53.split(":", -1)[0];
        goto L45
    L38:
        Parcelable r54 = r02.f9112d;
        if (r54 == null) goto L41;
        r02.f9110b = r54;
        goto L45
    L41:
        byte[] r55 = r02.f9111c;
        r02.f9110b = r55;
        r02.f9109a = 3;
        r02.f9113e = 0;
        r02.f9114f = r55.length;
        goto L45
    L42:
        Parcelable r56 = r02.f9112d;
        if (r56 == null) goto L47;
        r02.f9110b = r56;
        goto L45
    L47:
        throw new IllegalArgumentException("Invalid icon");
    L45:
        return r02;
    }

    public static void write(IconCompat r32, a r42) {
        r42.getClass();
        r32.f9116i = r32.f9115h.name();
        switch(r32.f9109a) {
            case -1: goto L9;
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L5;
            case 5: goto L8;
            case 6: goto L5;
            default: goto L10;
        };
    L5:
        r32.f9111c = r32.f9110b.toString().getBytes(Charset.forName("UTF-16"));
        goto L10
    L6:
        r32.f9111c = (byte[]) r32.f9110b;
        goto L10
    L7:
        r32.f9111c = ((String) r32.f9110b).getBytes(Charset.forName("UTF-16"));
        goto L10
    L8:
        r32.f9112d = (Parcelable) r32.f9110b;
        goto L10
    L9:
        r32.f9112d = (Parcelable) r32.f9110b;
    L10:
        int r02 = r32.f9109a;
        if ((-1) == r02) goto L13;
        r42.h(1);
        ((b) r42).f7606e.writeInt(r02);
    L13:
        byte[] r03 = r32.f9111c;
        if (r03 == null) goto L16;
        r42.h(2);
        int r22 = r03.length;
        Parcel r12 = ((b) r42).f7606e;
        r12.writeInt(r22);
        r12.writeByteArray(r03);
    L16:
        Parcelable r04 = r32.f9112d;
        if (r04 == null) goto L19;
        r42.h(3);
        ((b) r42).f7606e.writeParcelable(r04, 0);
    L19:
        int r05 = r32.f9113e;
        if (r05 == 0) goto L22;
        r42.h(4);
        ((b) r42).f7606e.writeInt(r05);
    L22:
        int r06 = r32.f9114f;
        if (r06 == 0) goto L25;
        r42.h(5);
        ((b) r42).f7606e.writeInt(r06);
    L25:
        ColorStateList r07 = r32.g;
        if (r07 == null) goto L28;
        r42.h(6);
        ((b) r42).f7606e.writeParcelable(r07, 0);
    L28:
        String r08 = r32.f9116i;
        if (r08 == null) goto L31;
        r42.h(7);
        ((b) r42).f7606e.writeString(r08);
    L31:
        String r33 = r32.j;
        if (r33 == null) goto L35;
        r42.h(8);
        ((b) r42).f7606e.writeString(r33);
        return;
    }
}
