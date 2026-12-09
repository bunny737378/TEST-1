package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qq1 implements vq1 {
    public static final pq1 Companion = new pq1();
    public static final zj7[] b = {e77.H(ip7.t, new q10(29))};
    public final mr1 a;

    public /* synthetic */ qq1(int i, mr1 mr1Var) {
        if (1 == (i & 1)) {
            this.a = mr1Var;
        } else {
            n7b.c0(i, 1, oq1.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qq1) && e77.i(this.a, ((qq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateTo(destination=" + this.a + ')';
    }

    public qq1(mr1 mr1Var) {
        mr1Var.getClass();
        this.a = mr1Var;
    }
}
