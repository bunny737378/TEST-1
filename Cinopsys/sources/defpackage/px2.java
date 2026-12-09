package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class px2 {
    public static final ox2 Companion = new ox2();
    public static final zj7[] c = {e77.H(ip7.t, new fd2(23)), null};
    public final my2 a;
    public final boolean b;

    public /* synthetic */ px2(int i, my2 my2Var, boolean z) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, nx2.a.e());
            throw null;
        }
        this.a = my2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px2)) {
            return false;
        }
        px2 px2Var = (px2) obj;
        return this.a == px2Var.a && this.b == px2Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PromoOfferRule(operator=");
        sb.append(this.a);
        sb.append(", value=");
        return bvc.l(sb, this.b, ')');
    }
}
