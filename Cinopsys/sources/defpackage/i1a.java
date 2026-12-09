package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i1a extends f78 {
    public static final i1a c = new i1a((byte) 3);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.f78
    public final Object A(l7k l7kVar, int i, ja3 ja3Var) {
        h1a h1aVar;
        Context context;
        if (ja3Var instanceof h1a) {
            h1aVar = (h1a) ja3Var;
            int i2 = h1aVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h1aVar.y = i2 - Integer.MIN_VALUE;
            } else {
                h1aVar = new h1a(this, (la3) ja3Var);
            }
        } else {
            h1aVar = new h1a(this, (la3) ja3Var);
        }
        Object obj = h1aVar.w;
        int i3 = h1aVar.y;
        if (i3 == 0) {
            d26.N(obj);
            Context context2 = l7kVar.a;
            h1aVar.v = context2;
            h1aVar.y = 1;
            Enum enumT = q6e.t(l7kVar, i, h1aVar);
            jc3 jc3Var = jc3.q;
            if (enumT == jc3Var) {
                return jc3Var;
            }
            context = context2;
            obj = enumT;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = h1aVar.v;
            d26.N(obj);
        }
        String string = context.getString(obj == uv1.v ? R.string.widget_calendar_recent : R.string.widget_movies_calendar_label);
        string.getClass();
        return string;
    }

    @Override // defpackage.f78
    public final String w(l7k l7kVar) {
        l7kVar.getClass();
        String string = l7kVar.a.getString(R.string.widget_empty_movies_calendar);
        string.getClass();
        return string;
    }

    @Override // defpackage.f78
    public final String y() {
        return "cinopsys://progress/movies/calendar";
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0147  */
    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
    /* JADX WARN: Code duplicated, block: B:47:0x0159  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0189  */
    /* JADX WARN: Code duplicated, block: B:57:0x019d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fc A[Catch: Exception -> 0x023b, TryCatch #0 {Exception -> 0x023b, blocks: (B:65:0x01d1, B:67:0x01fc, B:70:0x020c, B:73:0x021d, B:75:0x022b), top: B:88:0x01d1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0209  */
    /* JADX WARN: Code duplicated, block: B:70:0x020c A[Catch: Exception -> 0x023b, TryCatch #0 {Exception -> 0x023b, blocks: (B:65:0x01d1, B:67:0x01fc, B:70:0x020c, B:73:0x021d, B:75:0x022b), top: B:88:0x01d1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0219  */
    /* JADX WARN: Code duplicated, block: B:73:0x021d A[Catch: Exception -> 0x023b, TryCatch #0 {Exception -> 0x023b, blocks: (B:65:0x01d1, B:67:0x01fc, B:70:0x020c, B:73:0x021d, B:75:0x022b), top: B:88:0x01d1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x022b A[Catch: Exception -> 0x023b, TRY_LEAVE, TryCatch #0 {Exception -> 0x023b, blocks: (B:65:0x01d1, B:67:0x01fc, B:70:0x020c, B:73:0x021d, B:75:0x022b), top: B:88:0x01d1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0241  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v4, types: [ja3, java.lang.String, mv9] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // defpackage.f78
    public final Object z(l7k l7kVar, int i, ja3 ja3Var) {
        g1a g1aVar;
        mv9 mv9Var;
        String strM;
        String str;
        jc3 jc3Var;
        Object objM0;
        l7k l7kVar2;
        int i2;
        String str2;
        l7k l7kVar3;
        List list;
        ArrayList arrayList;
        Object objQ;
        l7k l7kVar4;
        ArrayList arrayList2;
        String str3;
        ?? k3bVar;
        List list2;
        ArrayList arrayList3;
        int size;
        String str4;
        int i3;
        int i4;
        ?? r12;
        Object obj;
        int i5;
        String strH;
        ?? r16;
        String str5;
        ea8 ea8VarB;
        int epochDay;
        String string;
        l7k l7kVar5 = l7kVar;
        int i6 = i;
        if (ja3Var instanceof g1a) {
            g1aVar = (g1a) ja3Var;
            int i7 = g1aVar.D;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                g1aVar.D = i7 - Integer.MIN_VALUE;
            } else {
                g1aVar = new g1a(this, (la3) ja3Var);
            }
        } else {
            g1aVar = new g1a(this, (la3) ja3Var);
        }
        Object objM1 = g1aVar.B;
        int i8 = g1aVar.D;
        int i9 = 6;
        byte b = 2;
        int i10 = 0;
        int i11 = 1;
        ?? r13 = 0;
        ?? r14 = 0;
        Object obj2 = null;
        jc3 jc3Var2 = jc3.q;
        if (i8 == 0) {
            d26.N(objM1);
            mv9Var = (mv9) l7kVar5.g.j.b();
            gu3 gu3Var = gu3.a;
            strM = gu3.M();
            String strA = ((nd3) l7kVar5.g.a.y.getValue()).a();
            g1aVar.v = l7kVar5;
            g1aVar.w = mv9Var;
            g1aVar.x = strM;
            g1aVar.y = strA;
            g1aVar.A = i6;
            g1aVar.D = 1;
            Enum enumT = q6e.t(l7kVar5, i6, g1aVar);
            if (enumT != jc3Var2) {
                str = strA;
                objM1 = enumT;
            }
            return jc3Var2;
        }
        if (i8 == 1) {
            int i12 = g1aVar.A;
            String str6 = g1aVar.y;
            strM = g1aVar.x;
            mv9Var = g1aVar.w;
            l7k l7kVar6 = g1aVar.v;
            d26.N(objM1);
            i6 = i12;
            l7kVar5 = l7kVar6;
            str = str6;
        } else if (i8 == 2) {
            i2 = g1aVar.A;
            str2 = g1aVar.x;
            l7k l7kVar7 = g1aVar.v;
            d26.N(objM1);
            l7kVar2 = l7kVar7;
            objM0 = objM1;
            jc3Var = jc3Var2;
            list = (List) objM0;
            r13 = obj2;
            List<s0a> listQ1 = ql2.q1(list, 15);
            arrayList = new ArrayList();
            for (s0a s0aVar : listQ1) {
                str3 = s0aVar.w;
                if (str3 == null) {
                    str3 = s0aVar.v;
                }
                if (str3 != null) {
                    k3bVar = new k3b(s0aVar, str3);
                } else {
                    k3bVar = r13;
                }
                if (k3bVar != 0) {
                    arrayList.add(k3bVar);
                }
            }
            ht4 ht4Var = new ht4(l7kVar2, r13, b);
            g1aVar.v = l7kVar2;
            g1aVar.w = r13;
            g1aVar.x = str2;
            g1aVar.y = r13;
            g1aVar.z = arrayList;
            g1aVar.A = i2;
            g1aVar.D = 4;
            ef8 ef8Var = xf2.a;
            objQ = bv3.q(g1aVar, new c0((byte) 21, r13, arrayList, ht4Var));
            if (objQ == jc3Var) {
                return jc3Var;
            }
            objM1 = objQ;
            l7kVar4 = l7kVar2;
            arrayList2 = arrayList;
            r14 = r13;
        } else if (i8 == 3) {
            i2 = g1aVar.A;
            str2 = g1aVar.x;
            l7kVar3 = g1aVar.v;
            d26.N(objM1);
            l7kVar2 = l7kVar3;
            list = (List) objM1;
            jc3Var = jc3Var2;
            List<s0a> listQ2 = ql2.q1(list, 15);
            arrayList = new ArrayList();
            while (r4.hasNext()) {
                str3 = s0aVar.w;
                if (str3 == null && (str3 = s0aVar.l) == null) {
                    str3 = s0aVar.v;
                }
                if (str3 != null) {
                    k3bVar = new k3b(s0aVar, str3);
                } else {
                    k3bVar = r13;
                }
                if (k3bVar != 0) {
                    arrayList.add(k3bVar);
                }
            }
            ht4 ht4Var2 = new ht4(l7kVar2, r13, b);
            g1aVar.v = l7kVar2;
            g1aVar.w = r13;
            g1aVar.x = str2;
            g1aVar.y = r13;
            g1aVar.z = arrayList;
            g1aVar.A = i2;
            g1aVar.D = 4;
            ef8 ef8Var2 = xf2.a;
            objQ = bv3.q(g1aVar, new c0((byte) 21, r13, arrayList, ht4Var2));
            if (objQ == jc3Var) {
                return jc3Var;
            }
            objM1 = objQ;
            l7kVar4 = l7kVar2;
            arrayList2 = arrayList;
            r14 = r13;
        } else {
            if (i8 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList2 = g1aVar.z;
            str2 = g1aVar.x;
            l7kVar4 = g1aVar.v;
            d26.N(objM1);
        }
        list2 = (List) objM1;
        arrayList3 = new ArrayList();
        size = arrayList2.size();
        str4 = "";
        i3 = 0;
        i4 = 0;
        r12 = r14;
        while (i4 < size) {
            obj = arrayList2.get(i4);
            i4++;
            i5 = i3 + 1;
            if (i3 < 0) {
                ?? r17 = r12;
                bn1.b0();
                throw r17;
            }
            strH = (String) ((k3b) obj).t;
            c.getClass();
            try {
                ca8 ca8Var = ea8.Companion;
                ea8VarB = ca8.b(ca8Var, strH);
                r16 = r12;
                try {
                    str5 = str4;
                    epochDay = (int) (ea8VarB.q.toEpochDay() - ca8.b(ca8Var, str2).q.toEpochDay());
                    if (epochDay < -7) {
                        try {
                            gu3 gu3Var2 = gu3.a;
                            strH = gu3.i(gk7.x(ea8VarB.c()), false) + " " + ea8VarB.q.getYear();
                        } catch (Exception unused) {
                        }
                    } else {
                        if (epochDay < 0) {
                            string = l7kVar4.a.getString(R.string.widget_last_week);
                            string.getClass();
                        } else if (epochDay <= 6) {
                            string = l7kVar4.a.getString(R.string.widget_this_week);
                            string.getClass();
                        } else if (epochDay <= 13) {
                            string = l7kVar4.a.getString(R.string.widget_next_week);
                            string.getClass();
                        } else {
                            gu3 gu3Var3 = gu3.a;
                            strH = gu3.h(ea8VarB, gu3.H());
                        }
                        strH = string;
                    }
                } catch (Exception unused2) {
                    str5 = str4;
                }
            } catch (Exception unused3) {
                r16 = r12;
            }
            if (!e77.i(strH, str5)) {
                arrayList3.add(new a8k(strH));
                str5 = strH;
            }
            arrayList3.add(list2.get(i3));
            str4 = str5;
            i3 = i5;
            r12 = r16;
        }
        return arrayList3;
        mv9 mv9Var2 = mv9Var;
        String str7 = strM;
        int iOrdinal = ((uv1) objM1).ordinal();
        if (iOrdinal == 0) {
            jc3Var = jc3Var2;
            g1aVar.v = l7kVar5;
            g1aVar.w = null;
            g1aVar.x = str7;
            g1aVar.y = null;
            g1aVar.A = i6;
            g1aVar.D = 2;
            tgd tgdVar = mv9Var2.a;
            ev9 ev9Var = new ev9(str, str7, mv9Var2, r13, (byte) 0);
            obj2 = null;
            objM0 = leg.M0(g1aVar, ev9Var, tgdVar, true, false);
            if (objM0 == jc3Var) {
                return jc3Var;
            }
            l7kVar2 = l7kVar5;
            i2 = i6;
            str2 = str7;
            list = (List) objM0;
            r13 = obj2;
            List<s0a> listQ3 = ql2.q1(list, 15);
            arrayList = new ArrayList();
            while (r4.hasNext()) {
                str3 = s0aVar.w;
                if (str3 == null) {
                    str3 = s0aVar.v;
                }
                if (str3 != null) {
                    k3bVar = new k3b(s0aVar, str3);
                } else {
                    k3bVar = r13;
                }
                if (k3bVar != 0) {
                    arrayList.add(k3bVar);
                }
            }
            ht4 ht4Var3 = new ht4(l7kVar2, r13, b);
            g1aVar.v = l7kVar2;
            g1aVar.w = r13;
            g1aVar.x = str2;
            g1aVar.y = r13;
            g1aVar.z = arrayList;
            g1aVar.A = i2;
            g1aVar.D = 4;
            ef8 ef8Var3 = xf2.a;
            objQ = bv3.q(g1aVar, new c0((byte) 21, r13, arrayList, ht4Var3));
            if (objQ == jc3Var) {
                return jc3Var;
            }
            objM1 = objQ;
            l7kVar4 = l7kVar2;
            arrayList2 = arrayList;
            r14 = r13;
            list2 = (List) objM1;
            arrayList3 = new ArrayList();
            size = arrayList2.size();
            str4 = "";
            i3 = 0;
            i4 = 0;
            r12 = r14;
            while (i4 < size) {
                obj = arrayList2.get(i4);
                i4++;
                i5 = i3 + 1;
                if (i3 < 0) {
                    ?? r18 = r12;
                    bn1.b0();
                    throw r18;
                }
                strH = (String) ((k3b) obj).t;
                c.getClass();
                ca8 ca8Var2 = ea8.Companion;
                ea8VarB = ca8.b(ca8Var2, strH);
                r16 = r12;
                str5 = str4;
                epochDay = (int) (ea8VarB.q.toEpochDay() - ca8.b(ca8Var2, str2).q.toEpochDay());
                if (epochDay < -7) {
                    gu3 gu3Var4 = gu3.a;
                    strH = gu3.i(gk7.x(ea8VarB.c()), false) + " " + ea8VarB.q.getYear();
                } else {
                    if (epochDay < 0) {
                        string = l7kVar4.a.getString(R.string.widget_last_week);
                        string.getClass();
                    } else if (epochDay <= 6) {
                        string = l7kVar4.a.getString(R.string.widget_this_week);
                        string.getClass();
                    } else if (epochDay <= 13) {
                        string = l7kVar4.a.getString(R.string.widget_next_week);
                        string.getClass();
                    } else {
                        gu3 gu3Var5 = gu3.a;
                        strH = gu3.h(ea8VarB, gu3.H());
                    }
                    strH = string;
                }
                if (!e77.i(strH, str5)) {
                    arrayList3.add(new a8k(strH));
                    str5 = strH;
                }
                arrayList3.add(list2.get(i3));
                str4 = str5;
                i3 = i5;
                r12 = r16;
            }
            return arrayList3;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return null;
        }
        gu3 gu3Var6 = gu3.a;
        String string2 = tl8.A(gu3.N(), new zq3(i11, i10, i10, i9)).toString();
        g1aVar.v = l7kVar5;
        g1aVar.w = null;
        g1aVar.x = str7;
        g1aVar.y = null;
        g1aVar.A = i6;
        g1aVar.D = 3;
        objM1 = leg.M0(g1aVar, new bv9(str, str7, string2, mv9Var2, null, (byte) 0), mv9Var2.a, true, false);
        if (objM1 != jc3Var2) {
            l7kVar3 = l7kVar5;
            i2 = i6;
            str2 = str7;
            l7kVar2 = l7kVar3;
            list = (List) objM1;
            jc3Var = jc3Var2;
            List<s0a> listQ4 = ql2.q1(list, 15);
            arrayList = new ArrayList();
            while (r4.hasNext()) {
                str3 = s0aVar.w;
                if (str3 == null) {
                    str3 = s0aVar.v;
                }
                if (str3 != null) {
                    k3bVar = new k3b(s0aVar, str3);
                } else {
                    k3bVar = r13;
                }
                if (k3bVar != 0) {
                    arrayList.add(k3bVar);
                }
            }
            ht4 ht4Var4 = new ht4(l7kVar2, r13, b);
            g1aVar.v = l7kVar2;
            g1aVar.w = r13;
            g1aVar.x = str2;
            g1aVar.y = r13;
            g1aVar.z = arrayList;
            g1aVar.A = i2;
            g1aVar.D = 4;
            ef8 ef8Var4 = xf2.a;
            objQ = bv3.q(g1aVar, new c0((byte) 21, r13, arrayList, ht4Var4));
            if (objQ == jc3Var) {
                return jc3Var;
            }
            objM1 = objQ;
            l7kVar4 = l7kVar2;
            arrayList2 = arrayList;
            r14 = r13;
            list2 = (List) objM1;
            arrayList3 = new ArrayList();
            size = arrayList2.size();
            str4 = "";
            i3 = 0;
            i4 = 0;
            r12 = r14;
            while (i4 < size) {
                obj = arrayList2.get(i4);
                i4++;
                i5 = i3 + 1;
                if (i3 < 0) {
                    ?? r19 = r12;
                    bn1.b0();
                    throw r19;
                }
                strH = (String) ((k3b) obj).t;
                c.getClass();
                ca8 ca8Var3 = ea8.Companion;
                ea8VarB = ca8.b(ca8Var3, strH);
                r16 = r12;
                str5 = str4;
                epochDay = (int) (ea8VarB.q.toEpochDay() - ca8.b(ca8Var3, str2).q.toEpochDay());
                if (epochDay < -7) {
                    gu3 gu3Var7 = gu3.a;
                    strH = gu3.i(gk7.x(ea8VarB.c()), false) + " " + ea8VarB.q.getYear();
                } else {
                    if (epochDay < 0) {
                        string = l7kVar4.a.getString(R.string.widget_last_week);
                        string.getClass();
                    } else if (epochDay <= 6) {
                        string = l7kVar4.a.getString(R.string.widget_this_week);
                        string.getClass();
                    } else if (epochDay <= 13) {
                        string = l7kVar4.a.getString(R.string.widget_next_week);
                        string.getClass();
                    } else {
                        gu3 gu3Var8 = gu3.a;
                        strH = gu3.h(ea8VarB, gu3.H());
                    }
                    strH = string;
                }
                if (!e77.i(strH, str5)) {
                    arrayList3.add(new a8k(strH));
                    str5 = strH;
                }
                arrayList3.add(list2.get(i3));
                str4 = str5;
                i3 = i5;
                r12 = r16;
            }
            return arrayList3;
        }
        return jc3Var2;
    }
}
