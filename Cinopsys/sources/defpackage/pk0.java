package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pk0 {
    public final String a;
    public final int b;

    public pk0(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk0)) {
            return false;
        }
        pk0 pk0Var = (pk0) obj;
        return e77.i(this.a, pk0Var.a) && this.b == pk0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("AtlasRow(code=", this.a, ", titles=", this.b, ")");
    }
}
