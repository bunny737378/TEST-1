package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class okd implements rkd {
    public final int a;

    public okd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof okd) && this.a == ((okd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Networks(count=", ")");
    }
}
