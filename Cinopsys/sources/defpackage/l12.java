package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l12 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ l12(String str, String str2, et5 et5Var, float f, et5 et5Var2, int i) {
        this.q = (byte) 2;
        this.t = str;
        this.x = str2;
        this.w = et5Var;
        this.v = f;
        this.y = et5Var2;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.w;
        Object obj5 = this.x;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                cz1.a((List) obj6, (ml7) obj5, (gt5) obj4, (gt5) obj3, this.v, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                as4.p((List) obj6, this.u, (do7) obj5, this.v, (gt5) obj4, (sr9) obj3, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                vbb.w((String) obj6, (String) obj5, (et5) obj4, this.v, (et5) obj3, (uu5) obj, iK3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(385);
                mbc.c((a1a) obj5, (gt5) obj4, (sr9) obj3, (List) obj6, this.u, this.v, (uu5) obj, iK4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iK5 = nal.K(385);
                mbc.e((i1f) obj5, (gt5) obj4, (sr9) obj3, (List) obj6, this.u, this.v, (uu5) obj, iK5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iK6 = nal.K(385);
                mbc.b((v58) obj5, (gt5) obj4, (sr9) obj3, (List) obj6, this.u, this.v, (uu5) obj, iK6);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK7 = nal.K(i | 1);
                ((bri) obj6).w((zhd) obj5, (yqi) obj4, (wqi) obj3, this.v, (uu5) obj, iK7);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ l12(Object obj, Object obj2, Object obj3, Object obj4, float f, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.x = obj2;
        this.w = obj3;
        this.y = obj4;
        this.v = f;
        this.u = i;
    }

    public /* synthetic */ l12(Enum r1, gt5 gt5Var, sr9 sr9Var, List list, int i, float f, int i2, byte b) {
        this.q = b;
        this.x = r1;
        this.w = gt5Var;
        this.y = sr9Var;
        this.t = list;
        this.u = i;
        this.v = f;
    }

    public /* synthetic */ l12(List list, int i, do7 do7Var, float f, gt5 gt5Var, sr9 sr9Var, int i2) {
        this.q = (byte) 1;
        this.t = list;
        this.u = i;
        this.x = do7Var;
        this.v = f;
        this.w = gt5Var;
        this.y = sr9Var;
    }
}
