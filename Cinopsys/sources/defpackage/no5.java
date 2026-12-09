package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class no5 {
    public final short a;

    public final boolean equals(Object obj) {
        if (obj instanceof no5) {
            return this.a == ((no5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "FontWeight(value=" + ((int) this.a) + ')';
    }
}
