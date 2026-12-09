package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ld implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ld(jw6 jw6Var, String str, et5 et5Var, sr9 sr9Var, et5 et5Var2, boolean z, String str2, boolean z2, Integer num, int i, int i2) {
        this.y = jw6Var;
        this.z = str;
        this.v = et5Var;
        this.B = sr9Var;
        this.w = et5Var2;
        this.t = z;
        this.A = str2;
        this.u = z2;
        this.C = num;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.C;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.y;
        Object obj8 = this.A;
        Object obj9 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                hoe.b((jw6) obj7, (String) obj9, (et5) obj6, (sr9) obj3, (et5) obj5, this.t, (String) obj8, this.u, (Integer) obj4, this.x, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.x | 1);
                cz1.t((do7) obj7, (v2) obj9, this.t, this.u, (Long) obj8, (Long) obj3, (et5) obj6, (et5) obj5, (gt5) obj4, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(805306369);
                a18.f((String) obj9, (String) obj8, this.t, this.x, (String) obj7, (String) obj6, (List) obj5, this.u, (gt5) obj4, (sr9) obj3, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ld(do7 do7Var, v2 v2Var, boolean z, boolean z2, Long l, Long l2, et5 et5Var, et5 et5Var2, gt5 gt5Var, int i) {
        this.y = do7Var;
        this.z = v2Var;
        this.t = z;
        this.u = z2;
        this.A = l;
        this.B = l2;
        this.v = et5Var;
        this.w = et5Var2;
        this.C = gt5Var;
        this.x = i;
    }

    public /* synthetic */ ld(String str, String str2, boolean z, int i, String str3, String str4, List list, boolean z2, gt5 gt5Var, sr9 sr9Var, int i2) {
        this.z = str;
        this.A = str2;
        this.t = z;
        this.x = i;
        this.y = str3;
        this.v = str4;
        this.w = list;
        this.u = z2;
        this.C = gt5Var;
        this.B = sr9Var;
    }
}
