package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wx2 {
    public static final vx2 Companion = new vx2();
    public static final zj7[] d = {e77.H(ip7.t, new fd2(27)), null, null};
    public final my2 a;
    public final String b;
    public final zb7 c;

    public /* synthetic */ wx2(int i, my2 my2Var, String str, zb7 zb7Var) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, ux2.a.e());
            throw null;
        }
        this.a = my2Var;
        this.b = str;
        this.c = zb7Var;
        if (zb7Var instanceof mb7) {
            ds.i("State condition value must not be null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx2)) {
            return false;
        }
        wx2 wx2Var = (wx2) obj;
        return this.a == wx2Var.a && e77.i(this.b, wx2Var.b) && e77.i(this.c, wx2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "State(operator=" + this.a + ", name=" + this.b + ", value=" + this.c + ')';
    }
}
