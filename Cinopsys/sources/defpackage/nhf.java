package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nhf implements rhf {
    public final int a;

    public nhf(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nhf) && this.a == ((nhf) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "AllCaughtUp(skipped=", ")");
    }
}
