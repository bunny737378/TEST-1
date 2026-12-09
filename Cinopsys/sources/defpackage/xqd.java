package defpackage;

import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xqd extends qg4 implements sd7, b8e {
    public final s8a d0;
    public m0 e0;
    public m3 f0;
    public pt9 g0;
    public msh h0;
    public final vw3 i0;
    public final nrd j0;
    public final tqd k0;
    public final lk5 l0;
    public final g73 m0;

    public xqd(vu vuVar, po1 po1Var, bg5 bg5Var, c3a c3aVar, dsa dsaVar, yqd yqdVar, boolean z, boolean z2) {
        super(p3.a, z, c3aVar, dsaVar);
        this.d0 = new s8a();
        vw3 vw3Var = new vw3(new ev3(new ehd((w04) p3.c)));
        this.i0 = vw3Var;
        nrd nrdVar = new nrd(yqdVar, vuVar, bg5Var == null ? vw3Var : bg5Var, dsaVar, z2, this.d0, this, new uqd(this, (byte) 0));
        this.j0 = nrdVar;
        tqd tqdVar = new tqd(nrdVar, z);
        this.k0 = tqdVar;
        lk5 lk5Var = new lk5(2, 10, null);
        t1(lk5Var);
        this.l0 = lk5Var;
        g73 g73Var = new g73(dsaVar, nrdVar, z2, po1Var, new uqd(this, (byte) 1));
        t1(g73Var);
        this.m0 = g73Var;
        s8a s8aVar = this.d0;
        za7 za7Var = x8a.a;
        t1(new w8a(tqdVar, s8aVar));
        mo1 mo1Var = new mo1();
        mo1Var.G = g73Var;
        t1(mo1Var);
    }

    @Override // defpackage.qg4
    public final void E1(yf4 yf4Var) {
        if (this.F) {
            i53.A(this.d0.c(), null, null, new lbc((byte) 20, (ja3) null, (Object) yf4Var, (Object) this), 3);
        }
    }

    @Override // defpackage.qg4, defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        byte b;
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) this.J.j(smb.a(((jmb) list.get(i)).o()))).booleanValue()) {
                super.M(bmbVar, cmbVar, j);
                break;
            }
        }
        if (this.K) {
            if (this.S == null) {
                jw5 jw5VarD = cs4.D(this);
                t1(jw5VarD);
                this.S = jw5VarD;
            }
            cmb cmbVar2 = cmb.q;
            if (cmbVar == cmbVar2 && bmbVar.f == 6) {
                pt9 pt9VarL = this.g0;
                if (pt9VarL == null) {
                    pt9VarL = ck7.l(this.j0, rpe.U(this), new vqd(this, (byte) 0), rn3.S(this).R);
                    this.g0 = pt9VarL;
                }
                pt9VarL.h(h1());
            }
            pt9 pt9Var = this.g0;
            if (pt9Var != null) {
                pt9Var.b(bmbVar, cmbVar, j);
            }
            if (cmbVar == cmbVar2 && ((b = bmbVar.f) == 10 || b == 11 || b == 12)) {
                msh mshVarA = this.h0;
                if (mshVarA == null) {
                    mshVarA = nsh.a(this.j0, new vqd(this, (byte) 1), rn3.S(this).R);
                    this.h0 = mshVarA;
                }
                mshVarA.h(h1());
            }
            msh mshVar = this.h0;
            if (mshVar != null) {
                mshVar.b(bmbVar, cmbVar, j);
            }
        }
    }

    public final void O1(vu vuVar, po1 po1Var, bg5 bg5Var, c3a c3aVar, dsa dsaVar, yqd yqdVar, boolean z, boolean z2) {
        boolean z3;
        if (this.K != z) {
            this.k0.t = z;
            this.e0 = null;
            this.f0 = null;
            leg.v0(this);
        }
        if (bg5Var == null) {
            bg5Var = this.i0;
        }
        nrd nrdVar = this.j0;
        boolean z4 = true;
        if (e77.i(nrdVar.a, yqdVar)) {
            z3 = false;
        } else {
            nrdVar.a = yqdVar;
            z3 = true;
        }
        nrdVar.b = vuVar;
        dsa dsaVar2 = nrdVar.d;
        if (dsaVar2 != dsaVar) {
            nrdVar.d = dsaVar;
            dsaVar2 = dsaVar;
            z3 = true;
        }
        if (nrdVar.e != z2) {
            nrdVar.e = z2;
        } else {
            z4 = z3;
        }
        nrdVar.c = bg5Var;
        nrdVar.f = this.d0;
        g73 g73Var = this.m0;
        g73Var.G = dsaVar;
        g73Var.I = z2;
        g73Var.J = po1Var;
        n3 n3Var = p3.a;
        dsa dsaVar3 = dsa.q;
        if (dsaVar2 != dsaVar3) {
            dsaVar3 = dsa.t;
        }
        N1(n3Var, z, c3aVar, dsaVar3, z4);
    }

    @Override // defpackage.sd7
    public final boolean S(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (!this.K || ((!cs4.B(gq4.W(keyEvent), 399431958528L) && !cs4.B(gq4.W(keyEvent), 395136991232L)) || !dq4.l(gq4.X(keyEvent), 2) || gq4.a0(keyEvent))) {
            return false;
        }
        boolean z = this.j0.d == dsa.q;
        g73 g73Var = this.m0;
        if (z) {
            int iV1 = (int) (g73Var.v1() & 4294967295L);
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(cs4.B(gq4.W(keyEvent), 395136991232L) ? iV1 : -iV1)) & 4294967295L;
        } else {
            int iV2 = (int) (g73Var.v1() >> 32);
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(cs4.B(gq4.W(keyEvent), 395136991232L) ? iV2 : -iV2)) << 32;
        }
        i53.A(h1(), null, null, new wqd(this, jFloatToRawIntBits, null, (byte) 0), 3);
        return true;
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        if (this.K && (this.e0 == null || this.f0 == null)) {
            this.e0 = new m0(this, (byte) 1);
            this.f0 = new m3(this, null);
        }
        m0 m0Var = this.e0;
        if (m0Var != null) {
            hd7[] hd7VarArr = j8e.a;
            l8eVar.b(u7e.d, new k4(null, m0Var));
        }
        m3 m3Var = this.f0;
        if (m3Var != null) {
            hd7[] hd7VarArr2 = j8e.a;
            l8eVar.b(u7e.e, m3Var);
        }
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        W();
        pt9 pt9Var = this.g0;
        if (pt9Var != null) {
            pt9Var.d(rn3.S(this).R);
        }
        msh mshVar = this.h0;
        if (mshVar != null) {
            mshVar.d(rn3.S(this).R);
        }
        W();
        if (this.F) {
            w04 w04Var = rn3.S(this).R;
            vw3 vw3Var = this.i0;
            vw3Var.getClass();
            vw3Var.a = new ev3(new ehd(w04Var));
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        pt9 pt9Var = this.g0;
        if (pt9Var != null) {
            pt9Var.d(rn3.S(this).R);
        }
        msh mshVar = this.h0;
        if (mshVar != null) {
            mshVar.d(rn3.S(this).R);
        }
        if (this.F) {
            w04 w04Var = rn3.S(this).R;
            vw3 vw3Var = this.i0;
            vw3Var.getClass();
            vw3Var.a = new ev3(new ehd(w04Var));
        }
    }

    @Override // defpackage.sd7
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.qg4
    public final Object x1(kd kdVar, ii iiVar) {
        nrd nrdVar = this.j0;
        Object objG = nrdVar.g(k4a.t, new oza((byte) 23, (ja3) null, (Object) kdVar, (Object) nrdVar), iiVar);
        return objG == jc3.q ? objG : woi.a;
    }

    @Override // defpackage.qg4
    public final void D1(long j) {
    }
}
