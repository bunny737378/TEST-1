package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lu7 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ qt5 D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ lu7(mx6 mx6Var, String str, t8g t8gVar, et5 et5Var, sr9 sr9Var, int i, int i2, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, Integer num, gt5 gt5Var, float f, int i3) {
        this.x = mx6Var;
        this.B = str;
        this.C = t8gVar;
        this.D = et5Var;
        this.E = sr9Var;
        this.v = i;
        this.w = i2;
        this.y = mx6Var2;
        this.z = mx6Var3;
        this.A = mx6Var4;
        this.F = num;
        this.u = gt5Var;
        this.t = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.w;
        int i2 = this.v;
        woi woiVar = woi.a;
        Object obj3 = this.F;
        Object obj4 = this.E;
        qt5 qt5Var = this.D;
        Object obj5 = this.C;
        Object obj6 = this.B;
        Object obj7 = this.A;
        Object obj8 = this.z;
        Object obj9 = this.y;
        Object obj10 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                pu7.a((mx6) obj10, (String) obj6, (t8g) obj5, (et5) qt5Var, (sr9) obj4, this.v, this.w, (mx6) obj9, (mx6) obj8, (mx6) obj7, (Integer) obj3, this.u, this.t, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i2 | 1);
                int iK3 = nal.K(i);
                h9c.h((v58) obj10, (s4c) obj9, (lcc) obj8, (do7) obj7, (ml7) obj6, this.t, (w48) obj5, this.u, (gt5) qt5Var, (gt5) obj4, (gt5) obj3, (uu5) obj, iK2, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i2 | 1);
                int iK5 = nal.K(i);
                h9c.g((v58) obj10, (lcc) obj9, (do7) obj8, this.t, (List) obj7, (List) obj6, (w48) obj5, this.u, (gt5) qt5Var, (gt5) obj4, (gt5) obj3, (uu5) obj, iK4, iK5);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lu7(v58 v58Var, s4c s4cVar, lcc lccVar, do7 do7Var, ml7 ml7Var, float f, w48 w48Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, int i, int i2) {
        this.x = v58Var;
        this.y = s4cVar;
        this.z = lccVar;
        this.A = do7Var;
        this.B = ml7Var;
        this.t = f;
        this.C = w48Var;
        this.u = gt5Var;
        this.D = gt5Var2;
        this.E = gt5Var3;
        this.F = gt5Var4;
        this.v = i;
        this.w = i2;
    }

    public /* synthetic */ lu7(v58 v58Var, lcc lccVar, do7 do7Var, float f, List list, List list2, w48 w48Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, int i, int i2) {
        this.x = v58Var;
        this.y = lccVar;
        this.z = do7Var;
        this.t = f;
        this.A = list;
        this.B = list2;
        this.C = w48Var;
        this.u = gt5Var;
        this.D = gt5Var2;
        this.E = gt5Var3;
        this.F = gt5Var4;
        this.v = i;
        this.w = i2;
    }
}
