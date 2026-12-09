package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a66 extends iwi {
    public float[] b;
    public ew h;
    public gt5 i;
    public float l;
    public float m;
    public float n;
    public float q;
    public float r;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
    public List f = mp4.q;
    public boolean g = true;
    public final d2 j = new d2(this, (byte) 24);
    public String k = "";
    public float o = 1.0f;
    public float p = 1.0f;
    public boolean s = true;

    @Override // defpackage.iwi
    public final void a(ph4 ph4Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = vl8.a();
                this.b = fArrA;
            } else {
                vl8.e(fArrA);
            }
            vl8.i(this.q + this.m, this.r + this.n, fArrA);
            vl8.f(fArrA, this.l);
            vl8.g(this.o, this.p, fArrA);
            vl8.i(-this.m, -this.n, fArrA);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                ew ewVarA = this.h;
                if (ewVarA == null) {
                    ewVarA = hw.a();
                    this.h = ewVarA;
                }
                v7h.r0(this.f, ewVarA);
            }
            this.g = false;
        }
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            float[] fArr = this.b;
            if (fArr != null) {
                ((ai2) p26Var.t).H().n(fArr);
            }
            ew ewVar = this.h;
            if (!this.f.isEmpty() && ewVar != null) {
                p26Var.g(ewVar, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((iwi) arrayList.get(i)).a(ph4Var);
            }
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    @Override // defpackage.iwi
    public final gt5 b() {
        return this.i;
    }

    @Override // defpackage.iwi
    public final void d(d2 d2Var) {
        this.i = d2Var;
    }

    public final void e(int i, iwi iwiVar) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, iwiVar);
        } else {
            arrayList.add(iwiVar);
        }
        g(iwiVar);
        iwiVar.d(this.j);
        c();
    }

    public final void f(long j) {
        if (!this.d || j == 16) {
            return;
        }
        long j2 = this.e;
        if (j2 == 16) {
            this.e = j;
        } else {
            if (wl2.h(j2) == wl2.h(j) && wl2.g(j2) == wl2.g(j) && wl2.e(j2) == wl2.e(j)) {
                return;
            }
            this.d = false;
            this.e = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        }
    }

    public final void g(iwi iwiVar) {
        if (!(iwiVar instanceof r6b)) {
            if (iwiVar instanceof a66) {
                a66 a66Var = (a66) iwiVar;
                if (a66Var.d && this.d) {
                    f(a66Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    return;
                }
            }
            return;
        }
        r6b r6bVar = (r6b) iwiVar;
        xo1 xo1Var = r6bVar.b;
        if (this.d && xo1Var != null) {
            if (xo1Var instanceof h1g) {
                f(((h1g) xo1Var).a);
            } else {
                this.d = false;
                this.e = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
            }
        }
        xo1 xo1Var2 = r6bVar.g;
        if (!this.d || xo1Var2 == null) {
            return;
        }
        if (xo1Var2 instanceof h1g) {
            f(((h1g) xo1Var2).a);
        } else {
            this.d = false;
            this.e = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iwi iwiVar = (iwi) arrayList.get(i);
            sb.append("\t");
            sb.append(iwiVar.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
