package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yh9 {
    public static final yh9 b = new yh9("text/*");
    public static final yh9 c = new yh9("*/*");
    public final String a;

    public yh9(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh9)) {
            return false;
        }
        return this.a.equals(((yh9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("MediaType(representation='", this.a, "')");
    }
}
