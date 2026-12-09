package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uib implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ uib(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        c8a c8aVarA;
        byte b = this.q;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                int i = ((nx4) obj2).a;
                n5g n5gVar = ((l8a) obj3).h;
                do {
                    value = n5gVar.getValue();
                    c8aVarA = (c8a) value;
                    wib wibVar = c8aVarA.f;
                    if (wibVar != null) {
                        mx6 mx6Var = wibVar.k;
                        c8aVarA = c8a.a(c8aVarA, null, null, null, null, null, wib.a(wibVar, null, false, null, null, null, null, false, false, ayc.h0(ql2.m1(mx6Var.contains(Integer.valueOf(i)) ? ql2.d1(mx6Var, Integer.valueOf(i)) : ql2.g1(mx6Var, Integer.valueOf(i)))), false, 3071), 0, 0, 223);
                    }
                } while (!n5gVar.i(value, c8aVarA));
                return woi.a;
            case 1:
                return ((wva) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                int iIntValue = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 3:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 4:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 5:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 6:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 7:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 9:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 10:
                return ((nwb) obj3).j(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 11:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 12:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 14:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 15:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 16:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 17:
                return ((nwb) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 18:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 19:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 20:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 21:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 22:
                return ((bj9) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 23:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 24:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 25:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 26:
                return ((bj9) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 27:
                return ((jac) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 28:
                return ((jac) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            default:
                return ((jac) obj3).j(((List) obj2).get(((Number) obj).intValue()));
        }
    }
}
