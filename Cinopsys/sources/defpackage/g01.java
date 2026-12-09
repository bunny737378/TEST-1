package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g01 extends h01 {
    public static final f01 Companion = new f01();
    public final ey0 b;

    public /* synthetic */ g01(int i, ey0 ey0Var) {
        if (1 == (i & 1)) {
            this.b = ey0Var;
        } else {
            n7b.c0(i, 1, e01.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g01) && e77.i(this.b, ((g01) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "Workflows(event=" + this.b + ')';
    }
}
