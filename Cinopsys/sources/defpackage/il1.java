package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class il1 {
    public ew a;
    public ew b;
    public hv c;
    public fs d;
    public oy1 e;
    public xo1 f;
    public uua g;
    public ut5 h;

    public final void a(ei7 ei7Var, float f, final xo1 xo1Var, qi qiVar, uua uuaVar) {
        float fCeil;
        il1 il1Var;
        ut5 g5Var;
        final yi1 yi1Var;
        final int i;
        if (cf4.c(f, 0.0f)) {
            fCeil = 1.0f;
        } else {
            fCeil = cf4.c(f, Float.NaN) ? 0.0f : (float) Math.ceil(ei7Var.y0(f));
        }
        if (fCeil > 0.0f) {
            if (!e77.i(xo1Var, this.f) || !e77.i(uuaVar, this.g) || (g5Var = this.h) == null) {
                this.f = xo1Var;
                this.g = uuaVar;
                if (uuaVar instanceof rua) {
                    final rua ruaVar = (rua) uuaVar;
                    ew ewVar = ruaVar.a;
                    final b1d b1dVarH = ewVar.h();
                    ew ewVarA = this.a;
                    if (ewVarA == null) {
                        ewVarA = hw.a();
                        this.a = ewVarA;
                    }
                    final ew ewVar2 = ewVarA;
                    ewVar2.l();
                    ew.c(ewVar2, b1dVarH);
                    ewVar2.k(ewVar2, ewVar, 0);
                    final long jCeil = (((long) ((int) Math.ceil(b1dVarH.c - b1dVarH.a))) << 32) | (((long) ((int) Math.ceil(b1dVarH.d - b1dVarH.b))) & 4294967295L);
                    if (!(xo1Var instanceof pie) || (xo1Var instanceof fv7) || (xo1Var instanceof xpc) || (xo1Var instanceof wjg)) {
                        if (xo1Var instanceof h1g) {
                            i = 1;
                            yi1Var = new yi1(5, wl2.c(1.0f, ((h1g) xo1Var).a));
                        } else {
                            yi1Var = null;
                            i = 0;
                        }
                        final l1d l1dVar = new l1d();
                        l1dVar.q = Float.NaN;
                        final o1d o1dVar = new o1d();
                        g5Var = new ut5() { // from class: el1
                            /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
                            /* JADX WARN: Code duplicated, block: B:51:0x0109  */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r15v10 */
                            /* JADX WARN: Type inference failed for: r15v12, types: [w04] */
                            /* JADX WARN: Type inference failed for: r15v4 */
                            /* JADX WARN: Type inference failed for: r15v5, types: [float] */
                            /* JADX WARN: Type inference failed for: r15v8 */
                            /* JADX WARN: Type inference failed for: r45v5 */
                            /* JADX WARN: Type inference failed for: r7v10, types: [ai2] */
                            /* JADX WARN: Type inference failed for: r7v11 */
                            /* JADX WARN: Type inference failed for: r7v12 */
                            /* JADX WARN: Type inference failed for: r7v17 */
                            /* JADX WARN: Type inference failed for: r7v7 */
                            /* JADX WARN: Type inference failed for: r7v8, types: [float] */
                            /* JADX WARN: Type inference failed for: r7v9 */
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) throws Throwable {
                                boolean z;
                                long j;
                                char c;
                                fs fsVar;
                                oy1 oy1Var;
                                ai2 ai2Var;
                                float f2;
                                float f3;
                                ?? r15;
                                long jO;
                                long j2;
                                ai2 ai2Var2;
                                o1d o1dVar2;
                                ph4 ph4Var;
                                ew ewVar3 = ewVar2;
                                yi1 yi1Var2 = yi1Var;
                                ph4 ph4Var2 = (ph4) obj;
                                float fFloatValue = ((Float) obj2).floatValue();
                                il1 il1Var2 = this.q;
                                il1Var2.getClass();
                                b1d b1dVar = b1dVarH;
                                boolean zJ = b1dVar.j();
                                float f4 = b1dVar.b;
                                float f5 = b1dVar.a;
                                woi woiVar = woi.a;
                                if (zJ) {
                                    return woiVar;
                                }
                                if (fFloatValue < 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                float fMin = Math.min((float) Math.ceil(fFloatValue), (float) Math.ceil(b1dVar.e() / 2.0f));
                                ?? r7 = fMin < 0.0f ? 0 : fMin;
                                float f6 = r7 * 2.0f;
                                float fE = b1dVar.e();
                                rua ruaVar2 = ruaVar;
                                xo1 xo1Var2 = xo1Var;
                                if (f6 > fE) {
                                    ph4.z0(ph4Var2, ruaVar2.a, xo1Var2, 0.0f, null, 0, 60);
                                    return woiVar;
                                }
                                l1d l1dVar2 = l1dVar;
                                float f7 = l1dVar2.q;
                                o1d o1dVar3 = o1dVar;
                                long j3 = jCeil;
                                if (f7 != r7 || o1dVar3.q == null) {
                                    hv hvVarA = il1Var2.c;
                                    fs fsVar2 = il1Var2.d;
                                    st6 st6Var = hvVarA != null ? new st6(hvVarA.b()) : null;
                                    boolean z2 = i;
                                    if (st6Var == null || st6Var.a != 0) {
                                        st6 st6Var2 = hvVarA != null ? new st6(hvVarA.b()) : null;
                                        if (st6Var2 == null || z2 != st6Var2.a) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                    } else {
                                        z = true;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (hvVarA == null || fsVar2 == null) {
                                                                j = j3;
                                                                c = ' ';
                                                            } else {
                                                                j = j3;
                                                                c = ' ';
                                                                int i2 = (int) (j >> 32);
                                                                Bitmap bitmap = hvVarA.a;
                                                                if (i2 <= bitmap.getWidth()) {
                                                                    boolean z3 = z;
                                                                    if (((int) (j & 4294967295L)) <= bitmap.getHeight() && z3) {
                                                                        fsVar = fsVar2;
                                                                    }
                                                                }
                                                                hv hvVar = hvVarA;
                                                                oy1Var = il1Var2.e;
                                                                if (oy1Var == null) {
                                                                    oy1Var = new oy1();
                                                                    il1Var2.e = oy1Var;
                                                                }
                                                                ai2Var = oy1Var.t;
                                                                ny1 ny1Var = oy1Var.q;
                                                                oy1 oy1Var2 = oy1Var;
                                                                long jP = d26.P(j);
                                                                eh7 layoutDirection = ph4Var2.getLayoutDirection();
                                                                w04 w04Var = ny1Var.a;
                                                                eh7 eh7Var = ny1Var.b;
                                                                my1 my1Var = ny1Var.c;
                                                                long j4 = ny1Var.d;
                                                                ny1Var.a = ph4Var2;
                                                                ny1Var.b = layoutDirection;
                                                                ny1Var.c = fsVar;
                                                                ny1Var.d = jP;
                                                                fsVar.j();
                                                                ph4.H0(oy1Var2, -72057594037927936L, 0L, jP, 0.0f, null, 0, 58);
                                                                f2 = -f5;
                                                                f3 = -f4;
                                                                ((p26) ai2Var.t).E(f2, f3);
                                                                ph4.z0(oy1Var2, ruaVar2.a, xo1Var2, 0.0f, new gdg(f6, 0.0f, 0, 0, null, 30), 0, 52);
                                                                fs fsVar3 = fsVar;
                                                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (oy1Var2.i() >> c)) + 1.0f) / Float.intBitsToFloat((int) (oy1Var2.i() >> c));
                                                                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L));
                                                                long jQ0 = oy1Var2.Q0();
                                                                r15 = w04Var;
                                                                ?? r45 = r7;
                                                                jO = ai2Var.O();
                                                                ai2Var.H().j();
                                                                ((p26) ai2Var.t).A(fIntBitsToFloat, fIntBitsToFloat2, jQ0);
                                                                ai2Var2 = ai2Var;
                                                                j2 = jO;
                                                                ph4.z0(oy1Var2, ewVar3, xo1Var2, 0.0f, null, 0, 28);
                                                                ai2Var2.H().q();
                                                                ai2Var2.j0(j2);
                                                                ((p26) ai2Var2.t).E(-f2, -f3);
                                                                fsVar3.q();
                                                                ny1Var.a = r15;
                                                                ny1Var.b = eh7Var;
                                                                ny1Var.c = my1Var;
                                                                ny1Var.d = j4;
                                                                hvVar.a.prepareToDraw();
                                                                o1dVar2 = o1dVar3;
                                                                o1dVar2.q = hvVar;
                                                                l1dVar2.q = r45 == true ? 1.0f : 0.0f;
                                                            }
                                                            ph4.z0(oy1Var2, ewVar3, xo1Var2, 0.0f, null, 0, 28);
                                                            ai2Var2.H().q();
                                                            ai2Var2.j0(j2);
                                                            ((p26) ai2Var2.t).E(-f2, -f3);
                                                            fsVar3.q();
                                                            ny1Var.a = r15;
                                                            ny1Var.b = eh7Var;
                                                            ny1Var.c = my1Var;
                                                            ny1Var.d = j4;
                                                            hvVar.a.prepareToDraw();
                                                            o1dVar2 = o1dVar3;
                                                            o1dVar2.q = hvVar;
                                                            l1dVar2.q = r45 == true ? 1.0f : 0.0f;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            ai2Var2.H().q();
                                                            ai2Var2.j0(j2);
                                                            throw th;
                                                        }
                                                        ((p26) ai2Var.t).A(fIntBitsToFloat, fIntBitsToFloat2, jQ0);
                                                        ai2Var2 = ai2Var;
                                                        j2 = jO;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        j2 = jO;
                                                        ai2Var2 = ai2Var;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    ((p26) r7.t).E(-f5, -r15);
                                                    throw th;
                                                }
                                                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (oy1Var2.i() >> c)) + 1.0f) / Float.intBitsToFloat((int) (oy1Var2.i() >> c));
                                                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L));
                                                long jQ1 = oy1Var2.Q0();
                                                r15 = w04Var;
                                                ?? r46 = r7;
                                                jO = ai2Var.O();
                                                ai2Var.H().j();
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r7 = ai2Var;
                                                f5 = f2;
                                                r15 = f3;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r15 = f3;
                                            r7 = ai2Var;
                                            f5 = f2;
                                        }
                                        ph4.z0(oy1Var2, ruaVar2.a, xo1Var2, 0.0f, new gdg(f6, 0.0f, 0, 0, null, 30), 0, 52);
                                        fs fsVar4 = fsVar;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        f5 = f2;
                                        r15 = f3;
                                        r7 = ai2Var;
                                    }
                                    hvVarA = dtk.a((int) (j >> c), (int) (j & 4294967295L), z2 ? 1 : 0, 24);
                                    il1Var2.c = hvVarA;
                                    fs fsVarA = gs.a(hvVarA);
                                    il1Var2.d = fsVarA;
                                    fsVar = fsVarA;
                                    hv hvVar2 = hvVarA;
                                    oy1Var = il1Var2.e;
                                    if (oy1Var == null) {
                                        oy1Var = new oy1();
                                        il1Var2.e = oy1Var;
                                    }
                                    ai2Var = oy1Var.t;
                                    ny1 ny1Var2 = oy1Var.q;
                                    oy1 oy1Var3 = oy1Var;
                                    long jP2 = d26.P(j);
                                    eh7 layoutDirection2 = ph4Var2.getLayoutDirection();
                                    w04 w04Var2 = ny1Var2.a;
                                    eh7 eh7Var2 = ny1Var2.b;
                                    my1 my1Var2 = ny1Var2.c;
                                    long j5 = ny1Var2.d;
                                    ny1Var2.a = ph4Var2;
                                    ny1Var2.b = layoutDirection2;
                                    ny1Var2.c = fsVar;
                                    ny1Var2.d = jP2;
                                    fsVar.j();
                                    ph4.H0(oy1Var3, -72057594037927936L, 0L, jP2, 0.0f, null, 0, 58);
                                    f2 = -f5;
                                    f3 = -f4;
                                    ((p26) ai2Var.t).E(f2, f3);
                                } else {
                                    j = j3;
                                    o1dVar2 = o1dVar3;
                                }
                                ((p26) r8.E0().t).E(f5, f4);
                                try {
                                    ph4Var = ph4Var2;
                                    try {
                                        ph4.t(ph4Var, (rt6) o1dVar2.q, j, 0L, 0.0f, yi1Var2, 0, 890);
                                        ((p26) ph4Var.E0().t).E(-f5, -f4);
                                        return woiVar;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        ((p26) ph4Var.E0().t).E(-f5, -f4);
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    ph4Var = r8;
                                }
                            }
                        };
                    } else {
                        g5Var = new gl1(this, b1dVarH, ruaVar, xo1Var, qiVar, jCeil, ewVar2);
                    }
                    il1Var = this;
                } else if (uuaVar instanceof tua) {
                    tua tuaVar = (tua) uuaVar;
                    ghd ghdVar = tuaVar.a;
                    b1d b1dVarA = tuaVar.a();
                    if (ayc.N(ghdVar)) {
                        il1Var = this;
                        g5Var = new aj((Object) il1Var, (Object) b1dVarA, (Object) ghdVar, (Object) xo1Var, (byte) 8);
                    } else {
                        il1Var = this;
                        ew ewVarA2 = il1Var.a;
                        if (ewVarA2 == null) {
                            ewVarA2 = hw.a();
                            il1Var.a = ewVarA2;
                        }
                        ew ewVar3 = ewVarA2;
                        ew ewVarA3 = il1Var.b;
                        if (ewVarA3 == null) {
                            ewVarA3 = hw.a();
                            il1Var.b = ewVarA3;
                        }
                        l1d l1dVar2 = new l1d();
                        l1dVar2.q = Float.NaN;
                        g5Var = new fl1(il1Var, b1dVarA, l1dVar2, new o1d(), ewVar3, ewVarA3, ghdVar, xo1Var, (byte) 0);
                    }
                } else {
                    il1Var = this;
                    if (!(uuaVar instanceof sua)) {
                        qp3.c();
                        return;
                    }
                    g5Var = new g5((Object) il1Var, (Object) ((sua) uuaVar).a, (Object) xo1Var, (byte) 19);
                }
                il1Var.h = g5Var;
            }
            g5Var.p(ei7Var, Float.valueOf(fCeil));
        }
    }
}
