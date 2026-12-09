package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v47 {
    public final int a;
    public final Integer b;
    public final u47 c;

    public v47(int i, Integer num, u47 u47Var) {
        this.a = i;
        this.b = num;
        this.c = u47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v47)) {
            return false;
        }
        v47 v47Var = (v47) obj;
        return this.a == v47Var.a && e77.i(this.b, v47Var.b) && e77.i(this.c, v47Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        u47 u47Var = this.c;
        return iHashCode2 + (u47Var != null ? u47Var.hashCode() : 0);
    }

    public final String toString() {
        return "IntRangePreset(labelRes=" + this.a + ", labelFormatArg=" + this.b + ", range=" + this.c + ")";
    }
}
