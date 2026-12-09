package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i21 implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ mx6 v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ i21(boolean z, mx6 mx6Var, boolean z2, w21 w21Var, ome omeVar, et5 et5Var, et5 et5Var2, gt5 gt5Var) {
        this.t = z;
        this.v = mx6Var;
        this.u = z2;
        this.x = w21Var;
        this.y = omeVar;
        this.w = et5Var;
        this.z = et5Var2;
        this.A = gt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        et5 et5Var = this.w;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        boolean z = this.u;
        boolean z2 = this.t;
        switch (b) {
            case 0:
                w21 w21Var = (w21) obj5;
                et5 et5Var2 = (et5) obj3;
                gt5 gt5Var = (gt5) obj2;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                byte b2 = 0;
                mn7.t0(mn7Var, "none", new cz2(-1364710508, true, new j21((ome) obj4, et5Var, b2)), 2);
                mx6 mx6Var = this.v;
                if (z2 && ((k0) mx6Var).isEmpty()) {
                    mn7.t0(mn7Var, "state", f81.n, 2);
                } else if (!z) {
                    mn7Var.u0(((k0) mx6Var).b(), new g6(new p60((byte) 22), mx6Var, (byte) 8), new h6(mx6Var, (byte) 10), new cz2(802480018, true, new u21(mx6Var, gt5Var, (byte) 0)));
                } else if (w21Var.e) {
                    mn7.t0(mn7Var, "state", new cz2(-700792237, true, new k21(et5Var2, b2)), 2);
                } else if (((k0) mx6Var).isEmpty()) {
                    mn7.t0(mn7Var, "state", f81.p, 2);
                } else {
                    mn7Var.u0(((k0) mx6Var).b(), new g6(new p60((byte) 22), mx6Var, (byte) 8), new h6(mx6Var, (byte) 10), new cz2(802480018, true, new u21(mx6Var, gt5Var, (byte) 0)));
                }
                return woiVar;
            default:
                v2 v2Var = (v2) obj5;
                Float f = (Float) obj4;
                mx6 mx6Var2 = this.v;
                t8g t8gVar = (t8g) obj3;
                List list = (List) obj2;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float f2 = z2 ? -1.0f : 1.0f;
                long jQ0 = ph4Var.Q0();
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).A(f2, 1.0f, jQ0);
                    if (z) {
                        uh7.M(ph4Var, (vl9) ql2.M0(v2Var), f, mx6Var2, t8gVar, ((Number) et5Var.b()).floatValue());
                    } else {
                        uh7.L(ph4Var, list, v2Var, ((Number) et5Var.b()).floatValue());
                    }
                    return woiVar;
                } finally {
                    lra.v(ai2VarE0, jO);
                }
        }
    }

    public /* synthetic */ i21(boolean z, boolean z2, v2 v2Var, Float f, mx6 mx6Var, t8g t8gVar, et5 et5Var, List list) {
        this.t = z;
        this.u = z2;
        this.x = v2Var;
        this.y = f;
        this.v = mx6Var;
        this.z = t8gVar;
        this.w = et5Var;
        this.A = list;
    }
}
