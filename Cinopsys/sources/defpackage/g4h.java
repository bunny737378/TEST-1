package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g4h {
    public final boolean a;

    public final boolean equals(Object obj) {
        if (obj instanceof g4h) {
            return this.a == ((g4h) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a ? 1 : 0);
    }

    public final String toString() {
        return tb2.k(this.a ? 1 : 0, "TextHighlightType(value=", ")");
    }
}
