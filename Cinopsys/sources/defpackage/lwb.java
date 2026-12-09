package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lwb implements ut5 {
    public final /* synthetic */ qt5 A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ lwb(String str, String str2, boolean z, boolean z2, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, sr9 sr9Var, int i) {
        this.v = str;
        this.w = str2;
        this.t = z;
        this.u = z2;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = et5Var3;
        this.A = et5Var4;
        this.B = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        qt5 qt5Var = this.A;
        qt5 qt5Var2 = this.z;
        qt5 qt5Var3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                List list = (List) obj6;
                pl2 pl2Var = (pl2) obj4;
                gt5 gt5Var = (gt5) qt5Var3;
                List list2 = (List) obj5;
                ut5 ut5Var = (ut5) qt5Var;
                ut5 ut5Var2 = (ut5) obj3;
                gt5 gt5Var2 = (gt5) qt5Var2;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    np6 np6Var = new np6((byte) 7);
                    pr9 pr9Var = pr9.q;
                    pyk.f(list, pl2Var, gt5Var, np6Var, leg.H0(pr9Var, 16.0f, 0.0f, 2), uu5Var, 24576);
                    ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
                    v76.d(Boolean.valueOf(this.t), null, ayc.o0(300, 0, null, 6), "railLoading", ul8.N(-2006320071, new ld0(pl2Var, list2, ut5Var, ut5Var2, gt5Var2, this.u), uu5Var), uu5Var, 27648, 2);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                q7b.s((String) obj6, (String) obj5, this.t, this.u, (et5) obj4, (et5) qt5Var3, (et5) qt5Var2, (et5) qt5Var, (sr9) obj3, (uu5) obj, nal.K(12607489));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lwb(List list, pl2 pl2Var, gt5 gt5Var, boolean z, List list2, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var2, boolean z2) {
        this.v = list;
        this.x = pl2Var;
        this.y = gt5Var;
        this.t = z;
        this.w = list2;
        this.A = ut5Var;
        this.B = ut5Var2;
        this.z = gt5Var2;
        this.u = z2;
    }
}
