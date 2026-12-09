package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class trd implements l3d {
    public final g4d a;
    public final hc3 b;
    public final tv5 c;
    public final Object d;
    public k3b e;
    public volatile vkc f;

    public trd(g4d g4dVar) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = g4dVar;
        this.b = da3VarA;
        this.c = new tv5();
        this.d = new Object();
    }

    public static prd f(q4d q4dVar) {
        if (q4dVar == null) {
            return prd.b;
        }
        wa7 wa7Var = (wa7) q4dVar.c.get("diagnostics");
        Object objA = null;
        if (wa7Var != null) {
            try {
                hb7 hb7Var = hc7.a;
                hb7Var.getClass();
                objA = e9e.A(hb7Var, wa7Var, rn3.C(i64.Companion.serializer()), null);
            } catch (IllegalArgumentException e) {
                Log.e("[Purchases] - ERROR", "Ignoring the 'diagnostics' SDK setting: it could not be parsed.", e);
            }
        }
        return new prd((i64) objA);
    }

    @Override // defpackage.l3d
    public final void a(int i) {
        i53.A(this.b, null, null, new fl0(this, i, null, (byte) 10), 3);
    }

    @Override // defpackage.l3d
    public final void b(int i) {
        this.c.a(i);
    }

    public final void c(int i, prd prdVar, vkc vkcVar) {
        boolean z;
        synchronized (this.d) {
            k3b k3bVar = this.e;
            z = false;
            if (k3bVar == null || i >= ((Number) k3bVar.q).intValue()) {
                this.e = new k3b(Integer.valueOf(i), prdVar);
                if (!e77.i(k3bVar != null ? (prd) k3bVar.t : null, prdVar)) {
                    z = true;
                }
            }
        }
        if (z) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "SDK settings changed: " + prdVar + '.');
            }
            vkcVar.getClass();
            m64 m64Var = vkcVar.C;
            if (m64Var != null) {
                i64 i64Var = prdVar.a;
                m64Var.a(i64Var != null ? i64Var.a : null);
            }
        }
    }

    public final void d(int i) {
        i53.A(this.b, null, null, new hl0(this, i, null, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r11 == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(int r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.rrd
            if (r0 == 0) goto L13
            r0 = r11
            rrd r0 = (defpackage.rrd) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            rrd r0 = new rrd
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            tv5 r2 = r9.c
            r3 = 2
            r4 = 1
            r5 = 0
            g4d r6 = r9.a
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L42
            if (r1 == r4) goto L3c
            if (r1 != r3) goto L36
            int r9 = r0.v
            trd r10 = r0.w
            defpackage.d26.N(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L74
        L36:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r5
        L3c:
            int r10 = r0.v
            defpackage.d26.N(r11)
            goto L5d
        L42:
            defpackage.d26.N(r11)
            boolean r11 = r2.b(r10)
            if (r11 != 0) goto L98
            r0.v = r10
            r0.z = r4
            ac3 r11 = r6.f
            vb2 r1 = new vb2
            r4 = 6
            r1.<init>(r6, r5, r4)
            java.lang.Object r11 = defpackage.i53.T(r11, r1, r0)
            if (r11 == r7) goto L73
        L5d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L98
            l4d r11 = defpackage.l4d.SdkSettings
            r0.w = r9
            r0.v = r10
            r0.z = r3
            java.lang.Object r11 = r6.e(r11, r0)
            if (r11 != r7) goto L74
        L73:
            return r7
        L74:
            j33 r11 = (defpackage.j33) r11
            if (r11 == 0) goto L81
            java.lang.String r0 = "default"
            java.lang.Object r11 = r11.get(r0)
            q4d r11 = (defpackage.q4d) r11
            goto L82
        L81:
            r11 = r5
        L82:
            r9.getClass()
            prd r9 = f(r11)
            java.util.concurrent.atomic.AtomicInteger r11 = r6.u
            int r11 = r11.get()
            if (r11 != r10) goto L98
            boolean r10 = r2.c(r10, r9)
            if (r10 == 0) goto L98
            return r9
        L98:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trd.e(int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object g(int i, la3 la3Var) {
        srd srdVar;
        vkc vkcVar;
        woi woiVar = woi.a;
        if (la3Var instanceof srd) {
            srdVar = (srd) la3Var;
            int i2 = srdVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                srdVar.y = i2 - Integer.MIN_VALUE;
            } else {
                srdVar = new srd(this, la3Var);
            }
        } else {
            srdVar = new srd(this, la3Var);
        }
        Object objE = srdVar.w;
        Object obj = jc3.q;
        int i3 = srdVar.y;
        if (i3 == 0) {
            d26.N(objE);
            srdVar.v = i;
            srdVar.y = 1;
            objE = e(i, srdVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = srdVar.v;
            d26.N(objE);
        }
        prd prdVar = (prd) objE;
        if (prdVar != null && (vkcVar = this.f) != null) {
            c(i, prdVar, vkcVar);
        }
        return woiVar;
    }
}
