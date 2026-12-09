package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class thg implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ thg(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                whg.a((et5) obj5, (List) obj4, this.t, (sr9) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(65);
                xuh.f((qv4) obj5, (l7k) obj4, this.t, (vx5) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
