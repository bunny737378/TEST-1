package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gl5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ gl5(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        switch (this.q) {
            case 0:
                return ((fw4) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 1:
                return ((fw4) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 2:
                return ((fw4) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 3:
                return ((sp5) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 4:
                return ((sp5) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
            case 5:
                return ((sp5) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 6:
                int iIntValue = ((Number) obj).intValue();
                return ((se2) this.u).p(Integer.valueOf(iIntValue), ((List) this.t).get(iIntValue));
            case 7:
                int iIntValue2 = ((Number) obj).intValue();
                ((List) this.u).get(iIntValue2);
                return ((gt5) this.t).j(Integer.valueOf(iIntValue2));
            case 8:
                int iIntValue3 = ((Number) obj).intValue();
                return ((qj3) this.u).p(Integer.valueOf(iIntValue3), ((List) this.t).get(iIntValue3));
            case 9:
                bc4 bc4Var = (bc4) this.u;
                Object obj2 = bc4Var.c;
                fy1 fy1Var = (fy1) this.t;
                synchronized (obj2) {
                    ((ArrayList) bc4Var.b).remove(fy1Var);
                }
                return woi.a;
            case 10:
                return ((et6) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 11:
                return ((et6) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 12:
                return ((rw7) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iIntValue4 = ((Number) obj).intValue();
                return ((dp7) this.u).p(Integer.valueOf(iIntValue4), ((List) this.t).get(iIntValue4));
            case 14:
                return ((rw7) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 15:
                return ((rw7) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 16:
                return ((md9) this.u).j(((ArrayList) this.t).get(((Number) obj).intValue()));
            case 17:
                return ((md9) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 18:
                return ((md9) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 19:
                return ((md9) this.u).j(((ArrayList) this.t).get(((Number) obj).intValue()));
            case 20:
                return ((md9) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 21:
                return ((c7a) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 22:
                return ((c7a) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 23:
                return ((c7a) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 24:
                return ((c7a) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 25:
                return ((c7a) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 26:
                return ((wva) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 27:
                return ((wva) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 28:
                return ((wva) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            default:
                return ((wva) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
        }
    }
}
