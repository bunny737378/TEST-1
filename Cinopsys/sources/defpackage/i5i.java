package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i5i extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ p5i B;
    public final /* synthetic */ String C;
    public final /* synthetic */ byte w;
    public az3 x;
    public List y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i5i(p5i p5iVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = p5iVar;
        this.C = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((i5i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.C;
        p5i p5iVar = this.B;
        switch (b) {
            case 0:
                i5i i5iVar = new i5i(p5iVar, str, ja3Var, (byte) 0);
                i5iVar.A = obj;
                return i5iVar;
            default:
                i5i i5iVar2 = new i5i(p5iVar, str, ja3Var, (byte) 1);
                i5iVar2.A = obj;
                return i5iVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x0308  */
    /* JADX WARN: Code duplicated, block: B:108:0x030b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0327  */
    /* JADX WARN: Code duplicated, block: B:112:0x032c  */
    /* JADX WARN: Code duplicated, block: B:114:0x033c  */
    /* JADX WARN: Code duplicated, block: B:116:0x033f  */
    /* JADX WARN: Code duplicated, block: B:119:0x035f  */
    /* JADX WARN: Code duplicated, block: B:121:0x037e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0387  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:126:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d0 A[LOOP:8: B:128:0x03ca->B:130:0x03d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:138:0x0402  */
    /* JADX WARN: Code duplicated, block: B:140:0x040e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0411  */
    /* JADX WARN: Code duplicated, block: B:143:0x0414  */
    /* JADX WARN: Code duplicated, block: B:145:0x0419  */
    /* JADX WARN: Code duplicated, block: B:147:0x041c  */
    /* JADX WARN: Code duplicated, block: B:150:0x042b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0437  */
    /* JADX WARN: Code duplicated, block: B:153:0x043a  */
    /* JADX WARN: Code duplicated, block: B:155:0x043d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0453  */
    /* JADX WARN: Code duplicated, block: B:166:0x047d  */
    /* JADX WARN: Code duplicated, block: B:179:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:182:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x007b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x043e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x048a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    /* JADX WARN: Code duplicated, block: B:34:0x0105  */
    /* JADX WARN: Code duplicated, block: B:38:0x011c  */
    /* JADX WARN: Code duplicated, block: B:40:0x013b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:44:0x0163  */
    /* JADX WARN: Code duplicated, block: B:45:0x0166  */
    /* JADX WARN: Code duplicated, block: B:49:0x0194  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01af  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01db  */
    /* JADX WARN: Code duplicated, block: B:69:0x01de  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:80:0x021e  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        az3 az3Var;
        az3 az3VarC;
        Object objC;
        List list;
        Object objT;
        List list2;
        ?? arrayList;
        ?? arrayList2;
        List list3;
        List arrayList3;
        ArrayList arrayListF1;
        ArrayList arrayList4;
        int size;
        int i;
        ArrayList arrayList5;
        Object obj2;
        ArrayList arrayList6;
        Iterator it;
        vth vthVar;
        List list4;
        Iterator it2;
        vth vthVar2;
        List list5;
        bzh bzhVar;
        String strA;
        String strB;
        List list6;
        List list7;
        Iterator it3;
        int size2;
        Iterator it4;
        bzh bzhVar2;
        Object obj3;
        ?? A;
        List list8;
        List list9;
        Integer num;
        int iIntValue;
        az3 az3VarC2;
        Object objC2;
        List list10;
        Object objT2;
        List list11;
        List<p7j> list12;
        ArrayList arrayList7;
        List list13;
        List list14;
        ArrayList arrayList8;
        Iterator it5;
        List arrayList9;
        ArrayList arrayListF2;
        ArrayList arrayList10;
        int size3;
        int i2;
        ArrayList arrayList11;
        Object obj4;
        ArrayList arrayList12;
        Iterator it6;
        vth vthVar3;
        List list15;
        Iterator it7;
        vth vthVar4;
        List list16;
        bzh bzhVar3;
        String strA2;
        String strB2;
        List list17;
        List list18;
        bzh bzhVar4;
        ?? A2;
        ?? r18;
        List list19;
        List list20;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        List list21 = mp4.q;
        p5i p5iVar = this.B;
        String str = this.C;
        byte b2 = 5;
        byte b3 = 2;
        byte b4 = 3;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.A;
                byte b5 = this.z;
                if (b5 != 0) {
                    if (b5 == 1) {
                        az3VarC = this.x;
                        d26.N(obj);
                        objC = obj;
                        az3Var = null;
                    } else {
                        if (b5 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        List list22 = this.y;
                        d26.N(obj);
                        list = list22;
                        az3Var = null;
                        objT = obj;
                    }
                    list2 = (List) ((pbd) objT).d;
                    if (list != null) {
                        List listN1 = ql2.n1(list, new y8f((byte) 24));
                        arrayList = new ArrayList(rl2.t0(listN1, 10));
                        it4 = listN1.iterator();
                        while (it4.hasNext()) {
                            u3j u3jVar = (u3j) it4.next();
                            l1i l1iVar = u3jVar.d;
                            l1iVar.getClass();
                            yyh yyhVar = l1iVar.c;
                            String strValueOf = String.valueOf(yyhVar.a);
                            String str2 = l1iVar.a;
                            Integer num2 = l1iVar.b;
                            bzhVar2 = l1iVar.u;
                            if (bzhVar2 != null) {
                                String strB3 = bzhVar2.b();
                                A = bzhVar2.a();
                                obj3 = strB3;
                            } else {
                                az3 az3Var2 = az3Var;
                                obj3 = az3Var2;
                                A = az3Var2;
                            }
                            String str3 = l1iVar.e;
                            Iterator it8 = it4;
                            Integer num3 = l1iVar.f;
                            Double d = l1iVar.k;
                            Integer num4 = yyhVar.d;
                            String str4 = yyhVar.c;
                            String str5 = l1iVar.w;
                            list8 = l1iVar.r;
                            if (list8 == null) {
                                list9 = list21;
                            } else {
                                list9 = list8;
                            }
                            ?? r13 = obj3;
                            rvb rvbVar = new rvb(strValueOf, str2, num2, r13, A, str3, num3, d, num4, str4, null, false, false, false, str5, list9, 13312);
                            num = u3jVar.d.f;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            int i3 = u3jVar.a;
                            arrayList.add(new r3j(rvbVar, iIntValue * i3, i3, u3jVar.b));
                            it4 = it8;
                            az3Var = null;
                        }
                    } else {
                        arrayList = list21;
                    }
                    if (list2 != null) {
                        List<e4j> listN2 = ql2.n1(list2, new y8f((byte) 25));
                        arrayList2 = new ArrayList(rl2.t0(listN2, 10));
                        for (e4j e4jVar : listN2) {
                            hai haiVar = e4jVar.e;
                            haiVar.getClass();
                            yyh yyhVar2 = haiVar.c;
                            String strValueOf2 = String.valueOf(yyhVar2.a);
                            String str6 = haiVar.a;
                            Integer num5 = haiVar.b;
                            bzhVar = haiVar.u;
                            if (bzhVar != null) {
                                strB = bzhVar.b();
                                strA = bzhVar.a();
                            } else {
                                strA = null;
                                strB = null;
                            }
                            String str7 = haiVar.e;
                            String str8 = strB;
                            Integer num6 = haiVar.f;
                            List list23 = list2;
                            Double d2 = haiVar.k;
                            Integer num7 = yyhVar2.d;
                            String str9 = yyhVar2.c;
                            Integer num8 = haiVar.x;
                            String str10 = haiVar.w;
                            list6 = haiVar.r;
                            if (list6 == null) {
                                list7 = list21;
                            } else {
                                list7 = list6;
                            }
                            rvb rvbVar2 = new rvb(strValueOf2, str6, num5, str8, strA, str7, num6, d2, num7, str9, num8, true, false, false, str10, list7, 12288);
                            it3 = e4jVar.f.iterator();
                            size2 = 0;
                            while (it3.hasNext()) {
                                size2 += ((a4j) it3.next()).b.size();
                            }
                            arrayList2.add(new b4j(rvbVar2, size2, e4jVar.b));
                            list2 = list23;
                        }
                    } else {
                        arrayList2 = list21;
                    }
                    list3 = list2;
                    if (list3 != null) {
                        arrayList3 = new ArrayList();
                        it2 = list3.iterator();
                        while (it2.hasNext()) {
                            vthVar2 = ((e4j) it2.next()).e.v;
                            if (vthVar2 != null) {
                                list5 = vthVar2.a;
                            } else {
                                list5 = null;
                            }
                            if (list5 == null) {
                                list5 = list21;
                            }
                            vl2.x0(arrayList3, list5);
                        }
                    } else {
                        arrayList3 = list21;
                    }
                    if (list != null) {
                        arrayList6 = new ArrayList();
                        it = list.iterator();
                        while (it.hasNext()) {
                            vthVar = ((u3j) it.next()).d.v;
                            if (vthVar != null) {
                                list4 = vthVar.a;
                            } else {
                                list4 = null;
                            }
                            if (list4 == null) {
                                list4 = list21;
                            }
                            vl2.x0(arrayList6, list4);
                        }
                        list21 = arrayList6;
                    }
                    arrayListF1 = ql2.f1(arrayList3, list21);
                    arrayList4 = new ArrayList();
                    size = arrayListF1.size();
                    i = 0;
                    while (i < size) {
                        obj2 = arrayListF1.get(i);
                        i++;
                        if (!xcg.X0((String) obj2)) {
                            arrayList4.add(obj2);
                        }
                    }
                    List listY1 = ql2.y1(ql2.C1(arrayList4));
                    arrayList5 = new ArrayList();
                    for (Object obj5 : listY1) {
                        if (vbb.o0((String) obj5)) {
                            arrayList5.add(obj5);
                        }
                    }
                    List listB1 = ql2.B1(arrayList5);
                    Collections.shuffle(listB1);
                    return new i3j((List) arrayList2, (List) arrayList, ql2.q1(listB1, 5));
                }
                d26.N(obj);
                az3Var = null;
                az3 az3VarC3 = i53.c(hc3Var, null, new a5i(p5iVar, str, az3Var, b3), 3);
                az3VarC = i53.c(hc3Var, null, new a5i(p5iVar, str, az3Var, b4), 3);
                this.A = null;
                this.x = az3VarC;
                this.z = (byte) 1;
                objC = az3VarC3.C(this);
                if (objC == jc3Var) {
                    return jc3Var;
                }
                list = (List) ((pbd) objC).d;
                this.A = az3Var;
                this.x = az3Var;
                this.y = list;
                this.z = (byte) 2;
                objT = az3VarC.T(this);
                if (objT == jc3Var) {
                    return jc3Var;
                }
                list2 = (List) ((pbd) objT).d;
                if (list != null) {
                    List listN3 = ql2.n1(list, new y8f((byte) 24));
                    arrayList = new ArrayList(rl2.t0(listN3, 10));
                    it4 = listN3.iterator();
                    while (it4.hasNext()) {
                        u3j u3jVar2 = (u3j) it4.next();
                        l1i l1iVar2 = u3jVar2.d;
                        l1iVar2.getClass();
                        yyh yyhVar3 = l1iVar2.c;
                        String strValueOf3 = String.valueOf(yyhVar3.a);
                        String str11 = l1iVar2.a;
                        Integer num9 = l1iVar2.b;
                        bzhVar2 = l1iVar2.u;
                        if (bzhVar2 != null) {
                            String strB4 = bzhVar2.b();
                            A = bzhVar2.a();
                            obj3 = strB4;
                        } else {
                            az3 az3Var3 = az3Var;
                            obj3 = az3Var3;
                            A = az3Var3;
                        }
                        String str12 = l1iVar2.e;
                        Iterator it9 = it4;
                        Integer num10 = l1iVar2.f;
                        Double d3 = l1iVar2.k;
                        Integer num11 = yyhVar3.d;
                        String str13 = yyhVar3.c;
                        String str14 = l1iVar2.w;
                        list8 = l1iVar2.r;
                        if (list8 == null) {
                            list9 = list21;
                        } else {
                            list9 = list8;
                        }
                        ?? r14 = obj3;
                        rvb rvbVar3 = new rvb(strValueOf3, str11, num9, r14, A, str12, num10, d3, num11, str13, null, false, false, false, str14, list9, 13312);
                        num = u3jVar2.d.f;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int i4 = u3jVar2.a;
                        arrayList.add(new r3j(rvbVar3, iIntValue * i4, i4, u3jVar2.b));
                        it4 = it9;
                        az3Var = null;
                    }
                } else {
                    arrayList = list21;
                }
                if (list2 != null) {
                    List<e4j> listN4 = ql2.n1(list2, new y8f((byte) 25));
                    arrayList2 = new ArrayList(rl2.t0(listN4, 10));
                    while (r1.hasNext()) {
                        hai haiVar2 = e4jVar.e;
                        haiVar2.getClass();
                        yyh yyhVar4 = haiVar2.c;
                        String strValueOf4 = String.valueOf(yyhVar4.a);
                        String str15 = haiVar2.a;
                        Integer num12 = haiVar2.b;
                        bzhVar = haiVar2.u;
                        if (bzhVar != null) {
                            strB = bzhVar.b();
                            strA = bzhVar.a();
                        } else {
                            strA = null;
                            strB = null;
                        }
                        String str16 = haiVar2.e;
                        String str17 = strB;
                        Integer num13 = haiVar2.f;
                        List list24 = list2;
                        Double d4 = haiVar2.k;
                        Integer num14 = yyhVar4.d;
                        String str18 = yyhVar4.c;
                        Integer num15 = haiVar2.x;
                        String str19 = haiVar2.w;
                        list6 = haiVar2.r;
                        if (list6 == null) {
                            list7 = list21;
                        } else {
                            list7 = list6;
                        }
                        rvb rvbVar4 = new rvb(strValueOf4, str15, num12, str17, strA, str16, num13, d4, num14, str18, num15, true, false, false, str19, list7, 12288);
                        it3 = e4jVar.f.iterator();
                        size2 = 0;
                        while (it3.hasNext()) {
                            size2 += ((a4j) it3.next()).b.size();
                        }
                        arrayList2.add(new b4j(rvbVar4, size2, e4jVar.b));
                        list2 = list24;
                    }
                } else {
                    arrayList2 = list21;
                }
                list3 = list2;
                if (list3 != null) {
                    arrayList3 = new ArrayList();
                    it2 = list3.iterator();
                    while (it2.hasNext()) {
                        vthVar2 = ((e4j) it2.next()).e.v;
                        if (vthVar2 != null) {
                            list5 = vthVar2.a;
                        } else {
                            list5 = null;
                        }
                        if (list5 == null) {
                            list5 = list21;
                        }
                        vl2.x0(arrayList3, list5);
                    }
                } else {
                    arrayList3 = list21;
                }
                if (list != null) {
                    arrayList6 = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        vthVar = ((u3j) it.next()).d.v;
                        if (vthVar != null) {
                            list4 = vthVar.a;
                        } else {
                            list4 = null;
                        }
                        if (list4 == null) {
                            list4 = list21;
                        }
                        vl2.x0(arrayList6, list4);
                    }
                    list21 = arrayList6;
                }
                arrayListF1 = ql2.f1(arrayList3, list21);
                arrayList4 = new ArrayList();
                size = arrayListF1.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayListF1.get(i);
                    i++;
                    if (!xcg.X0((String) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                List listY2 = ql2.y1(ql2.C1(arrayList4));
                arrayList5 = new ArrayList();
                while (r0.hasNext()) {
                    if (vbb.o0((String) obj5)) {
                        arrayList5.add(obj5);
                    }
                }
                List listB2 = ql2.B1(arrayList5);
                Collections.shuffle(listB2);
                return new i3j((List) arrayList2, (List) arrayList, ql2.q1(listB2, 5));
            default:
                hc3 hc3Var2 = (hc3) this.A;
                byte b6 = this.z;
                if (b6 != 0) {
                    if (b6 == 1) {
                        az3VarC2 = this.x;
                        d26.N(obj);
                        objC2 = obj;
                    } else {
                        if (b6 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        List list25 = this.y;
                        d26.N(obj);
                        list10 = list25;
                        objT2 = obj;
                    }
                    list11 = (List) ((pbd) objT2).d;
                    if (list10 == null) {
                        list12 = list21;
                    } else {
                        list12 = list10;
                    }
                    arrayList7 = new ArrayList(rl2.t0(list12, 10));
                    for (p7j p7jVar : list12) {
                        l1i l1iVar3 = p7jVar.f;
                        l1iVar3.getClass();
                        yyh yyhVar5 = l1iVar3.c;
                        String strValueOf5 = String.valueOf(yyhVar5.a);
                        String str20 = l1iVar3.a;
                        Integer num16 = l1iVar3.b;
                        bzhVar4 = l1iVar3.u;
                        if (bzhVar4 != null) {
                            String strB5 = bzhVar4.b();
                            A2 = bzhVar4.a();
                            r18 = strB5;
                        } else {
                            ja3 ja3Var2 = ja3Var;
                            A2 = ja3Var2;
                            r18 = ja3Var2;
                        }
                        String str21 = l1iVar3.e;
                        Integer num17 = l1iVar3.f;
                        Double d5 = l1iVar3.k;
                        Integer num18 = yyhVar5.d;
                        String str22 = yyhVar5.c;
                        List list26 = list11;
                        String str23 = l1iVar3.w;
                        list19 = l1iVar3.r;
                        if (list19 == null) {
                            list20 = list21;
                        } else {
                            list20 = list19;
                        }
                        arrayList7.add(new k3b(new rvb(strValueOf5, str20, num16, r18, A2, str21, num17, d5, num18, str22, null, false, false, false, str23, list20, 13312), p7jVar.c));
                        list11 = list26;
                        ja3Var = null;
                    }
                    list13 = list11;
                    if (list13 == null) {
                        list14 = list21;
                    } else {
                        list14 = list13;
                    }
                    arrayList8 = new ArrayList(rl2.t0(list14, 10));
                    it5 = list14.iterator();
                    while (it5.hasNext()) {
                        b8j b8jVar = (b8j) it5.next();
                        hai haiVar3 = b8jVar.f;
                        haiVar3.getClass();
                        yyh yyhVar6 = haiVar3.c;
                        String strValueOf6 = String.valueOf(yyhVar6.a);
                        String str24 = haiVar3.a;
                        Integer num19 = haiVar3.b;
                        bzhVar3 = haiVar3.u;
                        if (bzhVar3 != null) {
                            strB2 = bzhVar3.b();
                            strA2 = bzhVar3.a();
                        } else {
                            strA2 = null;
                            strB2 = null;
                        }
                        String str25 = haiVar3.e;
                        String str26 = strB2;
                        Integer num20 = haiVar3.f;
                        Double d6 = haiVar3.k;
                        Iterator it10 = it5;
                        Integer num21 = yyhVar6.d;
                        String str27 = yyhVar6.c;
                        Integer num22 = haiVar3.x;
                        String str28 = haiVar3.w;
                        list17 = haiVar3.r;
                        if (list17 == null) {
                            list18 = list21;
                        } else {
                            list18 = list17;
                        }
                        arrayList8.add(new k3b(new rvb(strValueOf6, str24, num19, str26, strA2, str25, num20, d6, num21, str27, num22, true, false, false, str28, list18, 12288), b8jVar.c));
                        it5 = it10;
                    }
                    ArrayList arrayListY = dbb.Y(ql2.f1(arrayList7, arrayList8));
                    if (list10 != null) {
                        arrayList9 = new ArrayList();
                        it7 = list10.iterator();
                        while (it7.hasNext()) {
                            vthVar4 = ((p7j) it7.next()).f.v;
                            if (vthVar4 != null) {
                                list16 = vthVar4.a;
                            } else {
                                list16 = null;
                            }
                            if (list16 == null) {
                                list16 = list21;
                            }
                            vl2.x0(arrayList9, list16);
                        }
                    } else {
                        arrayList9 = list21;
                    }
                    if (list13 != null) {
                        arrayList12 = new ArrayList();
                        it6 = list13.iterator();
                        while (it6.hasNext()) {
                            vthVar3 = ((b8j) it6.next()).f.v;
                            if (vthVar3 != null) {
                                list15 = vthVar3.a;
                            } else {
                                list15 = null;
                            }
                            if (list15 == null) {
                                list15 = list21;
                            }
                            vl2.x0(arrayList12, list15);
                        }
                        list21 = arrayList12;
                    }
                    arrayListF2 = ql2.f1(arrayList9, list21);
                    arrayList10 = new ArrayList();
                    size3 = arrayListF2.size();
                    i2 = 0;
                    while (i2 < size3) {
                        obj4 = arrayListF2.get(i2);
                        i2++;
                        if (!xcg.X0((String) obj4)) {
                            arrayList10.add(obj4);
                        }
                    }
                    List listY3 = ql2.y1(ql2.C1(arrayList10));
                    arrayList11 = new ArrayList();
                    for (Object obj6 : listY3) {
                        if (vbb.o0((String) obj6)) {
                            arrayList11.add(obj6);
                        }
                    }
                    List listB3 = ql2.B1(arrayList11);
                    Collections.shuffle(listB3);
                    return new y7j(arrayListY, ql2.q1(listB3, 5));
                }
                d26.N(obj);
                az3 az3VarC4 = i53.c(hc3Var2, null, new a5i(p5iVar, str, ja3Var, (byte) 4), 3);
                az3VarC2 = i53.c(hc3Var2, null, new a5i(p5iVar, str, ja3Var, b2), 3);
                this.A = null;
                this.x = az3VarC2;
                this.z = (byte) 1;
                objC2 = az3VarC4.C(this);
                if (objC2 == jc3Var) {
                    return jc3Var;
                }
                list10 = (List) ((pbd) objC2).d;
                this.A = null;
                this.x = null;
                this.y = list10;
                this.z = (byte) 2;
                objT2 = az3VarC2.T(this);
                if (objT2 == jc3Var) {
                    return jc3Var;
                }
                list11 = (List) ((pbd) objT2).d;
                if (list10 == null) {
                    list12 = list21;
                } else {
                    list12 = list10;
                }
                arrayList7 = new ArrayList(rl2.t0(list12, 10));
                while (r1.hasNext()) {
                    l1i l1iVar4 = p7jVar.f;
                    l1iVar4.getClass();
                    yyh yyhVar7 = l1iVar4.c;
                    String strValueOf7 = String.valueOf(yyhVar7.a);
                    String str29 = l1iVar4.a;
                    Integer num110 = l1iVar4.b;
                    bzhVar4 = l1iVar4.u;
                    if (bzhVar4 != null) {
                        String strB6 = bzhVar4.b();
                        A2 = bzhVar4.a();
                        r18 = strB6;
                    } else {
                        ja3 ja3Var3 = ja3Var;
                        A2 = ja3Var3;
                        r18 = ja3Var3;
                    }
                    String str210 = l1iVar4.e;
                    Integer num111 = l1iVar4.f;
                    Double d7 = l1iVar4.k;
                    Integer num112 = yyhVar7.d;
                    String str211 = yyhVar7.c;
                    List list27 = list11;
                    String str212 = l1iVar4.w;
                    list19 = l1iVar4.r;
                    if (list19 == null) {
                        list20 = list21;
                    } else {
                        list20 = list19;
                    }
                    arrayList7.add(new k3b(new rvb(strValueOf7, str29, num110, r18, A2, str210, num111, d7, num112, str211, null, false, false, false, str212, list20, 13312), p7jVar.c));
                    list11 = list27;
                    ja3Var = null;
                }
                list13 = list11;
                if (list13 == null) {
                    list14 = list21;
                } else {
                    list14 = list13;
                }
                arrayList8 = new ArrayList(rl2.t0(list14, 10));
                it5 = list14.iterator();
                while (it5.hasNext()) {
                    b8j b8jVar2 = (b8j) it5.next();
                    hai haiVar4 = b8jVar2.f;
                    haiVar4.getClass();
                    yyh yyhVar8 = haiVar4.c;
                    String strValueOf8 = String.valueOf(yyhVar8.a);
                    String str213 = haiVar4.a;
                    Integer num113 = haiVar4.b;
                    bzhVar3 = haiVar4.u;
                    if (bzhVar3 != null) {
                        strB2 = bzhVar3.b();
                        strA2 = bzhVar3.a();
                    } else {
                        strA2 = null;
                        strB2 = null;
                    }
                    String str214 = haiVar4.e;
                    String str215 = strB2;
                    Integer num23 = haiVar4.f;
                    Double d8 = haiVar4.k;
                    Iterator it11 = it5;
                    Integer num24 = yyhVar8.d;
                    String str216 = yyhVar8.c;
                    Integer num25 = haiVar4.x;
                    String str217 = haiVar4.w;
                    list17 = haiVar4.r;
                    if (list17 == null) {
                        list18 = list21;
                    } else {
                        list18 = list17;
                    }
                    arrayList8.add(new k3b(new rvb(strValueOf8, str213, num113, str215, strA2, str214, num23, d8, num24, str216, num25, true, false, false, str217, list18, 12288), b8jVar2.c));
                    it5 = it11;
                }
                ArrayList arrayListY2 = dbb.Y(ql2.f1(arrayList7, arrayList8));
                if (list10 != null) {
                    arrayList9 = new ArrayList();
                    it7 = list10.iterator();
                    while (it7.hasNext()) {
                        vthVar4 = ((p7j) it7.next()).f.v;
                        if (vthVar4 != null) {
                            list16 = vthVar4.a;
                        } else {
                            list16 = null;
                        }
                        if (list16 == null) {
                            list16 = list21;
                        }
                        vl2.x0(arrayList9, list16);
                    }
                } else {
                    arrayList9 = list21;
                }
                if (list13 != null) {
                    arrayList12 = new ArrayList();
                    it6 = list13.iterator();
                    while (it6.hasNext()) {
                        vthVar3 = ((b8j) it6.next()).f.v;
                        if (vthVar3 != null) {
                            list15 = vthVar3.a;
                        } else {
                            list15 = null;
                        }
                        if (list15 == null) {
                            list15 = list21;
                        }
                        vl2.x0(arrayList12, list15);
                    }
                    list21 = arrayList12;
                }
                arrayListF2 = ql2.f1(arrayList9, list21);
                arrayList10 = new ArrayList();
                size3 = arrayListF2.size();
                i2 = 0;
                while (i2 < size3) {
                    obj4 = arrayListF2.get(i2);
                    i2++;
                    if (!xcg.X0((String) obj4)) {
                        arrayList10.add(obj4);
                    }
                }
                List listY4 = ql2.y1(ql2.C1(arrayList10));
                arrayList11 = new ArrayList();
                while (r1.hasNext()) {
                    if (vbb.o0((String) obj6)) {
                        arrayList11.add(obj6);
                    }
                }
                List listB4 = ql2.B1(arrayList11);
                Collections.shuffle(listB4);
                return new y7j(arrayListY2, ql2.q1(listB4, 5));
        }
    }
}
