package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class st0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ st0(lke lkeVar, d17 d17Var, int i, uub uubVar, int i2) {
        this.q = (byte) 6;
        this.v = lkeVar;
        this.w = d17Var;
        this.u = i;
        this.x = uubVar;
        this.t = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                au0.g((int[]) obj5, this.t, (int[]) obj4, (gt5) obj3, (uu5) obj, iK, this.u);
                break;
            case 1:
                ((Integer) obj2).getClass();
                k2g.i((sr9) obj5, (gfd) obj4, (vt5) obj3, (uu5) obj, nal.K(i | 1), this.u);
                break;
            case 2:
                String str = (String) obj3;
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                byte b2 = this.u;
                m26.g(iK2, b2, (et5) obj5, (uu5) obj, (sr9) obj4, str);
                break;
            case 3:
                ((Integer) obj2).getClass();
                wj7.d((ArrayList) obj5, (et5) obj4, (List) obj3, (uu5) obj, nal.K(i | 1), this.u);
                break;
            case 4:
                ((Integer) obj2).getClass();
                ck7.f((ued) obj5, (di0) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1), this.u);
                break;
            case 5:
                ((Integer) obj2).getClass();
                r9g.b((sr9) obj5, (String) obj4, (Integer) obj3, (uu5) obj, nal.K(i | 1), this.u);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                g9h.h((lke) obj5, (d17) obj4, this.u, (uub) obj3, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ st0(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.t = i;
        this.u = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ st0(int[] iArr, int i, int[] iArr2, gt5 gt5Var, int i2, int i3) {
        this.q = (byte) 0;
        this.v = iArr;
        this.t = i;
        this.w = iArr2;
        this.x = gt5Var;
        this.u = i3;
    }
}
