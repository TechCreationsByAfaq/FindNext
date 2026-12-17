package com.mapbox.maps;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImageHolder implements Parcelable {
    public static final Parcelable.Creator<ImageHolder> CREATOR = null;
    public static final Companion Companion = null;
    private final Bitmap bitmap;
    private final Integer drawableId;
    private final Image image;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ImageHolder from(int r32) {
            return new ImageHolder(Integer.valueOf(r32), null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ImageHolder from(Bitmap r32) {
            kotlin.jvm.internal.l.g(r32, "bitmap");
            return new ImageHolder(null, r32, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ImageHolder from(Image r32) {
            kotlin.jvm.internal.l.g(r32, "image");
            return new ImageHolder(null, 0 == true ? 1 : 0, r32, 0 == true ? 1 : 0);
        }
    }

    public static final class Creator implements Parcelable.Creator<ImageHolder> {
        public Creator() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageHolder createFromParcel(Parcel r52) {
            kotlin.jvm.internal.l.g(r52, "parcel");
            kotlin.jvm.internal.f r22 = null;
            if (r52.readInt() != 0) goto L5;
            Integer r12 = null;
        L7:
            return new ImageHolder(r12, (Bitmap) r52.readParcelable(ImageHolder.class.getClassLoader()), (Image) r52.readSerializable(), r22);
        L5:
            r12 = Integer.valueOf(r52.readInt());
            goto L7
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageHolder[] newArray(int r12) {
            return new ImageHolder[r12];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ImageHolder createFromParcel(Parcel r12) {
            return createFromParcel(r12);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ImageHolder[] newArray(int r12) {
            return newArray(r12);
        }
    }

    static {
        Companion = new Companion(null);
        CREATOR = new Creator();
    }

    public /* synthetic */ ImageHolder(Integer r12, Bitmap r22, Image r32, kotlin.jvm.internal.f r42) {
        this(r12, r22, r32);
    }

    public static final ImageHolder from(int r12) {
        return Companion.from(r12);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L5;
        return true;
    L5:
        if (r52 == null) goto L7;
        Class<?> r12 = r52.getClass();
    L9:
        if (ImageHolder.class.equals(r12) == true) goto L11;
        return false;
    L11:
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.ImageHolder");
        ImageHolder r53 = (ImageHolder) r52;
        if (kotlin.jvm.internal.l.c(this.drawableId, r53.drawableId) == false) goto L19;
        if (kotlin.jvm.internal.l.c(this.bitmap, r53.bitmap) == false) goto L19;
        if (kotlin.jvm.internal.l.c(this.image, r53.image) == false) goto L19;
        return true;
    L19:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Integer getDrawableId() {
        return this.drawableId;
    }

    public final Image getImage() {
        return this.image;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.drawableId, this.bitmap, this.image});
    }

    public String toString() {
        return "ImageHolder(bitmap=" + this.bitmap + ", drawableId=" + this.drawableId + ", image=" + this.image + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r32, int r42) {
        kotlin.jvm.internal.l.g(r32, "out");
        Integer r02 = this.drawableId;
        if (r02 != null) goto L6;
        int r03 = 0;
    L5:
        r32.writeInt(r03);
        r32.writeParcelable(this.bitmap, r42);
        r32.writeSerializable(this.image);
        return;
    L6:
        r32.writeInt(1);
        r03 = r02.intValue();
        goto L5
    }

    private ImageHolder(Integer r12, Bitmap r22, Image r32) {
        this.drawableId = r12;
        this.bitmap = r22;
        this.image = r32;
    }

    public static final ImageHolder from(Bitmap r12) {
        return Companion.from(r12);
    }

    public static final ImageHolder from(Image r12) {
        return Companion.from(r12);
    }
}
