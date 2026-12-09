package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v3g {
    public final int a;
    public final int b;

    public /* synthetic */ v3g(int i, int i2, int i3) {
        this((i2 & 1) != 0 ? 0 : i, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3g)) {
            return false;
        }
        v3g v3gVar = (v3g) obj;
        return this.a == v3gVar.a && this.b == v3gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Spread(extra=", ", shift=", ")");
    }

    public v3g(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
