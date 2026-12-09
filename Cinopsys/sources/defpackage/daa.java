package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class daa {
    public final String a;
    public final String b;
    public final v9a c;
    public final x25 d;

    public daa(String str, String str2, v9a v9aVar, x25 x25Var) {
        this.a = str;
        this.b = str2;
        this.c = v9aVar;
        this.d = x25Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof daa)) {
            return false;
        }
        daa daaVar = (daa) obj;
        return this.a.equals(daaVar.a) && e77.i(this.b, daaVar.b) && this.c.equals(daaVar.c) && this.d.equals(daaVar.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + bvc.f(bjb.e(this.a.hashCode() * 31, 31, this.b), 961, this.c.a);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("NetworkRequest(url=", this.a, ", method=", this.b, ", headers=");
        sbT.append(this.c);
        sbT.append(", body=null, extras=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
