package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ sg2(rke rkeVar, fz1 fz1Var, d17 d17Var, int i, boolean z, int i2) {
        this.q = (byte) 9;
        this.v = rkeVar;
        this.x = fz1Var;
        this.w = d17Var;
        this.u = i;
        this.t = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.x;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ch2.h((String) obj5, (d17) obj3, (hf5) obj4, this.t, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                hz1.w((ctg) obj5, (wv0) obj3, this.t, (sr9) obj4, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                qw4.f((gvc) obj5, (gvc) obj3, this.t, (gt5) obj4, (uu5) obj, iK3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(1);
                gk7.j((qx3) obj5, this.u, (et5) obj3, this.t, (et5) obj4, (uu5) obj, iK4);
                break;
            case 4:
                ((Integer) obj2).intValue();
                int iK5 = nal.K(i | 1);
                yg7.a((String) obj5, this.t, (et5) obj3, (et5) obj4, (uu5) obj, iK5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iK6 = nal.K(i | 1);
                dbb.b((lke) obj5, (fz1) obj4, (d17) obj3, this.t, (uu5) obj, iK6);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iK7 = nal.K(i | 1);
                fcb.q((v2) obj3, this.t, (String) obj5, (et5) obj4, (uu5) obj, iK7);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iK8 = nal.K(i | 1);
                aab.A((do2) obj5, this.t, (omd) obj3, (xld) obj4, (uu5) obj, iK8);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iK9 = nal.K(i | 1);
                mhg.q((List) obj5, this.t, (Set) obj3, (gt5) obj4, (uu5) obj, iK9);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK10 = nal.K(1);
                h7e.h((rke) obj5, (fz1) obj4, (d17) obj3, this.u, this.t, (uu5) obj, iK10);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sg2(qx3 qx3Var, int i, et5 et5Var, boolean z, et5 et5Var2, int i2) {
        this.q = (byte) 3;
        this.v = qx3Var;
        this.u = i;
        this.w = et5Var;
        this.t = z;
        this.x = et5Var2;
    }

    public /* synthetic */ sg2(lke lkeVar, fz1 fz1Var, d17 d17Var, boolean z, int i) {
        this.q = (byte) 5;
        this.v = lkeVar;
        this.x = fz1Var;
        this.w = d17Var;
        this.t = z;
        this.u = i;
    }

    public /* synthetic */ sg2(v2 v2Var, boolean z, String str, et5 et5Var, int i) {
        this.q = (byte) 6;
        this.w = v2Var;
        this.t = z;
        this.v = str;
        this.x = et5Var;
        this.u = i;
    }

    public /* synthetic */ sg2(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = z;
        this.x = obj3;
        this.u = i;
    }

    public /* synthetic */ sg2(Object obj, boolean z, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.t = z;
        this.w = obj2;
        this.x = obj3;
        this.u = i;
    }

    public /* synthetic */ sg2(String str, d17 d17Var, hf5 hf5Var, boolean z, int i) {
        this.q = (byte) 0;
        this.v = str;
        this.w = d17Var;
        this.x = hf5Var;
        this.t = z;
        this.u = i;
    }
}
