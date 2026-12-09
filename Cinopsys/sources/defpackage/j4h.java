package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j4h implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ j4h(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        a5h a5hVarB;
        f2g f2gVar;
        String str;
        String strA;
        String str2;
        String strA2;
        String str3;
        String strA3;
        String str4;
        String strA4;
        byte b = this.q;
        mp4 mp4Var = mp4.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 2:
                return woiVar;
            case 1:
            case 3:
                return woiVar;
            case 4:
                ((u4h) obj).getClass();
                return woiVar;
            case 5:
                return woiVar;
            case 6:
                a40 a40Var = (a40) obj;
                Object obj2 = a40Var.a;
                if (!(obj2 instanceof pv7) || (a5hVarB = ((pv7) obj2).b()) == null || (a5hVarB.a == null && a5hVarB.b == null && a5hVarB.c == null && a5hVarB.d == null)) {
                    return bn1.h(a40Var);
                }
                Object obj3 = a40Var.a;
                obj3.getClass();
                a5h a5hVarB2 = ((pv7) obj3).b();
                if (a5hVarB2 == null || (f2gVar = a5hVarB2.a) == null) {
                    f2gVar = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65535);
                }
                return bn1.h(a40Var, new a40(a40Var.b, a40Var.c, f2gVar));
            case 7:
                ((l8e) obj).b(i8e.C, woiVar);
                return woiVar;
            case 8:
                obj.getClass();
                List list = (List) obj;
                Object obj4 = list.get(0);
                obj4.getClass();
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = list.get(1);
                obj5.getClass();
                int iIntValue2 = ((Integer) obj5).intValue();
                Object obj6 = list.get(2);
                obj6.getClass();
                boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                Object obj7 = list.get(3);
                obj7.getClass();
                Object objJ = ((gt5) l47.g.u).j(obj7);
                objJ.getClass();
                return new u5h((l47) objJ, iIntValue, iIntValue2, zBooleanValue);
            case 9:
            case 10:
            case 11:
                ((Long) obj).getClass();
                return woiVar;
            case 12:
                ((Integer) obj).getClass();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(i8e.e, woiVar);
                return woiVar;
            case 14:
                return woiVar;
            case 15:
                j8e.x((l8e) obj);
                return woiVar;
            case 16:
                j8e.x((l8e) obj);
                return woiVar;
            case 17:
                List list2 = (List) obj;
                int i = (list2.size() <= 3 || !e77.i(list2.get(3), 1)) ? 0 : 1;
                Object obj8 = list2.get(0);
                obj8.getClass();
                int iIntValue3 = ((Integer) obj8).intValue();
                Object obj9 = list2.get(1);
                obj9.getClass();
                int iIntValue4 = ((Integer) obj9).intValue();
                Object obj10 = list2.get(2);
                obj10.getClass();
                return new rah(iIntValue3, iIntValue4, i, ((Boolean) obj10).booleanValue());
            case 18:
                cbh cbhVar = (cbh) obj;
                cbhVar.getClass();
                int i2 = hbh.a[cbhVar.ordinal()];
                if (i2 == 1) {
                    return "title";
                }
                if (i2 == 2) {
                    return "title_and_description";
                }
                qp3.c();
                return null;
            case 19:
                i66 i66Var = (i66) obj;
                i66Var.getClass();
                return i66Var.a.name();
            case 20:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 21:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, 6, null, ihk.X, 6);
                return woiVar;
            case 22:
                weh wehVar = (weh) obj;
                wehVar.getClass();
                return Integer.valueOf(wehVar.a);
            case 23:
                j8e.r((l8e) obj, 1);
                return woiVar;
            case 24:
                String str5 = (String) obj;
                str5.getClass();
                return new osh(str5);
            case 25:
                String str6 = (String) obj;
                str6.getClass();
                return new xr2(new ur2(Integer.parseInt(str6)));
            case 26:
                e4j e4jVar = (e4j) obj;
                e4jVar.getClass();
                hai haiVar = e4jVar.e;
                haiVar.getClass();
                yyh yyhVar = haiVar.c;
                String strValueOf = String.valueOf(yyhVar.a);
                String str7 = haiVar.a;
                Integer num = haiVar.b;
                bzh bzhVar = haiVar.u;
                if (bzhVar != null) {
                    String strB = bzhVar.b();
                    strA = bzhVar.a();
                    str = strB;
                } else {
                    str = null;
                    strA = null;
                }
                String str8 = haiVar.e;
                Integer num2 = haiVar.f;
                Double d = haiVar.k;
                Integer num3 = yyhVar.d;
                String str9 = yyhVar.c;
                Integer num4 = haiVar.x;
                String str10 = haiVar.w;
                List list3 = haiVar.r;
                return new rvb(strValueOf, str7, num, str, strA, str8, num2, d, num3, str9, num4, true, false, false, str10, list3 == null ? mp4Var : list3, 12288);
            case 27:
                u3j u3jVar = (u3j) obj;
                u3jVar.getClass();
                l1i l1iVar = u3jVar.d;
                l1iVar.getClass();
                yyh yyhVar2 = l1iVar.c;
                String strValueOf2 = String.valueOf(yyhVar2.a);
                String str11 = l1iVar.a;
                Integer num5 = l1iVar.b;
                bzh bzhVar2 = l1iVar.u;
                if (bzhVar2 != null) {
                    String strB2 = bzhVar2.b();
                    strA2 = bzhVar2.a();
                    str2 = strB2;
                } else {
                    str2 = null;
                    strA2 = null;
                }
                String str12 = l1iVar.e;
                Integer num6 = l1iVar.f;
                Double d2 = l1iVar.k;
                Integer num7 = yyhVar2.d;
                String str13 = yyhVar2.c;
                String str14 = l1iVar.w;
                List list4 = l1iVar.r;
                return new rvb(strValueOf2, str11, num5, str2, strA2, str12, num6, d2, num7, str13, null, false, false, false, str14, list4 == null ? mp4Var : list4, 13312);
            case 28:
                b8j b8jVar = (b8j) obj;
                b8jVar.getClass();
                hai haiVar2 = b8jVar.f;
                haiVar2.getClass();
                yyh yyhVar3 = haiVar2.c;
                String strValueOf3 = String.valueOf(yyhVar3.a);
                String str15 = haiVar2.a;
                Integer num8 = haiVar2.b;
                bzh bzhVar3 = haiVar2.u;
                if (bzhVar3 != null) {
                    String strB3 = bzhVar3.b();
                    strA3 = bzhVar3.a();
                    str3 = strB3;
                } else {
                    str3 = null;
                    strA3 = null;
                }
                String str16 = haiVar2.e;
                Integer num9 = haiVar2.f;
                Double d3 = haiVar2.k;
                Integer num10 = yyhVar3.d;
                String str17 = yyhVar3.c;
                Integer num11 = haiVar2.x;
                String str18 = haiVar2.w;
                List list5 = haiVar2.r;
                return new rvb(strValueOf3, str15, num8, str3, strA3, str16, num9, d3, num10, str17, num11, true, false, false, str18, list5 == null ? mp4Var : list5, 12288);
            default:
                p7j p7jVar = (p7j) obj;
                p7jVar.getClass();
                l1i l1iVar2 = p7jVar.f;
                l1iVar2.getClass();
                yyh yyhVar4 = l1iVar2.c;
                String strValueOf4 = String.valueOf(yyhVar4.a);
                String str19 = l1iVar2.a;
                Integer num12 = l1iVar2.b;
                bzh bzhVar4 = l1iVar2.u;
                if (bzhVar4 != null) {
                    String strB4 = bzhVar4.b();
                    strA4 = bzhVar4.a();
                    str4 = strB4;
                } else {
                    str4 = null;
                    strA4 = null;
                }
                String str20 = l1iVar2.e;
                Integer num13 = l1iVar2.f;
                Double d4 = l1iVar2.k;
                Integer num14 = yyhVar4.d;
                String str21 = yyhVar4.c;
                String str22 = l1iVar2.w;
                List list6 = l1iVar2.r;
                return new rvb(strValueOf4, str19, num12, str4, strA4, str20, num13, d4, num14, str21, null, false, false, false, str22, list6 == null ? mp4Var : list6, 13312);
        }
    }
}
