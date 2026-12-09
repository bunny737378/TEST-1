package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jx2 {
    public static final ix2 Companion = new ix2();
    public static final zj7[] c = {e77.H(ip7.t, new fd2(19)), null};
    public final my2 a;
    public final boolean b;

    public /* synthetic */ jx2(int i, my2 my2Var, boolean z) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, hx2.a.e());
            throw null;
        }
        this.a = my2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx2)) {
            return false;
        }
        jx2 jx2Var = (jx2) obj;
        return this.a == jx2Var.a && this.b == jx2Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntroOfferRule(operator=");
        sb.append(this.a);
        sb.append(", value=");
        return bvc.l(sb, this.b, ')');
    }
}
