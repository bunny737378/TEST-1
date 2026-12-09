package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class px {
    public final oag a;
    public final String b;
    public final va6 c;
    public final String d;
    public final dm e;

    public px(oag oagVar) {
        e1d e1dVar;
        int i;
        oagVar.getClass();
        this.a = oagVar;
        this.b = oagVar.getId();
        mtb mtbVarB1 = vbb.b1(oagVar.a());
        mtbVarB1.getClass();
        int i2 = wsb.a[mtbVarB1.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            qp3.c();
            throw null;
        }
        this.c = n7b.h0(oagVar.d());
        this.d = oagVar.getTitle();
        xbb xbbVarF = oagVar.f();
        this.e = xbbVarF != null ? p7b.s0(xbbVarF) : null;
        oagVar.g();
        dfg dfgVarE = oagVar.e();
        if (dfgVarE != null) {
            dfgVarE.getId();
            List<uqb> listD = dfgVarE.d();
            ArrayList arrayList = new ArrayList(rl2.t0(listD, 10));
            for (uqb uqbVar : listD) {
                uqbVar.getClass();
                p7b.s0(uqbVar.q);
                d1d d1dVar = uqbVar.t;
                d1dVar.getClass();
                int i3 = g1d.a[d1dVar.ordinal()];
                if (i3 == 1) {
                    e1dVar = e1d.INFINITE_RECURRING;
                } else if (i3 == 2) {
                    e1dVar = e1d.FINITE_RECURRING;
                } else if (i3 == 3) {
                    e1dVar = e1d.NON_RECURRING;
                } else {
                    if (i3 != 4) {
                        qp3.c();
                        throw null;
                    }
                    e1dVar = e1d.UNKNOWN;
                }
                n7b.h0(uqbVar.v);
                gla glaVarA = uqbVar.a();
                if (glaVarA != null && (i = hla.a[glaVarA.ordinal()]) != 1 && i != 2 && i != 3) {
                    qp3.c();
                    throw null;
                }
                e1dVar.getClass();
                arrayList.add(new okb((byte) 2));
            }
            dfgVarE.e();
            hqb hqbVarC = dfgVarE.c();
            if (hqbVarC != null) {
                dbb.k0(hqbVarC);
            }
            blc blcVarB = dfgVarE.b();
            blcVarB.getClass();
            blcVarB.a();
            vbb.b1(blcVarB.b());
        }
        blc blcVarB2 = oagVar.b();
        blcVarB2.getClass();
        blcVarB2.a();
        vbb.b1(blcVarB2.b());
        hqb hqbVarC2 = oagVar.c();
        if (hqbVarC2 != null) {
            dbb.k0(hqbVarC2);
        }
    }

    public final String a() {
        return this.b;
    }

    public final dm b() {
        return this.e;
    }

    public final va6 c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }
}
