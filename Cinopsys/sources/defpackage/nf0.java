package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nf0 implements uc2 {
    public static final mf0 Companion = new mf0();
    public static final zj7[] e;
    public final int a;
    public final wh9 b;
    public final dw6 c;
    public final String d;

    static {
        q10 q10Var = new q10((byte) 8);
        ip7 ip7Var = ip7.t;
        e = new zj7[]{null, e77.H(ip7Var, q10Var), e77.H(ip7Var, new q10((byte) 9)), null};
    }

    public /* synthetic */ nf0(int i, int i2, wh9 wh9Var, dw6 dw6Var, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, lf0.a.e());
            throw null;
        }
        this.a = i2;
        this.b = wh9Var;
        if ((i & 4) == 0) {
            this.c = dw6.t;
        } else {
            this.c = dw6Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf0)) {
            return false;
        }
        nf0 nf0Var = (nf0) obj;
        return this.a == nf0Var.a && this.b == nf0Var.b && this.c == nf0Var.c && e77.i(this.d, nf0Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fk2.e(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ArtworkPickerKey(tmdbId=" + this.a + ", mediaType=" + this.b + ", initialType=" + this.c + ", entityBackendId=" + this.d + ")";
    }

    public nf0(int i, wh9 wh9Var, String str) {
        dw6 dw6Var = dw6.t;
        this.a = i;
        this.b = wh9Var;
        this.c = dw6Var;
        this.d = str;
    }
}
