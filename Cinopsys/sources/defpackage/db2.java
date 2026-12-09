package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.io.Serializable;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class db2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ CinopsysApp y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db2(CinopsysApp cinopsysApp, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cinopsysApp;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                ((db2) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            case 3:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            case 4:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            case 5:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            case 6:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((db2) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        CinopsysApp cinopsysApp = this.y;
        switch (b) {
            case 0:
                return new db2(cinopsysApp, ja3Var, (byte) 0);
            case 1:
                return new db2(cinopsysApp, ja3Var, (byte) 1);
            case 2:
                return new db2(cinopsysApp, ja3Var, (byte) 2);
            case 3:
                return new db2(cinopsysApp, ja3Var, (byte) 3);
            case 4:
                return new db2(cinopsysApp, ja3Var, (byte) 4);
            case 5:
                return new db2(cinopsysApp, ja3Var, (byte) 5);
            case 6:
                return new db2(cinopsysApp, ja3Var, (byte) 6);
            default:
                return new db2(cinopsysApp, ja3Var, (byte) 7);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        CinopsysApp cinopsysApp = this.y;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    p4g p4gVar = cinopsysApp.I;
                    if (p4gVar != null) {
                        this.x = true;
                        if (p4gVar.v(this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ew0 ew0VarC = cinopsysApp.c();
                if (ew0VarC.b((wv0) ew0VarC.m.q.getValue())) {
                    ef8 ef8Var = SyncWorker.i;
                    uug.f(cinopsysApp, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                    return woiVar;
                }
                ef8 ef8Var2 = SyncWorker.i;
                uug.f(cinopsysApp, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                return woiVar;
            case 1:
                boolean z2 = this.x;
                try {
                    if (z2) {
                        if (z2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    zj7 zj7Var = cinopsysApp.A;
                    if (zj7Var == null) {
                        e77.X("notificationPreferencesManager");
                        throw null;
                    }
                    rg5 rg5VarA0 = leg.a0(new kb2(((yia) zj7Var.getValue()).b, (byte) 0));
                    oyc oycVar = cinopsysApp.c().m;
                    gb2 gb2Var = new gb2(3, null);
                    hb2 hb2Var = new hb2(cinopsysApp, (byte) 0);
                    this.x = true;
                    Object objM = d26.m(this, hb2Var, z63.u, new ci5((Object) gb2Var, ja3Var, (byte) 4), new rg5[]{rg5VarA0, oycVar});
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    return objM == jc3Var ? jc3Var : woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0("CinopsysApp", "Failed to schedule FollowedPeopleBirthdayWorker", e2);
                    return woiVar;
                }
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l7h l7hVar = cinopsysApp.E;
                if (l7hVar == null) {
                    e77.X("themePreferencesManager");
                    throw null;
                }
                oyc oycVar2 = l7hVar.c;
                this.x = true;
                oycVar2.q.a(fb2.q, this);
                return jc3Var;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l7h l7hVar2 = cinopsysApp.E;
                if (l7hVar2 == null) {
                    e77.X("themePreferencesManager");
                    throw null;
                }
                rg5 rg5VarA1 = leg.a0(new ba0(new ob2(l7hVar2.b, (byte) 0), (byte) 2));
                lb2 lb2Var = new lb2(cinopsysApp);
                this.x = true;
                return rg5VarA1.a(lb2Var, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVar3 = cinopsysApp.c().m;
                hb2 hb2Var2 = new hb2(cinopsysApp, (byte) 1);
                this.x = true;
                oycVar3.a(new b83((Serializable) new m1d(), (sg5) hb2Var2, (byte) 2), this);
                return jc3Var;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    int i = CinopsysApp.J;
                    return cinopsysApp.e(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                try {
                    if (z7) {
                        if (z7) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    zj7 zj7Var2 = cinopsysApp.B;
                    if (zj7Var2 == null) {
                        e77.X("watermarkOwnerBackfill");
                        throw null;
                    }
                    f8j f8jVar = (f8j) zj7Var2.getValue();
                    this.x = true;
                    return f8jVar.a(this) == jc3Var ? jc3Var : woiVar;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    leg.g0("CinopsysApp", "Failed to backfill watermark owners", e4);
                    return woiVar;
                }
            default:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zj7 zj7Var3 = cinopsysApp.G;
                if (zj7Var3 == null) {
                    e77.X("supporterPreferencesManager");
                    throw null;
                }
                ba0 ba0Var = new ba0(((bjg) zj7Var3.getValue()).f, (byte) 3);
                hb2 hb2Var3 = new hb2(cinopsysApp, (byte) 2);
                this.x = true;
                return ba0Var.a(hb2Var3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
