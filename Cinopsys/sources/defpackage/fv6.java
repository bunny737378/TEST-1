package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fv6 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(ued uedVar, b40 b40Var, sr9 sr9Var, gt5 gt5Var, Map map, int i, int i2) {
        this.w = uedVar;
        this.x = b40Var;
        this.z = sr9Var;
        this.t = gt5Var;
        this.y = map;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.w;
        woi woiVar = woi.a;
        int i = this.u;
        Object obj4 = this.t;
        Object obj5 = this.x;
        Object obj6 = this.z;
        Object obj7 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                dr4.l(this.w, (ev6) obj5, (String) obj7, (sr9) obj6, (gt5) obj4, (uu5) obj, iK, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                roc.b((l1i) obj3, (qnc) obj5, (et5) obj7, (gt5) obj4, (fj3) obj6, (uu5) obj, nal.K(i | 1), this.v);
                break;
            case 2:
                ((Integer) obj2).getClass();
                ted.a((ued) obj3, (b40) obj5, (sr9) obj6, (gt5) obj4, (Map) obj7, (uu5) obj, nal.K(i | 1), this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                h9g.m((String) obj7, (et5) obj3, (sr9) obj6, (String) obj5, (t5h) obj4, (uu5) obj, nal.K(i | 1), this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(l1i l1iVar, qnc qncVar, et5 et5Var, gt5 gt5Var, fj3 fj3Var, int i, int i2) {
        this.w = l1iVar;
        this.x = qncVar;
        this.y = et5Var;
        this.t = gt5Var;
        this.z = fj3Var;
        this.u = i;
        this.v = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(Object obj, ev6 ev6Var, String str, sr9 sr9Var, gt5 gt5Var, int i, int i2) {
        this.w = obj;
        this.x = ev6Var;
        this.y = str;
        this.z = sr9Var;
        this.t = gt5Var;
        this.u = i;
        this.v = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(String str, et5 et5Var, sr9 sr9Var, String str2, t5h t5hVar, int i, int i2) {
        this.y = str;
        this.w = et5Var;
        this.z = sr9Var;
        this.x = str2;
        this.t = t5hVar;
        this.u = i;
        this.v = i2;
    }
}
