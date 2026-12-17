package N0;

import java.text.CharacterIterator;

/* loaded from: classes.dex */
public final class k implements CharacterIterator {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f4077a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4078b;

    /* renamed from: c, reason: collision with root package name */
    public int f4079c;

    public k(CharSequence r12, int r22) {
        this.f4077a = r12;
        this.f4078b = r22;
        this.f4079c = 0;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        return super.clone();
    L5:
        throw new InternalError();
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int r02 = this.f4079c;
        if (r02 != this.f4078b) goto L6;
        return 65535;
    L6:
        return this.f4077a.charAt(r02);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f4079c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f4078b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f4079c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int r02 = this.f4078b;
        if (r02 != 0) goto L5;
        this.f4079c = r02;
        return 65535;
    L5:
        int r03 = r02 - 1;
        this.f4079c = r03;
        return this.f4077a.charAt(r03);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int r02 = this.f4079c + 1;
        this.f4079c = r02;
        int r12 = this.f4078b;
        if (r02 < r12) goto L6;
        this.f4079c = r12;
        return 65535;
    L6:
        return this.f4077a.charAt(r02);
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int r02 = this.f4079c;
        if (r02 > 0) goto L5;
        return 65535;
    L5:
        int r03 = r02 - 1;
        this.f4079c = r03;
        return this.f4077a.charAt(r03);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int r22) {
        if (r22 > this.f4078b) goto L8;
        if (r22 < 0) goto L8;
        this.f4079c = r22;
        return current();
    L8:
        throw new IllegalArgumentException("invalid position");
    }
}
