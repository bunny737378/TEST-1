package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class jj0 extends h3b implements w2d {
    public static final n3 M = new n3((byte) 15);
    public boolean A;
    public p4g B;
    public hc3 D;
    public wrf F;
    public mj0 H;
    public cj0 I;
    public final n5g J;
    public final n5g K;
    public final oyc L;
    public dm2 z;
    public final f4b x = tl8.B(null);
    public float y = 1.0f;
    public long C = 9205357640488583168L;
    public gt5 E = M;
    public u73 G = s73.b;

    public jj0(cj0 cj0Var) {
        this.I = cj0Var;
        this.J = o5g.a(cj0Var);
        n5g n5gVarA = o5g.a(dj0.a);
        this.K = n5gVarA;
        this.L = rn3.s(n5gVarA);
    }

    @Override // defpackage.w2d
    public final void a() {
        p4g p4gVar = this.B;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.B = null;
        Object objJ = j();
        w2d w2dVar = objJ instanceof w2d ? (w2d) objJ : null;
        if (w2dVar != null) {
            w2dVar.a();
        }
        this.A = false;
    }

    @Override // defpackage.h3b
    public final boolean b(float f) {
        this.y = f;
        return true;
    }

    @Override // defpackage.h3b
    public final boolean c(dm2 dm2Var) {
        this.z = dm2Var;
        return true;
    }

    @Override // defpackage.w2d
    public final void d() {
        p4g p4gVar = this.B;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.B = null;
        Object objJ = j();
        w2d w2dVar = objJ instanceof w2d ? (w2d) objJ : null;
        if (w2dVar != null) {
            w2dVar.d();
        }
        this.A = false;
    }

    @Override // defpackage.w2d
    public final void e() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objJ = j();
            w2d w2dVar = objJ instanceof w2d ? (w2d) objJ : null;
            if (w2dVar != null) {
                w2dVar.e();
            }
            k();
            this.A = true;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.h3b
    public final long h() {
        h3b h3bVarJ = j();
        if (h3bVarJ != null) {
            return h3bVarJ.h();
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        long jI = oy1Var.i();
        if (!ysf.a(this.C, jI)) {
            this.C = jI;
        }
        h3b h3bVarJ = j();
        if (h3bVarJ != null) {
            h3bVarJ.g(ei7Var, oy1Var.i(), this.y, this.z);
        }
    }

    public final h3b j() {
        return (h3b) this.x.getValue();
    }

    public final void k() {
        cj0 cj0Var = this.I;
        if (cj0Var == null) {
            return;
        }
        hc3 hc3Var = this.D;
        ja3 ja3Var = null;
        if (hc3Var == null) {
            e77.X("scope");
            throw null;
        }
        ij0 ij0Var = new ij0((byte) 0, ja3Var, (Object) this, (Object) cj0Var);
        yb3 yb3VarI = hc3Var.i();
        int i = awi.b;
        wb3 wb3VarR = yb3VarI.R(xe8.L);
        ac3 ac3Var = wb3VarR instanceof ac3 ? (ac3) wb3VarR : null;
        lc3 lc3Var = lc3.v;
        p4g p4gVarZ = (ac3Var == null || ac3Var.equals(xc4.b)) ? i53.z(hc3Var, xc4.b, lc3Var, ij0Var) : i53.z(bv3.a(new bz3(hc3Var.i())), new cz3(ac3Var), lc3Var, ij0Var);
        p4g p4gVar = this.B;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.B = p4gVarZ;
    }

    public final void l(cj0 cj0Var) {
        if (e77.i(this.I, cj0Var)) {
            return;
        }
        this.I = cj0Var;
        if (cj0Var == null) {
            p4g p4gVar = this.B;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.B = null;
        } else if (this.A) {
            k();
        }
        if (cj0Var != null) {
            this.J.n(null, cj0Var);
        }
    }

    public final kv6 m(kv6 kv6Var, boolean z) {
        hv6 hv6VarA = kv6.a(kv6Var);
        hv6VarA.d = new pe8(kv6Var, this);
        jv6 jv6Var = kv6Var.q;
        if (jv6Var.d == null) {
            hv6VarA.j = ytf.g;
        }
        if (jv6Var.e == null) {
            u73 u73Var = this.G;
            int i = awi.b;
            hv6VarA.k = (e77.i(u73Var, s73.b) || e77.i(u73Var, s73.d)) ? vnd.t : vnd.q;
        }
        if (jv6Var.f == null) {
            hv6VarA.l = bpb.t;
        }
        if (z) {
            ip4 ip4Var = ip4.q;
            hv6VarA.f = ip4Var;
            hv6VarA.g = ip4Var;
            hv6VarA.h = ip4Var;
        }
        return hv6VarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final void n(hj0 hj0Var) {
        pv6 pv6Var;
        h3b h3bVarA;
        wrf wrfVar;
        Object objA;
        w2d w2dVar;
        w2d w2dVar2;
        n5g n5gVar = this.K;
        hj0 hj0Var2 = (hj0) n5gVar.getValue();
        hj0 hj0Var3 = (hj0) this.E.j(hj0Var);
        n5gVar.j(hj0Var3);
        u73 u73Var = this.G;
        if (!(hj0Var3 instanceof gj0)) {
            if (hj0Var3 instanceof ej0) {
                pv6Var = ((ej0) hj0Var3).b;
            } else {
                h3bVarA = null;
            }
            if (h3bVarA == null) {
                h3bVarA = hj0Var3.a();
            }
            this.x.setValue(h3bVarA);
            if (hj0Var2.a() != hj0Var3.a()) {
                objA = hj0Var2.a();
                if (objA instanceof w2d) {
                    w2dVar = (w2d) objA;
                } else {
                    w2dVar = null;
                }
                if (w2dVar != null) {
                    w2dVar.d();
                }
                Object objA2 = hj0Var3.a();
                w2dVar2 = objA2 instanceof w2d ? (w2d) objA2 : null;
                if (w2dVar2 != null) {
                    w2dVar2.e();
                }
            }
            wrfVar = this.F;
            if (wrfVar != null) {
                wrfVar.j(hj0Var3);
            }
        }
        pv6Var = ((gj0) hj0Var3).b;
        pgi pgiVarA = ((kgi) leg.p0(pv6Var.b(), ov6.a)).a(pv6Var);
        if (pgiVarA instanceof mh3) {
            h3b h3bVarA2 = hj0Var2.a();
            if (!(hj0Var2 instanceof fj0)) {
                h3bVarA2 = null;
            }
            h3b h3bVarA3 = hj0Var3.a();
            xw2 xw2Var = uk4.t;
            h3bVarA = new kh3(h3bVarA2, h3bVarA3, u73Var, bki.d0(((mh3) pgiVarA).b, yk4.MILLISECONDS), ((pv6Var instanceof lfg) && ((lfg) pv6Var).g) ? false : true, ((Boolean) leg.p0(pv6Var.b(), nv6.b)).booleanValue());
        } else {
            h3bVarA = null;
        }
        if (h3bVarA == null) {
            h3bVarA = hj0Var3.a();
        }
        this.x.setValue(h3bVarA);
        if (hj0Var2.a() != hj0Var3.a()) {
            objA = hj0Var2.a();
            if (objA instanceof w2d) {
                w2dVar = (w2d) objA;
            } else {
                w2dVar = null;
            }
            if (w2dVar != null) {
                w2dVar.d();
            }
            Object objA3 = hj0Var3.a();
            if (objA3 instanceof w2d) {
            }
            if (w2dVar2 != null) {
                w2dVar2.e();
            }
        }
        wrfVar = this.F;
        if (wrfVar != null) {
            wrfVar.j(hj0Var3);
        }
    }
}
