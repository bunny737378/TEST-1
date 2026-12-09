package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vn1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Serializable t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ vn1(Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.t = serializable;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                lib[] libVarArr = (lib[]) obj7;
                List list = (List) obj6;
                ab9 ab9Var = (ab9) obj5;
                m1d m1dVar = (m1d) obj4;
                m1d m1dVar2 = (m1d) obj3;
                wn1 wn1Var = (wn1) obj2;
                kib kibVar = (kib) obj;
                int length = libVarArr.length;
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    lib libVar = libVarArr[i2];
                    libVar.getClass();
                    tn1.d(kibVar, libVar, (sa9) list.get(i), ab9Var.getLayoutDirection(), m1dVar.q, m1dVar2.q, wn1Var.a);
                    i2++;
                    i++;
                }
                return woiVar;
            default:
                sm1 sm1Var = (sm1) obj7;
                c4a c4aVar = (c4a) obj6;
                c4a c4aVar2 = (c4a) obj5;
                c4a c4aVar3 = (c4a) obj4;
                c4a c4aVar4 = (c4a) obj3;
                m7a m7aVar = (m7a) obj2;
                sm1 sm1Var2 = (sm1) obj;
                sm1Var2.getClass();
                if (sm1Var2 != sm1Var) {
                    m7a.h(m7aVar, sm1Var2);
                    return woiVar;
                }
                int iOrdinal = sm1Var2.ordinal();
                if (iOrdinal == 0) {
                    c4aVar.l(woiVar);
                    return woiVar;
                }
                if (iOrdinal == 1) {
                    c4aVar2.l(woiVar);
                    return woiVar;
                }
                if (iOrdinal == 2) {
                    c4aVar3.l(woiVar);
                    return woiVar;
                }
                if (iOrdinal == 3) {
                    c4aVar4.l(woiVar);
                    return woiVar;
                }
                qp3.c();
                return null;
        }
    }
}
