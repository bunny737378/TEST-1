package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cb6 {
    public final int a;
    public final String b;

    public cb6(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb6)) {
            return false;
        }
        cb6 cb6Var = (cb6) obj;
        return this.a == cb6Var.a && e77.i(this.b, cb6Var.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("HeatCell(level=", this.a, ", label=", this.b, ")");
    }
}
