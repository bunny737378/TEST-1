package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pbi {
    public static final ef8 a = new ef8("TraktShowDetailRepository");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    public static final cte b(hai haiVar) {
        String strB;
        String strA;
        ?? arrayList;
        List list;
        yyh yyhVar = haiVar.c;
        cth cthVar = haiVar.z;
        String strValueOf = String.valueOf(yyhVar.a);
        String str = haiVar.a;
        Integer num = haiVar.b;
        String str2 = haiVar.e;
        bzh bzhVar = haiVar.u;
        if (bzhVar != null) {
            strB = bzhVar.b();
            strA = bzhVar.a();
        } else {
            strB = null;
            strA = null;
        }
        mp4 mp4Var = mp4.q;
        if (bzhVar == null || (list = bzhVar.a) == null) {
            arrayList = mp4Var;
        } else {
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add("https://" + ((String) it.next()));
            }
        }
        Double d = haiVar.k;
        Integer num2 = haiVar.l;
        Integer num3 = haiVar.f;
        gu3 gu3Var = gu3.a;
        ea8 ea8VarA = gu3.a(haiVar.w, cthVar != null ? cthVar.c : null);
        String str3 = haiVar.j;
        String str4 = haiVar.A;
        List list2 = haiVar.r;
        List list3 = list2 == null ? mp4Var : list2;
        List listP = bn1.P(haiVar.h);
        Integer num4 = haiVar.x;
        String str5 = haiVar.y;
        String str6 = haiVar.o;
        List list4 = haiVar.p;
        String str7 = haiVar.d;
        String str8 = haiVar.i;
        vth vthVar = haiVar.v;
        List list5 = vthVar != null ? vthVar.a : null;
        String str9 = haiVar.B;
        ore oreVar = cthVar != null ? new ore(cthVar.a, cthVar.b, cthVar.c) : null;
        zi8 zi8Var = new zi8();
        zi8Var.put(zs6.t, String.valueOf(yyhVar.a));
        String str10 = yyhVar.c;
        if (str10 != null) {
        }
        Integer num5 = yyhVar.d;
        if (num5 != null) {
        }
        Integer num6 = yyhVar.e;
        if (num6 != null) {
        }
        String str11 = yyhVar.b;
        if (str11 != null) {
            zi8Var.put(zs6.z, str11);
        }
        return new cte(strValueOf, str, num, str2, strB, strA, arrayList, d, num2, num3, ea8VarA, str3, str4, null, list3, listP, false, null, null, num4, num4, mp4Var, str5, str6, list4, str7, str8, list5, str9, oreVar, zi8Var.b(), null, null, null, null, null, haiVar.m, -2147344384, 15);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0058 A[SYNTHETIC] */
    public static final cte c(cte cteVar, cnh cnhVar, String str) {
        List list;
        List list2;
        ArrayList arrayList;
        Integer num;
        cteVar.getClass();
        str.getClass();
        if (cnhVar == null) {
            return cteVar;
        }
        String strA = cteVar.w;
        if (strA == null) {
            strA = cnhVar.a(str);
            if (strA == null) {
                strA = cnhVar.a("US");
            }
        } else {
            if (xcg.X0(strA)) {
                strA = null;
            }
            if (strA == null) {
                strA = cnhVar.a(str);
                if (strA == null) {
                    strA = cnhVar.a("US");
                }
            }
        }
        String str2 = strA;
        String str3 = cteVar.x;
        if (str3 == null) {
            str3 = cnhVar.z;
        } else {
            if (xcg.X0(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = cnhVar.z;
            }
        }
        String str4 = str3;
        List list3 = cteVar.y;
        if (list3 == null) {
            list = cnhVar.d;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!xcg.X0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    list2 = null;
                } else {
                    list2 = arrayList;
                }
            } else {
                list2 = null;
            }
        } else {
            if (list3.isEmpty()) {
                list3 = null;
            }
            if (list3 != null) {
                list2 = list3;
            } else {
                list = cnhVar.d;
                if (list != null) {
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        if (!xcg.X0((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        list2 = arrayList;
                    } else {
                        list2 = null;
                    }
                } else {
                    list2 = null;
                }
            }
        }
        String str5 = cteVar.l;
        if (str5 == null) {
            str5 = cnhVar.o;
        } else {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = cnhVar.o;
            }
        }
        String str6 = str5;
        String str7 = cteVar.z;
        if (str7 == null) {
            str7 = cnhVar.n;
        } else {
            if (xcg.X0(str7)) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = cnhVar.n;
            }
        }
        String str8 = str7;
        Integer num2 = cteVar.j;
        if (num2 == null) {
            List list4 = cnhVar.f;
            num = list4 != null ? (Integer) ql2.M0(list4) : null;
        } else {
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            if (num2 != null) {
                num = num2;
            } else {
                List list5 = cnhVar.f;
                num = list5 != null ? (Integer) ql2.M0(list5) : null;
            }
        }
        return cte.a(cteVar, null, null, null, null, null, null, null, null, num, str6, null, null, null, str2, str4, list2, str8, null, null, null, null, null, -62917121, 31);
    }
}
