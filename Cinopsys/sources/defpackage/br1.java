package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class br1 implements mr1 {
    public static final ar1 Companion = new ar1();
    public final String a;
    public final or1 b;

    public /* synthetic */ br1(int i, String str, or1 or1Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, zq1.a.e());
            throw null;
        }
        this.a = str;
        this.b = or1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br1)) {
            return false;
        }
        br1 br1Var = (br1) obj;
        return e77.i(this.a, br1Var.a) && this.b == br1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PrivacyPolicy(urlLid=" + ((Object) de8.a(this.a)) + ", method=" + this.b + ')';
    }

    public br1(String str, or1 or1Var) {
        str.getClass();
        or1Var.getClass();
        this.a = str;
        this.b = or1Var;
    }
}
