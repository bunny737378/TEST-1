package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wv3 extends iw3 {
    public final String a;
    public final String b;
    public final wv0 c;

    public wv3(wv0 wv0Var, String str, String str2) {
        str.getClass();
        wv0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = wv0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv3)) {
            return false;
        }
        wv3 wv3Var = (wv3) obj;
        return e77.i(this.a, wv3Var.a) && e77.i(this.b, wv3Var.b) && this.c == wv3Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("AuthCallback(code=", this.a, ", state=", this.b, ", backend=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
