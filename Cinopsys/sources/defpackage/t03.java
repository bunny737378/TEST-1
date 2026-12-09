package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t03 {
    public final int a;
    public final zn7 b;
    public final Integer c;

    public t03(int i, zn7 zn7Var, Integer num) {
        this.a = i;
        this.b = zn7Var;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t03)) {
            return false;
        }
        t03 t03Var = (t03) obj;
        return this.a == t03Var.a && e77.i(this.b, t03Var.b) && e77.i(this.c, t03Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        zn7 zn7Var = this.b;
        int iHashCode2 = (iHashCode + (zn7Var == null ? 0 : zn7Var.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComposeStackTraceFrame(groupKey=");
        sb.append(this.a);
        sb.append(", sourceInfo=");
        sb.append(this.b);
        sb.append(", groupOffset=");
        return fk2.n(sb, this.c, ")");
    }
}
