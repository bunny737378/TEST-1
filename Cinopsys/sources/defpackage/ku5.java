package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ku5 implements Comparable<ku5> {
    public static final zj7[] B;
    public static final ju5 Companion = new ju5();
    public final long A;
    public final int q;
    public final int t;
    public final int u;
    public final h9j v;
    public final int w;
    public final int x;
    public final as9 y;
    public final int z;

    static {
        np2 np2Var = new np2((byte) 25);
        ip7 ip7Var = ip7.t;
        B = new zj7[]{null, null, null, e77.H(ip7Var, np2Var), null, null, e77.H(ip7Var, new np2((byte) 26)), null, null};
        wq3.a(0L);
    }

    public /* synthetic */ ku5(int i, int i2, int i3, int i4, h9j h9jVar, int i5, int i6, as9 as9Var, int i7, long j) {
        if (511 != (i & 511)) {
            n7b.c0(i, 511, iu5.a.e());
            throw null;
        }
        this.q = i2;
        this.t = i3;
        this.u = i4;
        this.v = h9jVar;
        this.w = i5;
        this.x = i6;
        this.y = as9Var;
        this.z = i7;
        this.A = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(ku5 ku5Var) {
        ku5 ku5Var2 = ku5Var;
        ku5Var2.getClass();
        return e77.t(this.A, ku5Var2.A);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku5)) {
            return false;
        }
        ku5 ku5Var = (ku5) obj;
        return this.q == ku5Var.q && this.t == ku5Var.t && this.u == ku5Var.u && this.v == ku5Var.v && this.w == ku5Var.w && this.x == ku5Var.x && this.y == ku5Var.y && this.z == ku5Var.z && this.A == ku5Var.A;
    }

    public final int hashCode() {
        return Long.hashCode(this.A) + bjb.b(this.z, (this.y.hashCode() + bjb.b(this.x, bjb.b(this.w, (this.v.hashCode() + bjb.b(this.u, bjb.b(this.t, Integer.hashCode(this.q) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.q + ", minutes=" + this.t + ", hours=" + this.u + ", dayOfWeek=" + this.v + ", dayOfMonth=" + this.w + ", dayOfYear=" + this.x + ", month=" + this.y + ", year=" + this.z + ", timestamp=" + this.A + ')';
    }

    public ku5(int i, int i2, int i3, h9j h9jVar, int i4, int i5, as9 as9Var, int i6, long j) {
        h9jVar.getClass();
        as9Var.getClass();
        this.q = i;
        this.t = i2;
        this.u = i3;
        this.v = h9jVar;
        this.w = i4;
        this.x = i5;
        this.y = as9Var;
        this.z = i6;
        this.A = j;
    }
}
