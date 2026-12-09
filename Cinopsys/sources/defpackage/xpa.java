package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xpa {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final wt5 d;

    public xpa(boolean z, boolean z2, boolean z3, wt5 wt5Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = wt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpa)) {
            return false;
        }
        xpa xpaVar = (xpa) obj;
        return this.a == xpaVar.a && this.b == xpaVar.b && this.c == xpaVar.c && e77.i(this.d, xpaVar.d);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        wt5 wt5Var = this.d;
        return iD + (wt5Var == null ? 0 : wt5Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("OpenInButtons(stremio=", this.a, ", nuvio=", this.b, ", plex=");
        sbO.append(this.c);
        sbO.append(", resolvePlexSlug=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
