package H5;

import java.util.Iterator;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public abstract class a implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final char f2822a;

    /* renamed from: b, reason: collision with root package name */
    public final char f2823b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2824c;

    public a(char r22, char r32) {
        this.f2822a = r22;
        this.f2823b = (char) AbstractC1812s.c(r22, r32, 1);
        this.f2824c = 1;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f2822a, this.f2823b, this.f2824c);
    }
}
