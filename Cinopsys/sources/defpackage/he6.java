package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class he6 {
    public final me6 a;
    public final String b;
    public final int c;
    public final int d;
    public final mx6 e;

    public he6(me6 me6Var, String str, int i, int i2, mx6 mx6Var) {
        me6Var.getClass();
        mx6Var.getClass();
        this.a = me6Var;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = mx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he6)) {
            return false;
        }
        he6 he6Var = (he6) obj;
        return e77.i(this.a, he6Var.a) && e77.i(this.b, he6Var.b) && this.c == he6Var.c && this.d == he6Var.d && e77.i(this.e, he6Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.e.hashCode() + bjb.b(this.d, bjb.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryDateGroup(day=");
        sb.append(this.a);
        sb.append(", dateKey=");
        sb.append(this.b);
        sb.append(", totalMinutes=");
        lra.B(sb, this.c, ", itemCount=", this.d, ", items=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
