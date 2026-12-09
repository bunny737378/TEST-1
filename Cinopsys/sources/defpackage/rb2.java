package defpackage;

import com.cinopsys.movieshows.CinopsysApp;

/* JADX INFO: loaded from: classes.dex */
public final class rb2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ CinopsysApp y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb2(CinopsysApp cinopsysApp, ja3 ja3Var, byte b) {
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
                break;
        }
        return ((rb2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        CinopsysApp cinopsysApp = this.y;
        switch (b) {
            case 0:
                return new rb2(cinopsysApp, ja3Var, (byte) 0);
            default:
                return new rb2(cinopsysApp, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        zj7 zj7Var;
        y90 y90Var;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        CinopsysApp cinopsysApp = this.y;
        byte b2 = 2;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    zj7 zj7Var2 = cinopsysApp.w;
                    if (zj7Var2 == null) {
                        e77.X("remoteConfigManager");
                        throw null;
                    }
                    h4d h4dVar = (h4d) zj7Var2.getValue();
                    this.x = (byte) 1;
                    if (h4dVar.g(this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 == 1) {
                    d26.N(obj);
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                zj7Var = cinopsysApp.x;
                if (zj7Var != null) {
                    e77.X("appEngagementPreferencesManager");
                    throw null;
                }
                y90Var = (y90) zj7Var.getValue();
                this.x = (byte) 3;
                if (y90Var.e(this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                zj7 zj7Var3 = cinopsysApp.x;
                if (zj7Var3 == null) {
                    e77.X("appEngagementPreferencesManager");
                    throw null;
                }
                y90 y90Var2 = (y90) zj7Var3.getValue();
                this.x = (byte) 2;
                if (y90Var2.b(this) != jc3Var) {
                    zj7Var = cinopsysApp.x;
                    if (zj7Var != null) {
                        e77.X("appEngagementPreferencesManager");
                        throw null;
                    }
                    y90Var = (y90) zj7Var.getValue();
                    this.x = (byte) 3;
                    if (y90Var.e(this) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            default:
                byte b4 = this.x;
                if (b4 == 0) {
                    d26.N(obj);
                    p4g p4gVar = cinopsysApp.I;
                    if (p4gVar != null) {
                        this.x = (byte) 1;
                        if (p4gVar.v(this) != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                i62 i62Var = new i62(di5.b(cinopsysApp.c().m, new wi(ja3Var, cinopsysApp, b2)), (byte) 1);
                hb2 hb2Var = new hb2(cinopsysApp, (byte) 3);
                this.x = (byte) 2;
                if (i62Var.a(hb2Var, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
