package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jg3 {
    public final String a;
    public final String b;
    public final m58 c;
    public final boolean d;
    public final boolean e;
    public final s58 f;
    public final t58 g;
    public final x68 h;

    public jg3(String str, String str2, m58 m58Var, boolean z, boolean z2, s58 s58Var, t58 t58Var, x68 x68Var) {
        str.getClass();
        m58Var.getClass();
        s58Var.getClass();
        t58Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = m58Var;
        this.d = z;
        this.e = z2;
        this.f = s58Var;
        this.g = t58Var;
        this.h = x68Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jg3)) {
            return false;
        }
        jg3 jg3Var = (jg3) obj;
        return e77.i(this.a, jg3Var.a) && e77.i(this.b, jg3Var.b) && this.c == jg3Var.c && this.d == jg3Var.d && this.e == jg3Var.e && this.f == jg3Var.f && this.g == jg3Var.g && this.h == jg3Var.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.g.hashCode() + ((this.f.hashCode() + tb2.d(tb2.d((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.d), 31, this.e)) * 31)) * 31;
        x68 x68Var = this.h;
        return iHashCode2 + (x68Var != null ? x68Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CreateListParams(name=", this.a, ", description=", this.b, ", privacy=");
        sbT.append(this.c);
        sbT.append(", displayNumbers=");
        sbT.append(this.d);
        sbT.append(", allowComments=");
        sbT.append(this.e);
        sbT.append(", sortBy=");
        sbT.append(this.f);
        sbT.append(", sortHow=");
        sbT.append(this.g);
        sbT.append(", titleType=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
