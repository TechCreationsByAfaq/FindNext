package M1;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
public final class H extends Writer {

    /* renamed from: a, reason: collision with root package name */
    public final String f3881a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f3882b;

    public H() {
        this.f3882b = new StringBuilder(128);
        this.f3881a = "FragmentManager";
    }

    public final void b() {
        StringBuilder r02 = this.f3882b;
        if (r02.length() <= 0) goto L6;
        Log.d(this.f3881a, r02.toString());
        r02.delete(0, r02.length());
        return;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        b();
    }

    @Override // java.io.Writer
    public final void write(char[] r42, int r52, int r6) {
        int r02 = 0;
    L3:
        if (r02 >= r6) goto L9;
        char r12 = r42[r52 + r02];
        if (r12 != '\n') goto L7;
        b();
    L8:
        r02 = r02 + 1;
        goto L3
    L7:
        this.f3882b.append(r12);
        goto L8
    }
}
