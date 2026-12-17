package com.mapbox.maps.attribution;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class AttributionMeasure {
    public static final Companion Companion = null;
    private final Bitmap logo;
    private final Bitmap logoSmall;
    private final float margin;
    private boolean shorterText;
    private final Bitmap snapshot;
    private final TextView textView;
    private final TextView textViewShort;

    public final class Chain {
        private List<? extends Command> commands;
        final /* synthetic */ AttributionMeasure this$0;

        public Chain(AttributionMeasure r22, Command... r32) {
            l.g(r32, "commands");
            this.this$0 = r22;
            this.commands = AbstractC1546l.e0(Arrays.copyOf(r32, r32.length));
        }

        public final List<Command> getCommands() {
            return this.commands;
        }

        public final void setCommands(List<? extends Command> r22) {
            l.g(r22, "<set-?>");
            this.commands = r22;
        }

        public final AttributionLayout start(AttributionMeasure r42) {
            l.g(r42, "measure");
            Iterator<? extends Command> r02 = this.commands.iterator();
            AttributionLayout r12 = null;
        L4:
            if (r02.hasNext() == false) goto L7;
            r12 = r02.next().execute(r42);
            if (r12 == null) goto L4;
        L7:
            return r12;
        }
    }

    public interface Command {

        public static final class DefaultImpls {
            public static AttributionLayout execute(Command r12, AttributionMeasure r22, float r32, float r42, Bitmap r52, boolean r6) {
                l.g(r22, "measure");
                if (r32 <= r42) goto L7;
                return null;
            L7:
                return new AttributionLayout(r52, Companion.access$calculateAnchor(AttributionMeasure.Companion, AttributionMeasure.access$getSnapshot$p(r22), AttributionMeasure.access$getTextView$p(r22), AttributionMeasure.access$getMargin$p(r22)), r6);
            }

            public static /* synthetic */ AttributionLayout execute$default(Command r6, AttributionMeasure r7, float r8, float r9, Bitmap r10, boolean r11, int r12, Object r13) {
                if (r13 != null) goto L9;
                if ((r12 & 16) == 0) goto L7;
                r11 = false;
            L7:
                return r6.execute(r7, r8, r9, r10, r11);
            L9:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
        }

        AttributionLayout execute(AttributionMeasure r12);

        AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52);
    }

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static final /* synthetic */ PointF access$calculateAnchor(Companion r02, Bitmap r12, TextView r22, float r32) {
            return r02.calculateAnchor(r12, r22, r32);
        }

        private final PointF calculateAnchor(Bitmap r42, TextView r52, float r6) {
            return new PointF((r42.getWidth() - r52.getMeasuredWidth()) - r6, (r42.getHeight() - r52.getMeasuredHeight()) - r6);
        }

        private Companion() {
        }
    }

    public static final class FullLogoLongTextCommand implements Command {
        public FullLogoLongTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r11) {
            l.g(r11, "measure");
            float r02 = AttributionMeasure.access$getLogoContainerWidth(r11);
            return Command.DefaultImpls.execute$default(this, r11, AttributionMeasure.access$getTextViewContainerWidth(r11) + r02, AttributionMeasure.access$getMaxSize(r11), AttributionMeasure.access$getLogo$p(r11), false, 16, null);
        }
    }

    public static final class FullLogoShortTextCommand implements Command {
        public FullLogoShortTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r9) {
            l.g(r9, "measure");
            float r02 = AttributionMeasure.access$getLogoContainerWidth(r9);
            return execute(r9, AttributionMeasure.access$getTextViewShortContainerWidth(r9) + r02, AttributionMeasure.access$getMaxSizeShort(r9), AttributionMeasure.access$getLogo$p(r9), true);
        }
    }

    public static final class LongTextCommand implements Command {
        public LongTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r11) {
            l.g(r11, "measure");
            float r02 = AttributionMeasure.access$getTextViewContainerWidth(r11);
            return Command.DefaultImpls.execute$default(this, r11, AttributionMeasure.access$getMargin$p(r11) + r02, AttributionMeasure.access$getMaxSize(r11), null, false, 16, null);
        }
    }

    public static final class NoTextCommand implements Command {
        public NoTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r32) {
            l.g(r32, "measure");
            return new AttributionLayout(null, null, false);
        }
    }

    public static final class ShortTextCommand implements Command {
        public ShortTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r9) {
            l.g(r9, "measure");
            float r02 = AttributionMeasure.access$getTextViewShortContainerWidth(r9);
            return execute(r9, AttributionMeasure.access$getMargin$p(r9) + r02, AttributionMeasure.access$getMaxSizeShort(r9), null, true);
        }
    }

    public static final class SmallLogoLongTextCommand implements Command {
        public SmallLogoLongTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r11) {
            l.g(r11, "measure");
            float r02 = AttributionMeasure.access$getLogoSmallContainerWidth(r11);
            return Command.DefaultImpls.execute$default(this, r11, AttributionMeasure.access$getTextViewContainerWidth(r11) + r02, AttributionMeasure.access$getMaxSize(r11), AttributionMeasure.access$getLogoSmall$p(r11), false, 16, null);
        }
    }

    public static final class SmallLogoShortTextCommand implements Command {
        public SmallLogoShortTextCommand() {
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r12, float r22, float r32, Bitmap r42, boolean r52) {
            return Command.DefaultImpls.execute(this, r12, r22, r32, r42, r52);
        }

        @Override // com.mapbox.maps.attribution.AttributionMeasure.Command
        public AttributionLayout execute(AttributionMeasure r9) {
            l.g(r9, "measure");
            float r02 = AttributionMeasure.access$getLogoContainerWidth(r9);
            return execute(r9, AttributionMeasure.access$getTextViewShortContainerWidth(r9) + r02, AttributionMeasure.access$getMaxSizeShort(r9), AttributionMeasure.access$getLogoSmall$p(r9), true);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AttributionMeasure(Bitmap r22, Bitmap r32, Bitmap r42, TextView r52, TextView r6, float r7) {
        l.g(r22, "snapshot");
        l.g(r32, "logo");
        l.g(r42, "logoSmall");
        l.g(r52, "textView");
        l.g(r6, "textViewShort");
        this.snapshot = r22;
        this.logo = r32;
        this.logoSmall = r42;
        this.textView = r52;
        this.textViewShort = r6;
        this.margin = r7;
    }

    public static final /* synthetic */ Bitmap access$getLogo$p(AttributionMeasure r02) {
        return r02.logo;
    }

    public static final /* synthetic */ float access$getLogoContainerWidth(AttributionMeasure r02) {
        return r02.getLogoContainerWidth();
    }

    public static final /* synthetic */ Bitmap access$getLogoSmall$p(AttributionMeasure r02) {
        return r02.logoSmall;
    }

    public static final /* synthetic */ float access$getLogoSmallContainerWidth(AttributionMeasure r02) {
        return r02.getLogoSmallContainerWidth();
    }

    public static final /* synthetic */ float access$getMargin$p(AttributionMeasure r02) {
        return r02.margin;
    }

    public static final /* synthetic */ float access$getMaxSize(AttributionMeasure r02) {
        return r02.getMaxSize();
    }

    public static final /* synthetic */ float access$getMaxSizeShort(AttributionMeasure r02) {
        return r02.getMaxSizeShort();
    }

    public static final /* synthetic */ Bitmap access$getSnapshot$p(AttributionMeasure r02) {
        return r02.snapshot;
    }

    public static final /* synthetic */ TextView access$getTextView$p(AttributionMeasure r02) {
        return r02.textView;
    }

    public static final /* synthetic */ float access$getTextViewContainerWidth(AttributionMeasure r02) {
        return r02.getTextViewContainerWidth();
    }

    public static final /* synthetic */ float access$getTextViewShortContainerWidth(AttributionMeasure r02) {
        return r02.getTextViewShortContainerWidth();
    }

    private final float getLogoContainerWidth() {
        return (2 * this.margin) + this.logo.getWidth();
    }

    private final float getLogoSmallContainerWidth() {
        return (2 * this.margin) + this.logoSmall.getWidth();
    }

    private final float getMaxSize() {
        return (this.snapshot.getWidth() * 8) / 10;
    }

    private final float getMaxSizeShort() {
        return this.snapshot.getWidth();
    }

    private final float getTextViewContainerWidth() {
        return this.textView.getMeasuredWidth() + this.margin;
    }

    private final float getTextViewShortContainerWidth() {
        return this.textViewShort.getMeasuredWidth() + this.margin;
    }

    public final TextView getTextView() {
        if (this.shorterText == false) goto L6;
        return this.textViewShort;
    L6:
        return this.textView;
    }

    public final AttributionLayout measure() {
        AttributionLayout r02 = new Chain(this, new Command[]{new FullLogoLongTextCommand(), new FullLogoShortTextCommand(), new SmallLogoLongTextCommand(), new SmallLogoShortTextCommand(), new LongTextCommand(), new ShortTextCommand(), new NoTextCommand()}).start(this);
        if (r02 == null) goto L5;
        this.shorterText = r02.isShortText();
    L5:
        return r02;
    }
}
