package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ny6 {
    public final iy6 a;
    public final g0l b;
    public final n5g c;
    public final oyc d;
    public ec0 e;
    public jy6 f;

    public ny6(Context context, iy6 iy6Var) {
        g5l g5lVar;
        context.getClass();
        iy6Var.getClass();
        this.a = iy6Var;
        synchronized (zsk.class) {
            g5lVar = zsk.a;
            if (g5lVar == null) {
                Context applicationContext = context.getApplicationContext();
                g5l g5lVar2 = new g5l(new lo4(applicationContext != null ? applicationContext : context, false));
                zsk.a = g5lVar2;
                g5lVar = g5lVar2;
            }
        }
        g0l g0lVar = (g0l) g5lVar.q.a();
        g0lVar.getClass();
        this.b = g0lVar;
        n5g n5gVarA = o5g.a(asi.a);
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
    }

    public static void c(Exception exc, String str) {
        g37 g37Var = exc instanceof g37 ? (g37) exc : null;
        Integer numValueOf = g37Var != null ? Integer.valueOf(g37Var.q.q) : null;
        if (numValueOf != null && numValueOf.intValue() == -9) {
            vc7 vc7Var = ef8.b;
            leg.X0("InAppUpdateManager", null, str.concat(": Play Store not available"), false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == -10) {
            vc7 vc7Var2 = ef8.b;
            leg.X0("InAppUpdateManager", null, str.concat(": app not owned by Play Store"), false);
            return;
        }
        if ((numValueOf == null || numValueOf.intValue() != -3) && (numValueOf == null || numValueOf.intValue() != -6)) {
            vc7 vc7Var3 = ef8.b;
            leg.g0("InAppUpdateManager", str, exc);
            return;
        }
        vc7 vc7Var4 = ef8.b;
        leg.X0("InAppUpdateManager", null, str + ": Play cannot update this device (" + numValueOf + ")", false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ky6 ky6Var;
        if (la3Var instanceof ky6) {
            ky6Var = (ky6) la3Var;
            int i = ky6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky6Var.x = i - Integer.MIN_VALUE;
            } else {
                ky6Var = new ky6(this, la3Var);
            }
        } else {
            ky6Var = new ky6(this, la3Var);
        }
        Object objK = ky6Var.v;
        int i2 = ky6Var.x;
        try {
            if (i2 == 0) {
                d26.N(objK);
                nfl nflVarA = this.b.a();
                nflVarA.getClass();
                ky6Var.x = 1;
                objK = v7h.K(nflVarA, ky6Var);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objK);
            }
            ec0 ec0Var = (ec0) objK;
            if (ec0Var.e() == 3) {
                vc7 vc7Var = ef8.b;
                return Boolean.TRUE;
            }
            if (ec0Var.c() == 11) {
                n5g n5gVar = this.c;
                xri xriVar = xri.a;
                n5gVar.getClass();
                n5gVar.n(null, xriVar);
                vc7 vc7Var2 = ef8.b;
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        } catch (Exception e) {
            c(e, "Error checking for resume update");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        ly6 ly6Var;
        if (la3Var instanceof ly6) {
            ly6Var = (ly6) la3Var;
            int i = ly6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ly6Var.x = i - Integer.MIN_VALUE;
            } else {
                ly6Var = new ly6(this, la3Var);
            }
        } else {
            ly6Var = new ly6(this, la3Var);
        }
        Object objK = ly6Var.v;
        int i2 = ly6Var.x;
        n5g n5gVar = this.c;
        try {
            if (i2 == 0) {
                d26.N(objK);
                n5gVar.getClass();
                n5gVar.n(null, uri.a);
                vc7 vc7Var = ef8.b;
                nfl nflVarA = this.b.a();
                nflVarA.getClass();
                ly6Var.x = 1;
                objK = v7h.K(nflVarA, ly6Var);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objK);
            }
            ec0 ec0Var = (ec0) objK;
            iy6 iy6Var = this.a;
            ec0Var.getClass();
            xuh xuhVarA = iy6Var.a(ec0Var);
            if (xuhVarA instanceof sri) {
                this.e = null;
                csi csiVar = csi.a;
                n5gVar.getClass();
                n5gVar.n(null, csiVar);
                return csiVar;
            }
            if (xuhVarA instanceof qri) {
                this.e = null;
                vri vriVar = vri.a;
                n5gVar.getClass();
                n5gVar.n(null, vriVar);
                return vriVar;
            }
            if (!(xuhVarA instanceof rri)) {
                throw new wv2();
            }
            this.e = ec0Var;
            tri triVar = new tri(((rri) xuhVarA).Z(), ((rri) xuhVarA).Y());
            n5gVar.getClass();
            n5gVar.n(null, triVar);
            return triVar;
        } catch (Exception e) {
            c(e, "Error checking for update");
            this.e = null;
            zri zriVar = new zri(e);
            n5gVar.getClass();
            n5gVar.n(null, zriVar);
            return zriVar;
        }
    }

    public final void d() {
        if (this.f == null) {
            jy6 jy6Var = new jy6(this);
            this.f = jy6Var;
            g0l g0lVar = this.b;
            synchronized (g0lVar) {
                euk eukVar = g0lVar.b;
                synchronized (eukVar) {
                    try {
                        eukVar.a.f("registerListener", new Object[0]);
                        eukVar.d.add(jy6Var);
                        eukVar.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            vc7 vc7Var = ef8.b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(zg zgVar, la3 la3Var) {
        my6 my6Var;
        if (la3Var instanceof my6) {
            my6Var = (my6) la3Var;
            int i = my6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                my6Var.y = i - Integer.MIN_VALUE;
            } else {
                my6Var = new my6(this, la3Var);
            }
        } else {
            my6Var = new my6(this, la3Var);
        }
        Object objK = my6Var.w;
        int i2 = my6Var.y;
        g0l g0lVar = this.b;
        try {
            if (i2 == 0) {
                d26.N(objK);
                nfl nflVarA = g0lVar.a();
                nflVarA.getClass();
                my6Var.v = zgVar;
                my6Var.y = 1;
                objK = v7h.K(nflVarA, my6Var);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zgVar = my6Var.v;
                d26.N(objK);
            }
            ec0 ec0Var = (ec0) objK;
            if (ec0Var.e() == 3) {
                rfl rflVarA = rfl.a(1).a();
                g0lVar.getClass();
                g0l.b(ec0Var, zgVar, rflVarA);
            }
        } catch (Exception e) {
            vc7 vc7Var = ef8.b;
            leg.g0("InAppUpdateManager", "Error resuming immediate update", e);
        }
        return woi.a;
    }
}
