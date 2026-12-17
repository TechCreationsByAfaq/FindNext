package com.google.gson;

import java.util.Objects;

/* loaded from: classes.dex */
public class FormattingStyle {
    public static final FormattingStyle COMPACT = null;
    public static final FormattingStyle PRETTY = null;
    private final String indent;
    private final String newline;
    private final boolean spaceAfterSeparators;

    static {
        COMPACT = new FormattingStyle("", "", false);
        PRETTY = new FormattingStyle("\n", "  ", true);
    }

    private FormattingStyle(String r22, String r32, boolean r42) {
        Objects.requireNonNull(r22, "newline == null");
        Objects.requireNonNull(r32, "indent == null");
        if (r22.matches("[\r\n]*") == false) goto L11;
        if (r32.matches("[ \t]*") == false) goto L9;
        this.newline = r22;
        this.indent = r32;
        this.spaceAfterSeparators = r42;
        return;
    L9:
        throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
    L11:
        throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
    }

    public String getIndent() {
        return this.indent;
    }

    public String getNewline() {
        return this.newline;
    }

    public boolean usesSpaceAfterSeparators() {
        return this.spaceAfterSeparators;
    }

    public FormattingStyle withIndent(String r42) {
        return new FormattingStyle(this.newline, r42, this.spaceAfterSeparators);
    }

    public FormattingStyle withNewline(String r42) {
        return new FormattingStyle(r42, this.indent, this.spaceAfterSeparators);
    }

    public FormattingStyle withSpaceAfterSeparators(boolean r42) {
        return new FormattingStyle(this.newline, this.indent, r42);
    }
}
