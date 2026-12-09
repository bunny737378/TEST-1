package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dbc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ dbc(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        byte b = this.q;
        byte b2 = 11;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 1:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 3:
                return ((bj9) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 4:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 5:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 6:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 7:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 9:
                return ((i8c) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 10:
                return ((bj9) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 11:
                return ((ysc) obj3).j(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 12:
                return ((ysc) obj3).j(((ArrayList) obj2).get(((Number) obj).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((ysc) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 14:
                return ((ysc) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 15:
                int iIntValue = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 16:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                u6d u6dVar = (u6d) obj3;
                k24 k24Var = (k24) obj2;
                s6d s6dVar = (s6d) u6dVar.c.getValue();
                deb debVarB = s6dVar.b();
                deb debVarL = zBooleanValue ? debVarB.l(k24Var) : debVarB.d(k24Var);
                u6dVar.e(s6dVar.a, debVarL);
                i53.A(e9e.r(u6dVar), null, null, new oza(u6dVar, s6dVar, debVarL, null, (byte) 20), 3);
                return woiVar;
            case 17:
                int iIntValue2 = ((Number) obj).intValue();
                return ((iu) obj3).p(Integer.valueOf(iIntValue2), ((mx6) obj2).get(iIntValue2));
            case 18:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                i7d i7dVar = (i7d) obj3;
                cyb cybVar = (cyb) obj2;
                n5g n5gVar = i7dVar.f;
                deb debVar = ((g7d) n5gVar.getValue()).c;
                deb debVarL2 = zBooleanValue2 ? debVar.l(cybVar) : debVar.d(cybVar);
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, g7d.b((g7d) value, null, null, debVarL2, 3)));
                i53.A(e9e.r(i7dVar), null, null, new lbc(b2, ja3Var, i7dVar, debVarL2), 3);
                return woiVar;
            case 19:
                int iIntValue3 = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue3), ((mx6) obj2).get(iIntValue3));
            case 20:
                int iIntValue4 = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue4), ((List) obj2).get(iIntValue4));
            case 21:
                int iIntValue5 = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue5), ((List) obj2).get(iIntValue5));
            case 22:
                int iIntValue6 = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue6), ((List) obj2).get(iIntValue6));
            case 23:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                e8d e8dVar = (e8d) obj3;
                xtc xtcVar = (xtc) obj2;
                n5g n5gVar2 = e8dVar.c;
                deb debVar2 = ((d8d) n5gVar2.getValue()).c;
                deb debVarL3 = zBooleanValue3 ? debVar2.l(xtcVar) : debVar2.d(xtcVar);
                n5gVar2.n(null, d8d.a((d8d) n5gVar2.getValue(), null, null, debVarL3, 11));
                i53.A(e9e.r(e8dVar), null, null, new lbc((byte) 13, ja3Var, (Object) e8dVar, (Object) debVarL3), 3);
                return woiVar;
            case 24:
                int iIntValue7 = ((Number) obj).intValue();
                return ((adb) obj3).p(Integer.valueOf(iIntValue7), ((mx6) obj2).get(iIntValue7));
            case 25:
                return ((ysc) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 26:
                return ((pid) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 27:
                return ((pid) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 28:
                return ((pid) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            default:
                return ((pid) obj3).j(((List) obj2).get(((Number) obj).intValue()));
        }
    }
}
