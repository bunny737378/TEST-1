package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fui extends pzi {
    public final xti b;
    public final ixb c;
    public final gr2 d;
    public final bq2 e;
    public final String f;
    public final String g;
    public final ef8 h;
    public final n5g i;
    public final oyc j;
    public int k;
    public p4g l;
    public int m;

    public fui(xti xtiVar, ixb ixbVar, gr2 gr2Var, bq2 bq2Var) {
        this.b = xtiVar;
        this.c = ixbVar;
        this.d = gr2Var;
        this.e = bq2Var;
        String str = xtiVar.a;
        this.f = str;
        String str2 = xtiVar.b;
        this.g = str2 != null ? str2 : str;
        this.h = new ef8("UserCommentsVM");
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        vdbVar.getClass();
        n5g n5gVarA = o5g.a(new aui(dvf.t, true, false, true, "all", "all", vdbVar, vdbVar, false, false, false));
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
        this.k = 1;
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new dui(this, ja3Var, (byte) 1), 3);
        i53.A(e9e.r(this), null, null, new dui(this, ja3Var, (byte) 0), 3);
        e(true);
    }

    public final void e(boolean z) {
        p4g p4gVar = this.l;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.l = i53.A(e9e.r(this), null, null, new czd(z, this, null), 3);
    }

    public final void f(String str) {
        n5g n5gVar = this.i;
        String str2 = str;
        if (((aui) n5gVar.getValue()).f.equals(str2)) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            if (n5gVar.i(value, aui.a((aui) value, null, false, false, false, null, str2, null, null, false, false, false, 4031))) {
                e(true);
                return;
            }
            str2 = str;
        }
    }

    public final void g(long j) {
        Object value;
        aui auiVar;
        fui fuiVar = this;
        n5g n5gVar = fuiVar.i;
        lq2 lq2Var = (lq2) ((aui) n5gVar.getValue()).g.get(Long.valueOf(j));
        ja3 ja3Var = null;
        if ((lq2Var != null ? lq2Var.b : null) != null) {
            do {
                value = n5gVar.getValue();
                auiVar = (aui) value;
            } while (!n5gVar.i(value, aui.a(auiVar, null, false, false, false, null, null, auiVar.g.e(Long.valueOf(j)), null, false, false, false, 3967)));
        } else {
            while (true) {
                Object value2 = n5gVar.getValue();
                aui auiVar2 = (aui) value2;
                if (n5gVar.i(value2, aui.a(auiVar2, null, false, false, false, null, null, auiVar2.g.i(Long.valueOf(j), new lq2(null, 6)), null, false, false, false, 3967))) {
                    i53.A(e9e.r(fuiVar), null, null, new jz((byte) 6, j, ja3Var, fuiVar), 3);
                    return;
                }
                fuiVar = this;
            }
        }
    }
}
