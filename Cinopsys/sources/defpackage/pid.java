package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pid implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ pid(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 13;
        vo4 vo4Var = null;
        vo4Var = null;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return (Comparable) k3bVar.t;
            case 1:
                cmd cmdVar = (cmd) obj;
                cmdVar.getClass();
                return cmdVar.a();
            case 2:
                String str = (String) obj;
                str.getClass();
                return gmd.f(str);
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                return gmd.f(str2);
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                return gmd.f(str3);
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                return gmd.f(str4);
            case 6:
                String str5 = (String) obj;
                str5.getClass();
                return gmd.f(str5);
            case 7:
                k3b k3bVar2 = (k3b) obj;
                k3bVar2.getClass();
                return cg5.m((String) k3bVar2.q, "=", (String) k3bVar2.t);
            case 8:
                String str6 = (String) obj;
                str6.getClass();
                return ql2.R0(xcg.l1(str6, new char[]{'-', '_', ' '}, 6), " ", null, null, new pid(b2), 30);
            case 9:
                String str7 = (String) obj;
                str7.getClass();
                String upperCase = str7.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            case 10:
                String str8 = (String) obj;
                str8.getClass();
                return ql2.R0(xcg.l1(str8, new char[]{'-', '_', ' '}, 6), " ", null, null, new pid(b2), 30);
            case 11:
                String str9 = (String) obj;
                str9.getClass();
                String upperCase2 = str9.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                return upperCase2;
            case 12:
                String str10 = (String) obj;
                str10.getClass();
                String upperCase3 = str10.toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                return upperCase3;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                String str11 = (String) obj;
                str11.getClass();
                if (str11.length() <= 0) {
                    return str11;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str11.charAt(0));
                strValueOf.getClass();
                String upperCase4 = strValueOf.toUpperCase(Locale.ROOT);
                upperCase4.getClass();
                sb.append((Object) upperCase4);
                sb.append(str11.substring(1));
                return sb.toString();
            case 14:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                Object obj3 = list.get(1);
                pq6 pq6Var = dok.K0;
                if (!e77.i(obj3, Boolean.FALSE) && obj3 != null) {
                    vo4Var = (vo4) ((gt5) pq6Var.u).j(obj3);
                }
                vo4Var.getClass();
                return new pjb(vo4Var.a, zBooleanValue);
            case 15:
                obj.getClass();
                return new vo4(((Integer) obj).intValue());
            case 16:
                obj.getClass();
                return new ku7(((Integer) obj).intValue());
            case 17:
                obj.getClass();
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                d5h d5hVar = (e77.i(obj4, Boolean.FALSE) || obj4 == null) ? null : (d5h) ((gt5) dok.N0.u).j(obj4);
                d5hVar.getClass();
                int i = d5hVar.a;
                Object obj5 = list2.get(1);
                Boolean bool2 = obj5 != null ? (Boolean) obj5 : null;
                bool2.getClass();
                return new e5h(i, bool2.booleanValue());
            case 18:
                obj.getClass();
                return new d5h(((Integer) obj).intValue());
            case 19:
                ((ph4) obj).getClass();
                return woiVar;
            case 20:
                return Integer.valueOf(((vpd) obj).b);
            case 21:
                return Integer.valueOf(((vpd) obj).c.b());
            case 22:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                return dbb.V(qh9Var);
            case 23:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                return bjb.p("person_", if9Var.a);
            case 24:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                return bjb.p("list_", ka4Var.a);
            case 25:
                ((qh9) obj).getClass();
                return woiVar;
            case 26:
                ((qh9) obj).getClass();
                return woiVar;
            case 27:
                ((qh9) obj).getClass();
                return woiVar;
            case 28:
                ((qh9) obj).getClass();
                return woiVar;
            default:
                h0e h0eVar = (h0e) obj;
                h0eVar.getClass();
                return Integer.valueOf(h0eVar.a);
        }
    }
}
