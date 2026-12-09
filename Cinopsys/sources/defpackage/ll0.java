package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ll0 implements uc2 {
    public static final kl0 Companion = new kl0();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new q10(14))};
    public final String a;
    public final String b;
    public final wv0 c;

    public /* synthetic */ ll0(int i, String str, String str2, wv0 wv0Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, jl0.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = wv0.u;
        } else {
            this.c = wv0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll0)) {
            return false;
        }
        ll0 ll0Var = (ll0) obj;
        return e77.i(this.a, ll0Var.a) && e77.i(this.b, ll0Var.b) && this.c == ll0Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("AuthCallbackKey(code=", this.a, ", state=", this.b, ", backend=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }

    public ll0(wv0 wv0Var, String str, String str2) {
        str.getClass();
        wv0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = wv0Var;
    }
}
