package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bb3 implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ bb3(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
        this.z = obj6;
        this.A = obj7;
        this.B = obj8;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        v4h v4hVarE;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        Object obj9 = this.u;
        switch (b) {
            case 0:
                eq7 eq7Var = (eq7) obj9;
                i4h i4hVar = (i4h) obj8;
                c4h c4hVar = (c4h) obj7;
                ww6 ww6Var = (ww6) obj6;
                ana anaVar = (ana) obj5;
                z2h z2hVar = (z2h) obj4;
                hc3 hc3Var = (hc3) obj3;
                io1 io1Var = (io1) obj2;
                gk5 gk5Var = (gk5) obj;
                if (eq7Var.c() != gk5Var.a()) {
                    eq7Var.f.setValue(Boolean.valueOf(gk5Var.a()));
                    if (eq7Var.c() && this.t) {
                        yy1.H0(i4hVar, eq7Var, c4hVar, ww6Var, anaVar);
                    } else {
                        yy1.a0(eq7Var);
                    }
                    if (gk5Var.a() && (v4hVarE = eq7Var.e()) != null) {
                        i53.A(hc3Var, null, null, new ha(io1Var, c4hVar, eq7Var, v4hVarE, anaVar, null, (byte) 9), 3);
                    }
                    if (!gk5Var.a()) {
                        z2hVar.d(null);
                    }
                }
                return woiVar;
            default:
                gce gceVar = (gce) obj6;
                mge mgeVar = (mge) obj5;
                qfe qfeVar = (qfe) obj4;
                Context context = (Context) obj3;
                et5 et5Var = (et5) obj2;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.t0(mn7Var, "promotional_banner", new cz2(418290298, true, new w52(obj9, this.t, obj8, obj7, (byte) 7)), 2);
                int i = 0;
                for (Object obj10 : ege.j) {
                    int i2 = i + 1;
                    if (i < 0) {
                        bn1.b0();
                        throw null;
                    }
                    mn7.t0(mn7Var, bjb.C(i, "hub_group_"), new cz2(1495188898, true, new vsd(obj10, (Object) gceVar, (Object) mgeVar, (Object) qfeVar, (byte) 2)), 2);
                    i = i2;
                }
                mn7.t0(mn7Var, "footer", new cz2(-1726167055, true, new k08((Object) context, (Object) et5Var, (byte) 27)), 2);
                return woiVar;
        }
    }
}
