package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ rc0 t;
    public final /* synthetic */ Context u;

    public /* synthetic */ ic0(rc0 rc0Var, Context context) {
        this.t = rc0Var;
        this.u = context;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Context context = this.u;
        rc0 rc0Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && uu5Var.G()) {
                    uu5Var.b0();
                } else {
                    ggc ggcVarA = v13.b.a(context);
                    ggc ggcVarA2 = v13.d.a(rc0Var.f);
                    zk4 zk4Var = w13.a;
                    Bundle bundle = (Bundle) rc0Var.i.getValue();
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ick.d(new ggc[]{ggcVarA, ggcVarA2, zk4Var.a(bundle), v13.c.a(rc0Var.h.getValue())}, ul8.N(-1811403166, new ic0(rc0Var, context), uu5Var), uu5Var, 56);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && uu5Var2.G()) {
                    uu5Var2.b0();
                } else {
                    Object objT = uu5Var2.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tl8.B(new ff4(0L));
                        uu5Var2.t0(objT);
                    }
                    e4a e4aVar = (e4a) objT;
                    Boolean bool = Boolean.FALSE;
                    boolean zI = uu5Var2.i(rc0Var) | uu5Var2.i(context);
                    Object objT2 = uu5Var2.T();
                    woi woiVar2 = null;
                    if (zI || objT2 == jy1Var) {
                        objT2 = new kd(rc0Var, context, e4aVar, (ja3) null);
                        uu5Var2.t0(objT2);
                    }
                    if (((Boolean) v76.R(bool, (ut5) objT2, uu5Var2, 6).getValue()).booleanValue()) {
                        uu5Var2.i0(-1541018146);
                        Object objT3 = uu5Var2.T();
                        if (objT3 == jy1Var) {
                            objT3 = new v32(new kd(rc0Var.e, context, rc0Var.f, (ja3) null), ip4.q, -2, hp1.q);
                            uu5Var2.t0(objT3);
                        }
                        rg5 rg5Var = (rg5) objT3;
                        ya6 ya6Var = ya6.L;
                        Object objT4 = uu5Var2.T();
                        if (objT4 == jy1Var) {
                            objT4 = new f4b(null, ya6Var);
                            uu5Var2.t0(objT4);
                        }
                        e4a e4aVar2 = (e4a) objT4;
                        e77.r(rg5Var, e4aVar2, uu5Var2);
                        ut5 ut5Var = (ut5) e4aVar2.getValue();
                        if (ut5Var == null) {
                            uu5Var2.i0(-1540889931);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-1540889930);
                            z6e.e(0, ((ff4) e4aVar.getValue()).a, ut5Var, uu5Var2, rc0Var.g);
                            uu5Var2.r(false);
                            woiVar2 = woiVar;
                        }
                        if (woiVar2 == null) {
                            uu5Var2.i0(-1296630672);
                            zr4.m(0, uu5Var2);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-1296636252);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1540810446);
                        zr4.m(0, uu5Var2);
                        uu5Var2.r(false);
                    }
                    boolean zI2 = uu5Var2.i(rc0Var);
                    Object objT5 = uu5Var2.T();
                    if (zI2 || objT5 == jy1Var) {
                        objT5 = new qi(rc0Var, (byte) 7);
                        uu5Var2.t0(objT5);
                    }
                    jn4.p((et5) objT5, uu5Var2);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ic0(Context context, rc0 rc0Var) {
        this.u = context;
        this.t = rc0Var;
    }
}
