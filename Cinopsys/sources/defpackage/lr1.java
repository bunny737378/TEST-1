package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lr1 implements mr1 {
    public static final kr1 Companion = new kr1();
    public final String a;
    public final or1 b;

    public /* synthetic */ lr1(int i, String str, or1 or1Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, jr1.a.e());
            throw null;
        }
        this.a = str;
        this.b = or1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr1)) {
            return false;
        }
        lr1 lr1Var = (lr1) obj;
        return e77.i(this.a, lr1Var.a) && this.b == lr1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Url(urlLid=" + ((Object) de8.a(this.a)) + ", method=" + this.b + ')';
    }

    public lr1(String str, or1 or1Var) {
        str.getClass();
        or1Var.getClass();
        this.a = str;
        this.b = or1Var;
    }
}
