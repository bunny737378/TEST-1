package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qz0 extends h01 {
    public static final pz0 Companion = new pz0();
    public final cx0 b;

    public /* synthetic */ qz0(int i, cx0 cx0Var) {
        if (1 == (i & 1)) {
            this.b = cx0Var;
        } else {
            n7b.c0(i, 1, oz0.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qz0) && e77.i(this.b, ((qz0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "Ad(event=" + this.b + ')';
    }
}
