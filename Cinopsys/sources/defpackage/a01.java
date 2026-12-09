package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a01 extends h01 {
    public static final zz0 Companion = new zz0();
    public final px0 b;

    public /* synthetic */ a01(int i, px0 px0Var) {
        if (1 == (i & 1)) {
            this.b = px0Var;
        } else {
            n7b.c0(i, 1, yz0.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a01) && e77.i(this.b, ((a01) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "CustomerCenter(event=" + this.b + ')';
    }
}
