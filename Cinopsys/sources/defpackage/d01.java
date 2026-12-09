package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d01 extends h01 {
    public static final c01 Companion = new c01();
    public final sx0 b;

    public /* synthetic */ d01(int i, sx0 sx0Var) {
        if (1 == (i & 1)) {
            this.b = sx0Var;
        } else {
            n7b.c0(i, 1, b01.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d01) && e77.i(this.b, ((d01) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "Paywalls(event=" + this.b + ')';
    }

    public d01(sx0 sx0Var) {
        this.b = sx0Var;
    }
}
