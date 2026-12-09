package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mqd {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof mqd) {
            return this.a == ((mqd) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "ScrollValue(bits=", ")");
    }
}
