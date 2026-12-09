package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xz0 extends h01 {
    public static final wz0 Companion = new wz0();
    public final jx0 b;

    public /* synthetic */ xz0(int i, jx0 jx0Var) {
        if (1 == (i & 1)) {
            this.b = jx0Var;
        } else {
            n7b.c0(i, 1, vz0.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xz0) && e77.i(this.b, ((xz0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "CustomPaywall(event=" + this.b + ')';
    }
}
