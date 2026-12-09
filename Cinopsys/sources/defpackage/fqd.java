package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fqd extends rr9 implements qh7, b8e {
    public lqd G;
    public boolean H;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        if (!this.H) {
            i = Integer.MAX_VALUE;
        }
        return sa9Var.e0(i);
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        if (this.H) {
            i = Integer.MAX_VALUE;
        }
        return sa9Var.u(i);
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        j8e.x(l8eVar);
        final byte b = 0;
        final byte b2 = 1;
        spd spdVar = new spd(new et5(this) { // from class: eqd
            public final /* synthetic */ fqd t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                int iH;
                byte b3 = b;
                fqd fqdVar = this.t;
                switch (b3) {
                    case 0:
                        iH = fqdVar.G.a.h();
                        break;
                    default:
                        iH = fqdVar.G.f.h();
                        break;
                }
                return Float.valueOf(iH);
            }
        }, new et5(this) { // from class: eqd
            public final /* synthetic */ fqd t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                int iH;
                byte b3 = b2;
                fqd fqdVar = this.t;
                switch (b3) {
                    case 0:
                        iH = fqdVar.G.a.h();
                        break;
                    default:
                        iH = fqdVar.G.f.h();
                        break;
                }
                return Float.valueOf(iH);
            }
        });
        if (!this.H) {
            j8e.n(l8eVar, spdVar);
            return;
        }
        k8e k8eVar = i8e.x;
        hd7 hd7Var = j8e.a[15];
        k8eVar.getClass();
        l8eVar.b(k8eVar, spdVar);
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        ayc.o(j, this.H ? dsa.q : dsa.t);
        lib libVarI = sa9Var.I(g63.a(j, 0, this.H ? g63.h(j) : Integer.MAX_VALUE, 0, this.H ? Integer.MAX_VALUE : g63.g(j), 5));
        int i = libVarI.q;
        int iH = g63.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = libVarI.t;
        int iG = g63.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = libVarI.t - i2;
        int i4 = libVarI.q - i;
        if (!this.H) {
            i3 = i4;
        }
        this.G.h(i3);
        this.G.b.i(this.H ? i2 : i);
        this.G.c.i(this.H ? libVarI.t : libVarI.q);
        this.G.d.setValue(Boolean.FALSE);
        return ab9Var.a0(i, i2, np4.q, new c16((Object) this, i3, (Object) libVarI, (byte) 3));
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        if (this.H) {
            i = Integer.MAX_VALUE;
        }
        return sa9Var.D(i);
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        if (!this.H) {
            i = Integer.MAX_VALUE;
        }
        return sa9Var.d(i);
    }
}
