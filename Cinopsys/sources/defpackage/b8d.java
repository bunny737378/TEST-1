package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b8d extends pzi {
    public final jcc b;
    public final gw0 c;
    public final n5g d;
    public final oyc e;

    public b8d(wv0 wv0Var, jcc jccVar, gw0 gw0Var) {
        this.b = jccVar;
        this.c = gw0Var;
        n5g n5gVarA = o5g.a(new w7d());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        byte b = 2;
        ual.Q(new kh5(jccVar.d(), new x7d(this, ja3Var, (byte) 0), b), e9e.r(this));
        ual.Q(new kh5(jccVar.f(), new x7d(this, ja3Var, (byte) 1), b), e9e.r(this));
        ual.Q(new kh5(jccVar.b(), new x7d(this, ja3Var, b), b), e9e.r(this));
        ual.Q(new kh5(jccVar.c(), new x7d(this, ja3Var, (byte) 3), b), e9e.r(this));
        ual.Q(new kh5(jccVar.e(), new x7d(this, ja3Var, (byte) 4), b), e9e.r(this));
        ual.Q(new kh5(jccVar.a(), new x7d(this, ja3Var, (byte) 5), b), e9e.r(this));
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new x7d(this, ja3Var, (byte) 6), b), e9e.r(this));
    }

    public final void e(n7d n7dVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        boolean z = n7dVar instanceof l7d;
        n5g n5gVar = this.d;
        if (z) {
            do {
                value9 = n5gVar.getValue();
            } while (!n5gVar.i(value9, w7d.a((w7d) value9, ((l7d) n7dVar).a(), null, null, null, null, null, null, false, 254)));
            return;
        }
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        ja3 ja3Var = null;
        if (n7dVar instanceof j7d) {
            j7d j7dVar = (j7d) n7dVar;
            kcc kccVarB = j7dVar.b();
            int iA = j7dVar.a();
            int iC = j7dVar.c();
            int iOrdinal = kccVarB.ordinal();
            if (iOrdinal == 0) {
                ArrayList arrayListA1 = ql2.A1(((w7d) n5gVar.getValue()).f());
                if (iA < 0 || iA >= arrayListA1.size() || iC < 0 || iC >= arrayListA1.size()) {
                    return;
                }
                arrayListA1.add(iC, (a1a) arrayListA1.remove(iA));
                mx6 mx6VarH0 = ayc.h0(arrayListA1);
                do {
                    value6 = n5gVar.getValue();
                } while (!n5gVar.i(value6, w7d.a((w7d) value6, null, mx6VarH0, null, null, null, null, null, false, 253)));
                i53.A(e9e.r(this), null, null, new y7d(this, arrayListA1, ja3Var, b), 3);
                return;
            }
            if (iOrdinal == 1) {
                ArrayList arrayListA2 = ql2.A1(((w7d) n5gVar.getValue()).h());
                if (iA < 0 || iA >= arrayListA2.size() || iC < 0 || iC >= arrayListA2.size()) {
                    return;
                }
                arrayListA2.add(iC, (i1f) arrayListA2.remove(iA));
                mx6 mx6VarH1 = ayc.h0(arrayListA2);
                do {
                    value7 = n5gVar.getValue();
                } while (!n5gVar.i(value7, w7d.a((w7d) value7, null, null, mx6VarH1, null, null, null, null, false, 251)));
                i53.A(e9e.r(this), null, null, new y7d(this, arrayListA2, ja3Var, b3), 3);
                return;
            }
            if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            ArrayList arrayListA3 = ql2.A1(((w7d) n5gVar.getValue()).d());
            if (iA < 0 || iA >= arrayListA3.size() || iC < 0 || iC >= arrayListA3.size()) {
                return;
            }
            arrayListA3.add(iC, (i1f) arrayListA3.remove(iA));
            mx6 mx6VarH2 = ayc.h0(arrayListA3);
            do {
                value8 = n5gVar.getValue();
            } while (!n5gVar.i(value8, w7d.a((w7d) value8, null, null, null, mx6VarH2, null, null, null, false, 247)));
            i53.A(e9e.r(this), null, null, new y7d(this, arrayListA3, ja3Var, b2), 3);
            return;
        }
        if (!(n7dVar instanceof m7d)) {
            if (!(n7dVar instanceof k7d)) {
                qp3.c();
                return;
            }
            int iOrdinal2 = ((k7d) n7dVar).a().ordinal();
            if (iOrdinal2 == 0) {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, w7d.a((w7d) value, null, ayc.h0(a1a.a()), null, null, deb.v, null, null, false, 237)));
                i53.A(e9e.r(this), null, null, new z7d(this, ja3Var, b), 3);
                return;
            } else if (iOrdinal2 == 1) {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, w7d.a((w7d) value2, null, null, ayc.h0(i1f.a()), null, null, deb.v, null, false, 219)));
                i53.A(e9e.r(this), null, null, new z7d(this, ja3Var, b3), 3);
                return;
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    return;
                }
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, w7d.a((w7d) value3, null, null, null, ayc.h0(i1f.a()), null, null, deb.v, false, 183)));
                i53.A(e9e.r(this), null, null, new z7d(this, ja3Var, b2), 3);
                return;
            }
        }
        m7d m7dVar = (m7d) n7dVar;
        kcc kccVarC = m7dVar.c();
        int iB = m7dVar.b();
        boolean zA = m7dVar.a();
        w7d w7dVar = (w7d) n5gVar.getValue();
        int iOrdinal3 = kccVarC.ordinal();
        if (iOrdinal3 == 0) {
            a1a a1aVar = (a1a) ql2.N0(iB, w7dVar.f());
            if (a1aVar == null) {
                return;
            }
            deb debVarL = zA ? w7dVar.e().l(a1aVar) : w7dVar.e().d(a1aVar);
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, w7d.a((w7d) value4, null, null, null, null, debVarL, null, null, false, 239)));
            i53.A(e9e.r(this), null, null, new a8d(this, debVarL, ja3Var, b), 3);
            return;
        }
        if (iOrdinal3 == 1) {
            i1f i1fVar = (i1f) ql2.N0(iB, w7dVar.h());
            if (i1fVar != null) {
                deb debVarL2 = zA ? w7dVar.g().l(i1fVar) : w7dVar.g().d(i1fVar);
                do {
                    value5 = n5gVar.getValue();
                } while (!n5gVar.i(value5, w7d.a((w7d) value5, null, null, null, null, null, debVarL2, null, false, 223)));
                i53.A(e9e.r(this), null, null, new a8d(this, debVarL2, ja3Var, b3), 3);
                return;
            }
            return;
        }
        if (iOrdinal3 != 2) {
            qp3.c();
            return;
        }
        i1f i1fVar2 = (i1f) ql2.N0(iB, w7dVar.d());
        if (i1fVar2 == null) {
            return;
        }
        deb debVarL3 = zA ? w7dVar.c().l(i1fVar2) : w7dVar.c().d(i1fVar2);
        while (true) {
            Object value10 = n5gVar.getValue();
            deb debVar = debVarL3;
            if (n5gVar.i(value10, w7d.a((w7d) value10, null, null, null, null, null, null, debVarL3, false, 191))) {
                i53.A(e9e.r(this), null, null, new a8d(this, debVar, ja3Var, b2), 3);
                return;
            }
            debVarL3 = debVar;
        }
    }
}
