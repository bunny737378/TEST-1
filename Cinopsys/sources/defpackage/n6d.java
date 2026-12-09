package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n6d extends pzi {
    public final id b;
    public final gw0 c;
    public final n5g d;
    public final oyc e;

    public n6d(wv0 wv0Var, id idVar, gw0 gw0Var) {
        this.b = idVar;
        this.c = gw0Var;
        n5g n5gVarA = o5g.a(new k6d());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new l6d(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
        ual.Q(new kh5(idVar.b, new l6d(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
        ual.Q(new kh5(idVar.c, new l6d(this, ja3Var, (byte) 2), (byte) 2), e9e.r(this));
    }

    public final void e(e6d e6dVar) {
        Object value;
        Object value2;
        Object value3;
        boolean z = e6dVar instanceof b6d;
        ja3 ja3Var = null;
        n5g n5gVar = this.d;
        if (z) {
            b6d b6dVar = (b6d) e6dVar;
            int iA = b6dVar.a();
            int iB = b6dVar.b();
            ArrayList arrayListA1 = ql2.A1(((k6d) n5gVar.getValue()).c());
            if (iA < 0 || iA >= arrayListA1.size() || iB < 0 || iB >= arrayListA1.size()) {
                return;
            }
            arrayListA1.add(iB, (uc) arrayListA1.remove(iA));
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, k6d.a((k6d) value3, ayc.h0(arrayListA1), null, null, null, 14)));
            i53.A(e9e.r(this), null, null, new lbc((byte) 8, ja3Var, (Object) this, (Object) arrayListA1), 3);
            return;
        }
        if (!(e6dVar instanceof d6d)) {
            if (!e6dVar.equals(c6d.a)) {
                qp3.c();
                return;
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, k6d.a((k6d) value, ayc.h0(vc.a), deb.v, null, null, 12)));
            i53.A(e9e.r(this), null, null, new l26(this, ja3Var, (byte) 17), 3);
            return;
        }
        d6d d6dVar = (d6d) e6dVar;
        uc ucVarB = d6dVar.b();
        boolean zA = d6dVar.a();
        k6d k6dVar = (k6d) n5gVar.getValue();
        deb debVarL = zA ? k6dVar.b().l(ucVarB) : k6dVar.b().d(ucVarB);
        do {
            value2 = n5gVar.getValue();
        } while (!n5gVar.i(value2, k6d.a((k6d) value2, null, debVarL, null, null, 13)));
        i53.A(e9e.r(this), null, null, new lbc((byte) 9, ja3Var, (Object) this, (Object) debVarL), 3);
    }
}
