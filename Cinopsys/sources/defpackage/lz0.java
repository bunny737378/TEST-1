package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lz0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ short v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lz0(wv0 wv0Var, String str, String str2, et5 et5Var, cz2 cz2Var, int i) {
        this.q = (byte) 1;
        this.t = wv0Var;
        this.w = str;
        this.x = str2;
        this.u = et5Var;
        this.y = cz2Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.w;
        woi woiVar = woi.a;
        short s = this.v;
        Object obj4 = this.u;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u6e.c((wv0) obj7, (iz0) obj3, (et5) obj4, (et5) obj6, (et5) obj5, (uu5) obj, nal.K(s | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                u6e.q((wv0) obj7, (String) obj3, (String) obj6, (et5) obj4, (cz2) obj5, (uu5) obj, nal.K(s | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in4.g((String) obj7, (String) obj3, (ym4) obj4, (gt5) obj6, (sr9) obj5, (uu5) obj, nal.K(s | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                as4.d((String) obj7, (gt5) obj3, (String) obj6, (sr9) obj5, (et5) obj4, (uu5) obj, nal.K(s | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                pyk.d((eu0) obj7, (String) obj3, (String) obj6, (ev6) obj5, (et5) obj4, (uu5) obj, nal.K(s | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                pyk.f((List) obj7, this.w, (gt5) obj4, (vt5) obj6, (sr9) obj5, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                mhg.l((gfg) obj7, (String) obj3, (String) obj6, (Integer) obj5, (et5) obj4, (uu5) obj, nal.K(s | 1));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lz0(Object obj, Object obj2, Object obj3, qt5 qt5Var, Object obj4, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.w = obj2;
        this.u = obj3;
        this.x = qt5Var;
        this.y = obj4;
        this.v = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lz0(Object obj, Object obj2, String str, Object obj3, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.w = obj2;
        this.x = str;
        this.y = obj3;
        this.u = et5Var;
        this.v = i;
    }
}
