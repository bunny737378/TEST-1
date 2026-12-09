package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class in1 extends rr9 implements td0, s13, nh4 {
    public vg8 G;
    public ut5 H;
    public boolean I = true;
    public final mn1 J = new mn1();

    public in1(vg8 vg8Var, ut5 ut5Var) {
        this.G = vg8Var;
        this.H = ut5Var;
    }

    @Override // defpackage.td0
    public final xa9 G0(ud0 ud0Var, sa9 sa9Var, long j) {
        mn1 mn1Var = this.J;
        long jF = mn1Var.f;
        if (jF == 9205357640488583168L) {
            jF = d26.P(ud0Var.j());
        }
        b1d b1dVar = mn1Var.a() ? null : (b1d) mn1Var.g.getValue();
        if (b1dVar != null) {
            jF = b1dVar.f();
        }
        long jL = d26.L(jF);
        long j2 = ((g63) this.H.p(new a57(jL), new g63(j))).a;
        lib libVarI = sa9Var.I(j2);
        long jD = h63.d(j2, jL);
        return ud0Var.a0((int) (jD >> 32), (int) (jD & 4294967295L), np4.q, new zh1(this, libVarI, (byte) 4));
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.I = true;
    }

    @Override // defpackage.td0
    public final boolean r(long j) {
        long jP = d26.P(j);
        mn1 mn1Var = this.J;
        if (mn1Var.b != 9205357640488583168L && !a57.b(d26.L(jP), d26.L(mn1Var.b))) {
            mn1Var.d = true;
        }
        mn1Var.b = jP;
        if (mn1Var.f == 9205357640488583168L) {
            mn1Var.f = jP;
        }
        return !mn1Var.a();
    }

    @Override // defpackage.td0
    public final boolean w0(pg8 pg8Var) {
        b1d b1dVar;
        vg8 vg8Var = this.G;
        hc3 hc3VarH1 = h1();
        boolean z = this.I;
        mn1 mn1Var = this.J;
        mn1Var.getClass();
        dh7 dh7VarC = pg8Var.c();
        if (dh7VarC != null) {
            dh7 dh7VarD = vg8Var.d(pg8Var);
            long jH = 0;
            if (z) {
                ArrayList arrayList = mn1Var.h;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                dh7 dh7VarM = dh7VarC;
                int i = 0;
                while (!e77.i(vg8Var.c(dh7VarM), dh7VarD)) {
                    if (dh7VarM.f()) {
                        if (arrayList.size() == i) {
                            arrayList.add(dh7VarM);
                            jH = rma.i(jH, i53.H(dh7VarM));
                        } else if (!e77.i(arrayList.get(i), dh7VarM)) {
                            long jH2 = rma.h(jH, i53.H((dh7) arrayList.get(i)));
                            arrayList.set(i, dh7VarM);
                            jH = rma.i(jH2, i53.H(dh7VarM));
                        }
                        i++;
                    }
                    dh7VarM = dh7VarM.m();
                    if (dh7VarM == null) {
                        break;
                    }
                }
                int size = arrayList.size() - 1;
                if (i <= size) {
                    while (true) {
                        jH = rma.h(jH, i53.H((dh7) arrayList.get(size)));
                        arrayList.remove(arrayList.size() - 1);
                        if (size == i) {
                            break;
                        }
                        size--;
                    }
                }
                mn1Var.h = arrayList;
            }
            mn1Var.i = rma.i(mn1Var.i, jH);
            long jI = rma.i(vg8Var.a(dh7VarD, dh7VarC, (6 & 4) != 0), mn1Var.i);
            if ((mn1Var.c & 9223372034707292159L) != 9205357640488583168L && !r47.b(bv3.J(jI), bv3.J(mn1Var.c))) {
                mn1Var.d = true;
            }
            mn1Var.c = jI;
            if ((mn1Var.e & 9223372034707292159L) == 9205357640488583168L) {
                mn1Var.e = jI;
            }
            if ((9223372034707292159L & jI) != 9205357640488583168L) {
                long j = mn1Var.b;
                if (j != 9205357640488583168L) {
                    b1d b1dVarG = qgl.g(jI, j);
                    yz yzVar = mn1Var.a;
                    ja3 ja3Var = null;
                    if (yzVar == null) {
                        yzVar = new yz(b1dVarG, ick.q, (Object) null, 12);
                    }
                    yz yzVar2 = yzVar;
                    mn1Var.a = yzVar2;
                    if (mn1Var.d) {
                        mn1Var.d = false;
                        i53.A(hc3VarH1, null, lc3.v, new c0((Object) yzVar2, (Object) b1dVarG, (Object) mn1Var, ja3Var, (byte) 15), 1);
                    }
                }
            }
            yz yzVar3 = mn1Var.a;
            if (yzVar3 == null || (b1dVar = (b1d) yzVar3.d()) == null) {
                b1dVar = b1d.e;
            }
            mn1Var.g.setValue(b1dVar.m(mn1Var.i ^ (-9223372034707292160L)));
        }
        this.I = false;
        return !mn1Var.a();
    }
}
