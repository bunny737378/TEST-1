package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qg2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qg2(ued uedVar, y68 y68Var, List list, int i, cz2 cz2Var, int i2, int i3) {
        this.q = (byte) 2;
        this.t = uedVar;
        this.u = y68Var;
        this.x = list;
        this.w = i;
        this.y = cz2Var;
        this.z = i2;
        this.v = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ch2.e((rke) obj6, (d17) obj5, this.v, this.w, (c5h) obj4, (sr9) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                ch2.e((rke) obj6, (d17) obj5, this.v, this.w, (c5h) obj4, (sr9) obj3, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                vp5.a((ued) obj6, (y68) obj5, (List) obj4, this.w, (cz2) obj3, (uu5) obj, iK3, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qg2(rke rkeVar, d17 d17Var, int i, int i2, c5h c5hVar, sr9 sr9Var, int i3, byte b) {
        this.q = b;
        this.t = rkeVar;
        this.u = d17Var;
        this.v = i;
        this.w = i2;
        this.x = c5hVar;
        this.y = sr9Var;
        this.z = i3;
    }
}
