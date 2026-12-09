package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vd9 implements yd9 {
    public final int a;
    public final String b;

    public vd9(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd9)) {
            return false;
        }
        vd9 vd9Var = (vd9) obj;
        return this.a == vd9Var.a && e77.i(this.b, vd9Var.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("ServerError(code=", this.a, ", message=", this.b, ")");
    }
}
