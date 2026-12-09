package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i11 implements t11 {
    public static final h11 Companion = new h11();
    public final bn2 a;

    public /* synthetic */ i11(int i, bn2 bn2Var) {
        if (1 == (i & 1)) {
            this.a = bn2Var;
        } else {
            n7b.c0(i, 1, g11.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i11) && e77.i(this.a, ((i11) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Color(value=" + this.a + ')';
    }
}
