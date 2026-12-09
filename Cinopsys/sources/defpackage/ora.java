package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ora implements qra {
    public final Comparable a;

    public final boolean equals(Object obj) {
        if (obj instanceof ora) {
            return this.a.equals(((ora) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fixed(value=" + this.a + ")";
    }
}
