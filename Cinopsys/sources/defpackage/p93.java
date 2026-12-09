package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p93 extends pzi {
    public final wv0 b;
    public final i83 c;
    public final n5g d;
    public final oyc e;

    public p93(wv0 wv0Var, i83 i83Var) {
        this.b = wv0Var;
        this.c = i83Var;
        n5g n5gVarA = o5g.a(new l93());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        ual.Q(new kh5(di5.b(new ba0(wv0Var, (byte) 7), new yq(ja3Var, (Object) this, (byte) 2)), new p6(this, ja3Var, (byte) 13), (byte) 2), e9e.r(this));
    }

    public final void e(c93 c93Var) {
        Object value;
        boolean z = c93Var instanceof b93;
        ja3 ja3Var = null;
        n5g n5gVar = this.d;
        if (z) {
            b93 b93Var = (b93) c93Var;
            x73 x73VarB = b93Var.b();
            boolean zA = b93Var.a();
            deb debVarB = ((l93) n5gVar.getValue()).b();
            deb debVarD = zA ? debVarB.d(x73VarB) : debVarB.l(x73VarB);
            if (debVarD.isEmpty()) {
                return;
            }
            i53.A(e9e.r(this), null, null, new n93((byte) 1, ja3Var, this, debVarD), 3);
            return;
        }
        if (!(c93Var instanceof a93)) {
            qp3.c();
            return;
        }
        a93 a93Var = (a93) c93Var;
        int iA = a93Var.a();
        int iB = a93Var.b();
        ArrayList arrayListA1 = ql2.A1(((l93) n5gVar.getValue()).c());
        if (iA < 0 || iA >= arrayListA1.size() || iB < 0 || iB >= arrayListA1.size()) {
            return;
        }
        arrayListA1.add(iB, (x73) arrayListA1.remove(iA));
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, l93.a((l93) value, ayc.h0(arrayListA1))));
        i53.A(e9e.r(this), null, null, new n93((byte) 0, ja3Var, this, arrayListA1), 3);
    }
}
