package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ay2 {
    public static final zx2 Companion = new zx2();
    public static final zj7[] d = {e77.H(ip7.t, new fd2(29)), null, null};
    public final my2 a;
    public final String b;
    public final zb7 c;

    public /* synthetic */ ay2(int i, my2 my2Var, String str, zb7 zb7Var) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, yx2.a.e());
            throw null;
        }
        this.a = my2Var;
        this.b = str;
        this.c = zb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay2)) {
            return false;
        }
        ay2 ay2Var = (ay2) obj;
        return this.a == ay2Var.a && e77.i(this.b, ay2Var.b) && e77.i(this.c, ay2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Variable(operator=" + this.a + ", variable=" + this.b + ", value=" + this.c + ')';
    }
}
