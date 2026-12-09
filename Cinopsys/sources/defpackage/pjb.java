package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pjb {
    public static final pjb c = new pjb(0, false);
    public final boolean a;
    public final int b;

    public pjb() {
        this.a = false;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pjb)) {
            return false;
        }
        pjb pjbVar = (pjb) obj;
        return this.a == pjbVar.a && this.b == pjbVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.a + ", emojiSupportMatch=" + vo4.a(this.b) + ")";
    }

    public pjb(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    public pjb(int i) {
        this.a = false;
        this.b = 0;
    }
}
