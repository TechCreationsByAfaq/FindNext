package I0;

import android.os.Parcel;

/* loaded from: classes.dex */
public class f extends RuntimeException {
    public f(String r52, Parcel r6) {
        int r02 = r6.dataPosition();
        int r62 = r6.dataSize();
        int r12 = String.valueOf(r52).length();
        int r22 = String.valueOf(r02).length();
        int r13 = ((r12 + 13) + r22) + 6;
        StringBuilder r23 = new StringBuilder(r13 + String.valueOf(r62).length());
        r23.append(r52);
        r23.append(" Parcel: pos=");
        r23.append(r02);
        r23.append(" size=");
        r23.append(r62);
        super(r23.toString());
    }
}
