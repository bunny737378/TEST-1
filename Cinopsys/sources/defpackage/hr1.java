package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hr1 implements mr1 {
    public static final gr1 Companion = new gr1();
    public final String a;
    public final or1 b;

    public /* synthetic */ hr1(int i, String str, or1 or1Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, fr1.a.e());
            throw null;
        }
        this.a = str;
        this.b = or1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr1)) {
            return false;
        }
        hr1 hr1Var = (hr1) obj;
        return e77.i(this.a, hr1Var.a) && this.b == hr1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Terms(urlLid=" + ((Object) de8.a(this.a)) + ", method=" + this.b + ')';
    }

    public hr1(String str, or1 or1Var) {
        str.getClass();
        or1Var.getClass();
        this.a = str;
        this.b = or1Var;
    }
}
