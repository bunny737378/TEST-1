package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ike {
    public final String a;
    public final String b;
    public final mx6 c;
    public final mx6 d;

    public ike(String str, String str2, mx6 mx6Var, mx6 mx6Var2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = str2;
        this.c = mx6Var;
        this.d = mx6Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ike)) {
            return false;
        }
        ike ikeVar = (ike) obj;
        return this.a.equals(ikeVar.a) && this.b.equals(ikeVar.b) && e77.i(this.c, ikeVar.c) && e77.i(this.d, ikeVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fk2.d(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Lately(title=", this.a, ", note=", this.b, ", posterUrls=");
        sbT.append(this.c);
        sbT.append(", chips=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
