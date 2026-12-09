package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c07 implements zg4 {
    public tqh B;
    public final qg4 q;
    public xz6 t;
    public a07 u;
    public zz6 v;
    public yz6 w;
    public dr4 x;
    public txi y;
    public long z = 0;
    public long A = 9205357640488583168L;

    public c07(qg4 qg4Var) {
        this.q = qg4Var;
    }

    public static void c(c07 c07Var, vz6 vz6Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        qg4 qg4Var = c07Var.q;
        zz6 zz6Var = c07Var.v;
        if (zz6Var == null) {
            zz6Var = new zz6();
            zz6Var.e = null;
            zz6Var.f = Long.MAX_VALUE;
            zz6Var.g = false;
            c07Var.v = zz6Var;
        }
        zz6Var.e = vz6Var;
        zz6Var.f = j;
        tqh tqhVar = c07Var.B;
        dsa dsaVar = qg4Var.I;
        if (tqhVar == null) {
            c07Var.B = new tqh(dsaVar);
        } else {
            tqhVar.a = dsaVar;
            tqhVar.b = j2;
        }
        zz6Var.g = false;
        c07Var.x = zz6Var;
    }

    public final void a() {
        xz6 xz6Var = this.t;
        wz6 wz6Var = wz6.u;
        if (xz6Var == null) {
            xz6Var = new xz6();
            xz6Var.e = wz6Var;
            xz6Var.f = false;
            xz6Var.g = false;
            this.t = xz6Var;
        }
        xz6Var.e = wz6Var;
        xz6Var.f = false;
        xz6Var.g = false;
        this.x = xz6Var;
    }

    public final void b(vz6 vz6Var, long j, tqh tqhVar) {
        yz6 yz6Var = this.w;
        if (yz6Var == null) {
            yz6Var = new yz6();
            yz6Var.e = null;
            yz6Var.f = Long.MAX_VALUE;
            this.w = yz6Var;
        }
        yz6Var.e = vz6Var;
        yz6Var.f = j;
        tqhVar.b = 0L;
        this.x = yz6Var;
    }

    public final void d(iv ivVar, cmb cmbVar) {
        char c;
        long j;
        Object obj;
        Object obj2;
        float fIntBitsToFloat;
        boolean z;
        long jFloatToRawIntBits;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3;
        cmb cmbVar2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i = ivVar.a;
        ArrayList arrayList = (ArrayList) ivVar.b;
        dr4 dr4Var = this.x;
        Object obj6 = dr4Var;
        if (dr4Var == null) {
            xz6 xz6Var = this.t;
            xz6 xz6Var2 = xz6Var;
            if (xz6Var == null) {
                xz6 xz6Var3 = new xz6();
                xz6Var3.e = wz6.u;
                xz6Var3.f = false;
                xz6Var3.g = false;
                this.t = xz6Var3;
                xz6Var2 = xz6Var3;
            }
            this.x = xz6Var2;
            obj6 = xz6Var2;
        }
        boolean z2 = obj6 instanceof xz6;
        cmb cmbVar3 = cmb.q;
        cmb cmbVar4 = cmb.t;
        qg4 qg4Var = this.q;
        if (z2) {
            xz6 xz6Var4 = (xz6) obj6;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!zr4.y((vz6) arrayList.get(i2))) {
                    return;
                }
            }
            vz6 vz6Var = (vz6) ql2.K0(arrayList);
            int i3 = b07.a[xz6Var4.e.ordinal()];
            wz6 wz6Var = wz6.t;
            wz6 wz6Var2 = wz6.q;
            wz6 wz6Var3 = i3 == 1 ? !qg4Var.L1() ? wz6Var2 : wz6Var : xz6Var4.e;
            xz6Var4.e = wz6Var3;
            if (cmbVar == cmbVar3) {
                if (wz6Var3 == wz6Var) {
                    vz6Var.j = true;
                    xz6Var4.f = true;
                }
                xz6Var4.g = true;
            }
            if (cmbVar == cmbVar4) {
                if (wz6Var3 == wz6Var2) {
                    c(this, vz6Var, vz6Var.a, 0L, 12);
                    return;
                }
                if (xz6Var4.f) {
                    h(vz6Var, vz6Var, new uz6(i), 0L);
                    g(vz6Var, new uz6(i), 0L);
                    long j2 = vz6Var.a;
                    a07 a07Var = this.u;
                    if (a07Var == null) {
                        a07Var = new a07();
                        a07Var.e = Long.MAX_VALUE;
                        this.u = a07Var;
                    }
                    a07Var.e = j2;
                    this.x = a07Var;
                    return;
                }
                return;
            }
            return;
        }
        boolean z3 = obj6 instanceof zz6;
        cmb cmbVar5 = cmb.u;
        if (z3) {
            zz6 zz6Var = (zz6) obj6;
            if (cmbVar != cmbVar3) {
                int size2 = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        cmbVar2 = cmbVar5;
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList.get(i4);
                    cmbVar2 = cmbVar5;
                    if (imb.a(((vz6) obj3).a, zz6Var.f)) {
                        break;
                    }
                    i4++;
                    cmbVar5 = cmbVar2;
                }
                vz6 vz6Var2 = (vz6) obj3;
                if (vz6Var2 == null) {
                    int size3 = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size3) {
                            obj5 = null;
                            break;
                        }
                        obj5 = arrayList.get(i5);
                        if (((vz6) obj5).d) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    vz6Var2 = (vz6) obj5;
                    if (vz6Var2 == null) {
                        a();
                        return;
                    }
                    zz6Var.f = vz6Var2.a;
                }
                vz6 vz6Var3 = vz6Var2;
                if (cmbVar == cmbVar4) {
                    if (vz6Var3.j) {
                        vz6 vz6Var4 = zz6Var.e;
                        if (vz6Var4 == null) {
                            ds.i("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j3 = zz6Var.f;
                        tqh tqhVar = this.B;
                        if (tqhVar == null) {
                            ds.i("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                        b(vz6Var4, j3, tqhVar);
                    } else if (!vz6Var3.h || vz6Var3.d) {
                        float fG = ((fzi) bki.p(qg4Var, x13.p)).g();
                        tqh tqhVar2 = this.B;
                        if (tqhVar2 == null) {
                            ds.i("Touch slop detector not initialized.");
                            return;
                        }
                        long jA = tqh.a(tqhVar2, zr4.M(vz6Var3, qg4Var.I, new uz6(i), true), fG);
                        if ((9223372034707292159L & jA) != 9205357640488583168L) {
                            vz6Var3.j = true;
                            vz6 vz6Var5 = zz6Var.e;
                            vz6Var5.getClass();
                            h(vz6Var5, vz6Var3, new uz6(i), jA);
                            g(vz6Var3, new uz6(i), jA);
                            long j4 = vz6Var3.a;
                            a07 a07Var2 = this.u;
                            if (a07Var2 == null) {
                                a07Var2 = new a07();
                                a07Var2.e = Long.MAX_VALUE;
                                this.u = a07Var2;
                            }
                            a07Var2.e = j4;
                            this.x = a07Var2;
                        } else {
                            zz6Var.g = true;
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size4) {
                                obj4 = null;
                                break;
                            }
                            obj4 = arrayList.get(i6);
                            if (((vz6) obj4).d) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        vz6 vz6Var6 = (vz6) obj4;
                        if (vz6Var6 == null) {
                            a();
                        } else {
                            zz6Var.f = vz6Var6.a;
                        }
                    }
                }
                if (cmbVar == cmbVar2 && zz6Var.g) {
                    if (!vz6Var3.j) {
                        zz6Var.g = false;
                        return;
                    }
                    vz6 vz6Var7 = zz6Var.e;
                    if (vz6Var7 == null) {
                        ds.i("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = zz6Var.f;
                    tqh tqhVar3 = this.B;
                    if (tqhVar3 != null) {
                        b(vz6Var7, j5, tqhVar3);
                        return;
                    } else {
                        ds.i("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                }
                return;
            }
            return;
        }
        boolean z4 = obj6 instanceof yz6;
        long j6 = 4294967295L;
        char c2 = ' ';
        dsa dsaVar = dsa.t;
        if (z4) {
            yz6 yz6Var = (yz6) obj6;
            if (cmbVar == cmbVar5) {
                int size5 = arrayList.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size5) {
                        z = true;
                        break;
                    } else {
                        if (((vz6) arrayList.get(i7)).j) {
                            z = false;
                            break;
                        }
                        i7++;
                    }
                }
                int size6 = arrayList.size();
                for (int i8 = 0; i8 < size6; i8++) {
                    if (((vz6) arrayList.get(i8)).d) {
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        if (z) {
                            vz6 vz6Var8 = (vz6) ql2.K0(arrayList);
                            dsa dsaVar2 = qg4Var.I;
                            if (dsaVar2 == null) {
                                jFloatToRawIntBits = vz6Var8.c;
                            } else {
                                if (i == 1) {
                                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (vz6Var8.c >> 32));
                                } else if (i == 2) {
                                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (vz6Var8.c & 4294967295L));
                                } else {
                                    jFloatToRawIntBits = vz6Var8.c;
                                }
                                jFloatToRawIntBits = dsaVar2 == dsaVar ? ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
                            }
                            vz6 vz6Var9 = yz6Var.e;
                            vz6Var9.getClass();
                            long jFloatToRawIntBits2 = vz6Var9.c;
                            dsa dsaVar3 = qg4Var.I;
                            if (dsaVar3 != null) {
                                if (i == 1) {
                                    fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
                                } else if (i == 2) {
                                    fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                                }
                                jFloatToRawIntBits2 = dsaVar3 == dsaVar ? ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L;
                            }
                            long jH = rma.h(jFloatToRawIntBits, jFloatToRawIntBits2);
                            vz6 vz6Var10 = yz6Var.e;
                            if (vz6Var10 != null) {
                                c(this, vz6Var10, yz6Var.f, jH, 8);
                                return;
                            } else {
                                ds.i("AwaitGesturePickup.initialDown was not initialized.");
                                return;
                            }
                        }
                        return;
                    }
                }
                a();
                return;
            }
            return;
        }
        if (!(obj6 instanceof a07)) {
            qp3.c();
            return;
        }
        a07 a07Var3 = (a07) obj6;
        if (cmbVar == cmbVar4) {
            long j7 = a07Var3.e;
            int size7 = arrayList.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    c = c2;
                    j = j6;
                    obj = null;
                    break;
                }
                obj = arrayList.get(i9);
                c = c2;
                j = j6;
                if (imb.a(((vz6) obj).a, j7)) {
                    break;
                }
                i9++;
                c2 = c;
                j6 = j;
            }
            vz6 vz6Var11 = (vz6) obj;
            if (vz6Var11 == null) {
                return;
            }
            boolean z5 = vz6Var11.d;
            boolean z6 = vz6Var11.h;
            long jFloatToRawIntBits3 = vz6Var11.c;
            vf4 vf4Var = vf4.a;
            if (!z6 || z5) {
                if (vz6Var11.j) {
                    qg4Var.C1(vf4Var);
                    return;
                } else {
                    g(vz6Var11, new uz6(i), zr4.M(vz6Var11, qg4Var.I, new uz6(i), false));
                    vz6Var11.j = true;
                    return;
                }
            }
            int size8 = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size8) {
                    obj2 = null;
                    break;
                }
                Object obj7 = arrayList.get(i10);
                if (((vz6) obj7).d) {
                    obj2 = obj7;
                    break;
                }
                i10++;
            }
            vz6 vz6Var12 = (vz6) obj2;
            if (vz6Var12 != null) {
                a07Var3.e = vz6Var12.a;
                return;
            }
            if (vz6Var11.j || !z6 || z5) {
                qg4Var.C1(vf4Var);
            } else {
                txi txiVarE = e();
                dsa dsaVar4 = qg4Var.I;
                long j8 = this.z;
                if (dsaVar4 != null) {
                    if (i == 1) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> c));
                    } else if (i == 2) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits3 & j));
                    }
                    jFloatToRawIntBits3 = dsaVar4 == dsaVar ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j;
                }
                txiVarE.a(vz6Var11.b, rma.i(jFloatToRawIntBits3, j8));
                float f = ((fzi) bki.p(qg4Var, x13.p)).f();
                long jC = e().c(qsh.a(f, f));
                e().d();
                qg4Var.C1(new yf4(hh4.c(jC), true));
            }
            a();
        }
    }

    public final txi e() {
        txi txiVar = this.y;
        if (txiVar != null) {
            return txiVar;
        }
        ds.i("Velocity Tracker not initialized.");
        return null;
    }

    public final void f() {
        a();
        qg4 qg4Var = this.q;
        if (qg4Var.O) {
            qg4Var.C1(vf4.a);
        }
        this.y = null;
    }

    public final void g(vz6 vz6Var, uz6 uz6Var, long j) {
        qg4 qg4Var = this.q;
        long jF = i53.t(rn3.R(qg4Var)).F(0L);
        if (!rma.c(this.A, 9205357640488583168L) && !rma.c(jF, this.A)) {
            this.z = rma.i(this.z, rma.h(jF, this.A));
        }
        this.A = jF;
        dsa dsaVar = qg4Var.I;
        dsaVar.getClass();
        int i = hh4.a;
        if (Math.abs(Float.intBitsToFloat((int) (dsaVar == dsa.q ? 4294967295L & j : j >> 32))) > 2.0f) {
            txi txiVarE = e();
            dsa dsaVar2 = qg4Var.I;
            txiVarE.a(vz6Var.b, rma.i(zr4.N(vz6Var, dsaVar2, uz6Var), this.z));
            qg4Var.C1(new wf4(j, true));
        }
    }

    @Override // defpackage.iw5
    public final String g0() {
        dr4 dr4Var = this.x;
        if (dr4Var instanceof xz6) {
            return ((xz6) dr4Var).g ? "waiting" : "idle";
        }
        if ((dr4Var instanceof zz6) || (dr4Var instanceof yz6)) {
            return "waiting";
        }
        return dr4Var instanceof a07 ? "recognized" : "idle";
    }

    public final void h(vz6 vz6Var, vz6 vz6Var2, uz6 uz6Var, long j) {
        if (this.y == null) {
            this.y = new txi();
        }
        this.z = 0L;
        txi txiVarE = e();
        qg4 qg4Var = this.q;
        dsa dsaVar = qg4Var.I;
        long j2 = this.z;
        txiVarE.a(vz6Var.b, rma.i(zr4.N(vz6Var, dsaVar, uz6Var), j2));
        long jH = rma.h(zr4.N(vz6Var2, qg4Var.I, uz6Var), j);
        if (((Boolean) qg4Var.J.j(new smb(1))).booleanValue()) {
            this.A = i53.t(rn3.R(qg4Var)).F(0L);
            qg4Var.C1(new xf4(jH));
        }
    }

    @Override // defpackage.zg4
    public final dsa q0() {
        return this.q.I;
    }
}
