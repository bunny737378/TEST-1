package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tua extends uua {
    public final ghd a;
    public final ew b;

    public tua(ghd ghdVar) {
        ew ewVarA;
        this.a = ghdVar;
        if (ayc.N(ghdVar)) {
            ewVarA = null;
        } else {
            ewVarA = hw.a();
            ew.d(ewVarA, ghdVar);
        }
        this.b = ewVarA;
    }

    @Override // defpackage.uua
    public final b1d a() {
        ghd ghdVar = this.a;
        return new b1d(ghdVar.a, ghdVar.b, ghdVar.c, ghdVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tua) {
            return this.a.equals(((tua) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
