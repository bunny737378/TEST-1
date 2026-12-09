package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xuf {
    public final int a;
    public final int b;

    public xuf(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xuf)) {
            return false;
        }
        xuf xufVar = (xuf) obj;
        return this.a == xufVar.a && this.b == xufVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Slot(x=", ", width=", ")");
    }
}
