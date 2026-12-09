package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class moe implements rg7, w2d {
    public final f4b A;
    public final f4b B;
    public ipe C;
    public boolean D;
    public ew E;
    public moe F;
    public foe G;
    public final ghe I;
    public boolean t;
    public final f4b w;
    public final f4b x;
    public final f4b z;
    public final f4b q = tl8.B(Boolean.FALSE);
    public final b4b u = new b4b(0.0f);
    public final f4b v = tl8.B(Boolean.TRUE);
    public final f4b y = tl8.B(zpe.b);
    public final f4b H = tl8.B(null);

    public moe(loe loeVar, fn1 fn1Var, boolean z, ype ypeVar, bqe bqeVar) {
        this.w = tl8.B(loeVar);
        this.x = tl8.B(fn1Var);
        this.z = tl8.B(Boolean.valueOf(z));
        this.A = tl8.B(ypeVar);
        this.B = tl8.B(bqeVar);
        this.I = new ghe((Object) this, (Object) fn1Var, (byte) 6);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    public final void b(ei7 ei7Var, f56 f56Var) {
        b1d b1dVarC;
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        oy1 oy1Var = ei7Var.q;
        boolean zJ = j();
        f4b f4bVar = this.H;
        if (zJ && ((j56) f4bVar.getValue()) == null) {
            f4bVar.setValue(f56Var.b());
        }
        j56 j56Var = (j56) f4bVar.getValue();
        if (j56Var == null || (b1dVarC = h().c.a().c()) == null || !j()) {
            return;
        }
        long jG = b1dVarC.g();
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jG >> 32));
        long j = 4294967295L;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jG & 4294967295L));
        ipe ipeVarC = c();
        dh7 dh7Var = ipeVarC != null ? ipeVarC.e : null;
        dh7 dh7Var2 = h().b.w;
        if (dh7Var2 == null) {
            ds.i("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
            return;
        }
        float fH = 1.0f;
        if (ipeVarC != null) {
            z23 z23Var = ipeVarC.c;
            if (ipeVarC.c() && dh7Var != null && dh7Var.w() && dh7Var2.w()) {
                fH = z23Var.i() ? ((b4b) z23Var.d).h() : 1.0f;
                long jZ = hoe.z(dh7Var, dh7Var2, ((Boolean) ((f4b) z23Var.e).getValue()).booleanValue() ? ((yfi) ((f4b) z23Var.f).getValue()).a : v7h.I(0.5f, 0.5f));
                fIntBitsToFloat = Float.intBitsToFloat((int) (jZ >> 32));
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jZ & j));
            } else {
                j = 4294967295L;
                fIntBitsToFloat = 0.0f;
                fIntBitsToFloat2 = 0.0f;
            }
        } else {
            j = 4294967295L;
            fIntBitsToFloat = 0.0f;
            fIntBitsToFloat2 = 0.0f;
        }
        ew ewVar = this.E;
        ((p26) oy1Var.t.t).E(0.0f, 0.0f);
        try {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & j);
            ai2 ai2Var = oy1Var.t;
            long jO = ai2Var.O();
            ai2Var.H().j();
            try {
                ((p26) ai2Var.t).A(fH, fH, jFloatToRawIntBits);
                if (ewVar != null) {
                    ai2 ai2Var2 = oy1Var.t;
                    long jO2 = ai2Var2.O();
                    ai2Var2.H().j();
                    try {
                        ((p26) ai2Var2.t).g(ewVar, 1);
                        ((p26) oy1Var.t.t).E(fIntBitsToFloat3, fIntBitsToFloat4);
                        try {
                            qt.t(ei7Var, j56Var);
                            ((p26) oy1Var.t.t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                            ai2Var2.H().q();
                            ai2Var2.j0(jO2);
                        } catch (Throwable th) {
                            ((p26) oy1Var.t.t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ai2Var2.H().q();
                        ai2Var2.j0(jO2);
                        throw th2;
                    }
                } else {
                    ((p26) oy1Var.t.t).E(fIntBitsToFloat3, fIntBitsToFloat4);
                    try {
                        qt.t(ei7Var, j56Var);
                        ((p26) oy1Var.t.t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    } catch (Throwable th3) {
                        ((p26) oy1Var.t.t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        throw th3;
                    }
                }
                ai2Var.H().q();
                ai2Var.j0(jO);
                ((p26) oy1Var.t.t).E(-0.0f, -0.0f);
            } catch (Throwable th4) {
                ai2Var.H().q();
                ai2Var.j0(jO);
                throw th4;
            }
        } catch (Throwable th5) {
            ((p26) oy1Var.t.t).E(-0.0f, -0.0f);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    public final ipe c() {
        ipe ipeVarT1;
        ipe ipeVarT2;
        Object obj;
        foe foeVar;
        ipe ipeVar;
        ((wpe) l().b.getValue()).getClass();
        for (qgi qgiVar = f().b; qgiVar != null; qgiVar = qgiVar.b) {
            if (qgiVar instanceof fz3) {
                foe foeVar2 = this.G;
                if (foeVar2 == null || (ipeVarT1 = foeVar2.t1()) == null) {
                    break;
                    break;
                }
                if (ipeVarT1.b() && (ipeVar = this.C) != null) {
                    return ipeVar;
                }
                if (o() ? !k() : k()) {
                    List listB = h().b();
                    int size = listB.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = listB.get(i);
                        moe moeVar = (moe) obj;
                        boolean zO = moeVar.o();
                        boolean zK = moeVar.k();
                        if (!zO) {
                            zK = !zK;
                        }
                        if (zK) {
                            break;
                        }
                        i++;
                    }
                    moe moeVar2 = (moe) obj;
                    if (moeVar2 == null || (foeVar = moeVar2.G) == null || (ipeVarT2 = foeVar.t1()) == null) {
                        ipeVarT2 = ipeVarT1;
                    }
                } else {
                    ipeVarT2 = ipeVarT1;
                }
                if (o()) {
                    this.C = ipeVarT2;
                    return ipeVarT2;
                }
                if (!ipeVarT1.b()) {
                    this.C = null;
                }
                return ipeVarT2;
            }
        }
        return null;
    }

    @Override // defpackage.w2d
    public final void d() {
        eqe eqeVar = h().b;
        c4b c4bVar = eqeVar.y;
        boolean z = this.t;
        this.t = false;
        if (z) {
            h().b.f(this.t);
        }
        loe loeVarH = h();
        loeVarH.d.l(this);
        loeVarH.d();
        eqeVar.z.l(this);
        c4bVar.i(c4bVar.h() + 1);
        if (loeVarH.d.j()) {
            i53.A(loeVarH.b.t, null, null, new t6a((byte) 21, null, loeVarH, this), 3);
        }
        h().c.b();
    }

    @Override // defpackage.w2d
    public final void e() {
        eqe eqeVar = h().b;
        c4b c4bVar = eqeVar.y;
        loe loeVarH = h();
        loeVarH.d.b(this);
        loeVarH.d();
        p();
        p3a p3aVar = eqeVar.z;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            }
            rg7 rg7Var = (rg7) objArr[i2];
            moe moeVar = rg7Var instanceof moe ? (moe) rg7Var : null;
            if (e77.i(moeVar != null ? moeVar.h() : null, h())) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || i2 >= p3aVar.b - 1) {
            p3aVar.b(this);
        } else {
            p3aVar.a(i2 + 1, this);
        }
        c4bVar.i(c4bVar.h() + 1);
        h().c.b();
    }

    public final fn1 f() {
        return (fn1) this.x.getValue();
    }

    public final moe g() {
        return this.F;
    }

    public final loe h() {
        return (loe) this.w.getValue();
    }

    public final boolean i() {
        if (f().b()) {
            return true;
        }
        return (h().c.a().d() && !h().c.a().b()) || !((Boolean) this.z.getValue()).booleanValue();
    }

    public final boolean j() {
        if (i() && h().c.a().d() && n() && ((Boolean) this.v.getValue()).booleanValue()) {
            return h().b.b() || o();
        }
        return false;
    }

    public final boolean k() {
        return f().b();
    }

    public final bqe l() {
        return (bqe) this.B.getValue();
    }

    public final float m() {
        return this.u.h();
    }

    public final boolean n() {
        bqe bqeVarL = l();
        if (!((Boolean) this.q.getValue()).booleanValue()) {
            return false;
        }
        ((wpe) bqeVarL.b.getValue()).getClass();
        return true;
    }

    public final boolean o() {
        ipe ipeVarT1;
        foe foeVar = this.G;
        return (foeVar == null || (ipeVarT1 = foeVar.t1()) == null || !ipeVarT1.c()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public final void p() {
        boolean z;
        ipe ipeVarC;
        boolean z2 = this.t;
        if (n() && h().a()) {
            z = true;
            if (!f().d() && ((ipeVarC = c()) == null || !ipeVarC.c())) {
                z = false;
            }
        } else {
            z = false;
        }
        this.t = z;
        if (z != z2) {
            h().b.f(this.t);
        }
    }

    @Override // defpackage.w2d
    public final void a() {
    }
}
