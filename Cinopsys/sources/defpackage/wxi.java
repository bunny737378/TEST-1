package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wxi implements x30 {
    public final String b;

    public wxi(String str) {
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wxi) {
            return this.b.equals(((wxi) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return lra.p("VerbatimTtsAnnotation(verbatim=", this.b, ")");
    }
}
