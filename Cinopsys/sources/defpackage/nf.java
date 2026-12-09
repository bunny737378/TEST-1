package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nf implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Serializable y;

    public /* synthetic */ nf(int i, int i2, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, ArrayList arrayList) {
        this.t = i;
        this.u = i2;
        this.v = gt5Var;
        this.x = et5Var;
        this.w = gt5Var2;
        this.y = arrayList;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        int i2 = this.t;
        Serializable serializable = this.y;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj4;
                et5 et5Var = (et5) obj2;
                gt5 gt5Var2 = (gt5) obj3;
                ArrayList arrayList = (ArrayList) serializable;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fT = i2 != i ? 0.88f + (zsk.t(((Number) gt5Var.j(Integer.valueOf(i2))).floatValue(), 0.0f, 1.0f) * 0.12f) : 1.0f;
                xcdVar.o(fT);
                xcdVar.p(fT);
                if (i2 != i) {
                    xcdVar.c((dg.n(((Number) et5Var.b()).floatValue(), ((Number) dg.c.get(((Number) gt5Var2.j(Integer.valueOf(arrayList.indexOf(Integer.valueOf(i2))))).intValue())).floatValue(), 0.07f) * 0.65f) + 0.35f);
                }
                break;
            default:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d((String) obj4, "id", false);
                kadVar.d((String) obj3, "type", false);
                kadVar.d((String) obj2, "sort_by", false);
                kadVar.d((String) serializable, "sort_how", false);
                kadVar.e(cg5.g(i2, kadVar, "page", false, i), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ nf(int i, int i2, String str, String str2, String str3, String str4) {
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = str4;
        this.t = i;
        this.u = i2;
    }
}
