package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class d49 implements u4d {
    public final /* synthetic */ byte a = 0;
    public final ef8 b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d49(ao8 ao8Var) {
        ao8Var.getClass();
        this.c = ao8Var;
        this.b = new ef8("MdblistListDetailSrc");
        this.d = new rji(8, 300000L);
        this.e = ze0.f1(new String[]{"rank", "title", "percentage", "released", "added"});
    }

    public static String f(String str) {
        String string = xcg.y1(xcg.s1('/', str, str)).toString();
        if (!edg.E0(string, "official:", false)) {
            string = null;
        }
        if (string != null) {
            String strF1 = xcg.f1(string, "official:");
            if (!xcg.X0(strF1)) {
                return strF1;
            }
        }
        return null;
    }

    public static pz7 h(f8f f8fVar) {
        rbf rbfVar;
        Long l;
        dcf dcfVar;
        wh9 wh9VarJ = q6e.J(f8fVar);
        if (wh9VarJ == null || (rbfVar = f8fVar.e) == null || (l = rbfVar.a) == null) {
            return null;
        }
        String strValueOf = String.valueOf(l.longValue());
        boolean zI = e77.i(f8fVar.c, "anime");
        String str = f8fVar.a;
        if (str == null) {
            str = "";
        }
        String strA = wl6.a(str);
        Integer num = f8fVar.b;
        String strL = q6e.L(f8fVar);
        ubf ubfVar = f8fVar.h;
        Double d = (ubfVar == null || (dcfVar = ubfVar.a) == null) ? null : dcfVar.a;
        String str2 = f8fVar.i;
        Long l2 = f8fVar.f;
        String str3 = rbfVar.c;
        String str4 = rbfVar.d;
        Integer numG0 = str4 != null ? edg.G0(10, str4) : null;
        String str5 = rbfVar.b;
        String str6 = rbfVar.e;
        return new pz7(strValueOf, wh9VarJ, zI, strA, num, strL, null, null, d, str2, l2, null, null, null, str3, numG0, str5, str6 != null ? edg.G0(10, str6) : null, null, null, null, null, null, 8140864);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    public static e28 i(nu8 nu8Var) {
        String str;
        String strValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        int iIntValue;
        boolean zN = nu8Var.n();
        String str6 = nu8Var.c;
        if (!zN || str6 == null || xcg.X0(str6)) {
            Long l = nu8Var.a;
            if (l != null) {
                strValueOf = String.valueOf(l.longValue());
            } else {
                str = null;
            }
            String str7 = nu8Var.c;
            str2 = nu8Var.b;
            if (str2 == null) {
                str2 = "";
            }
            String str8 = str2;
            str3 = nu8Var.d;
            if (str3 != null || xcg.X0(str3)) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (e77.i(nu8Var.h, Boolean.FALSE)) {
                str5 = "public";
            } else {
                str5 = "private";
            }
            String str9 = str5;
            String strL = nu8Var.l();
            num = nu8Var.e;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            String str10 = nu8Var.k;
            String str11 = nu8Var.l;
            String str12 = nu8Var.n;
            Integer num2 = nu8Var.f;
            return new e28(null, str, str7, str8, str4, str9, strL, iIntValue, false, false, str10, str11, false, null, null, str12, num2 != null ? num2.intValue() : 0, 0, false, false, null, null, nu8Var.m(), false, 62403072);
        }
        strValueOf = "official:".concat(str6);
        str = strValueOf;
        String str13 = nu8Var.c;
        str2 = nu8Var.b;
        if (str2 == null) {
            str2 = "";
        }
        String str14 = str2;
        str3 = nu8Var.d;
        if (str3 != null) {
            str4 = null;
        } else {
            str4 = null;
        }
        if (e77.i(nu8Var.h, Boolean.FALSE)) {
            str5 = "public";
        } else {
            str5 = "private";
        }
        String str15 = str5;
        String strL2 = nu8Var.l();
        num = nu8Var.e;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String str16 = nu8Var.k;
        String str17 = nu8Var.l;
        String str18 = nu8Var.n;
        Integer num3 = nu8Var.f;
        return new e28(null, str, str13, str14, str4, str15, strL2, iIntValue, false, false, str16, str17, false, null, null, str18, num3 != null ? num3.intValue() : 0, 0, false, false, null, null, nu8Var.m(), false, 62403072);
    }

    @Override // defpackage.u4d
    public final Set a() {
        switch (this.a) {
            case 0:
                return (Set) this.e;
            default:
                return tp4.q;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0232  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fa A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, LOOP:4: B:132:0x02f4->B:134:0x02fa, LOOP_END, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0318 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0336 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0345 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0354  */
    /* JADX WARN: Code duplicated, block: B:149:0x0357  */
    /* JADX WARN: Code duplicated, block: B:150:0x0359 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x035e A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0372  */
    /* JADX WARN: Code duplicated, block: B:161:0x037f A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0382 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0396  */
    /* JADX WARN: Code duplicated, block: B:166:0x0399 A[Catch: Exception -> 0x03b3, CancellationException -> 0x03d7, TryCatch #4 {CancellationException -> 0x03d7, blocks: (B:107:0x024b, B:131:0x02da, B:132:0x02f4, B:134:0x02fa, B:135:0x030c, B:137:0x0318, B:139:0x0328, B:140:0x032c, B:142:0x0336, B:143:0x033f, B:145:0x0345, B:153:0x0364, B:150:0x0359, B:151:0x035e, B:156:0x036b, B:159:0x0373, B:161:0x037f, B:163:0x0390, B:167:0x03a3, B:166:0x0399, B:162:0x0382, B:120:0x029a, B:125:0x02a7, B:127:0x02b8, B:124:0x02a3), top: B:186:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r27v0, types: [d49, java.lang.Object] */
    @Override // defpackage.u4d
    public final Object b(String str, int i, String str2, String str3, String str4, la3 la3Var) {
        b49 b49Var;
        Long l;
        String strValueOf;
        Long l2;
        Long l3;
        String str5;
        String str6;
        int i2;
        Long l4;
        int i3;
        List list;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i4;
        Set setD1;
        List listG;
        int size2;
        int i5;
        List listSubList;
        int i6;
        ArrayList arrayList3;
        int iOrdinal;
        ?? Contains;
        Object obj;
        slf slfVar;
        long j;
        long j2;
        String str7;
        int i7;
        pbd pbdVar;
        int i8;
        Integer num;
        Integer num2;
        List list2;
        boolean zContains;
        String str8 = str2;
        byte b = this.a;
        jc3 jc3Var = jc3.q;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                if (la3Var instanceof b49) {
                    b49Var = (b49) la3Var;
                    int i9 = b49Var.C;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        b49Var.C = i9 - Integer.MIN_VALUE;
                    } else {
                        b49Var = new b49(this, la3Var);
                    }
                } else {
                    b49Var = new b49(this, la3Var);
                }
                b49 b49Var2 = b49Var;
                Object obj2 = b49Var2.A;
                int i10 = b49Var2.C;
                try {
                    if (i10 == 0) {
                        d26.N(obj2);
                        String strF = f(str);
                        ja3 ja3Var = null;
                        if (strF == null) {
                            Long lJ0 = edg.J0(xcg.y1(xcg.s1('/', str, str)).toString());
                            if (lJ0 == null) {
                                return new acd(new IllegalArgumentException("Not an MDBList list id: ".concat(str)));
                            }
                            l = new Long(lJ0.longValue());
                        } else {
                            l = null;
                        }
                        if (strF != null) {
                            try {
                                strValueOf = "official:".concat(strF);
                            } catch (Exception e) {
                                e = e;
                                l3 = l;
                            }
                            break;
                        } else {
                            try {
                                strValueOf = String.valueOf(l);
                            } catch (Exception e2) {
                                e = e2;
                                l2 = l;
                                l3 = l2;
                                leg.g0(ef8Var.a, "Error fetching list " + l3 + " items", e);
                                return new acd(e);
                            }
                        }
                        String str9 = strValueOf;
                        rji rjiVar = (rji) this.d;
                        l2 = l;
                        try {
                            hr hrVar = new hr(this, l2, strF, ja3Var, (byte) 5);
                            b49Var2.v = str8;
                            str5 = str3;
                            b49Var2.w = str5;
                            str6 = str4;
                            b49Var2.x = str6;
                            b49Var2.y = l2;
                            b49Var2.z = i;
                            b49Var2.C = 1;
                            i2 = 0;
                            Object objB = rjiVar.b(str9, false, hrVar, b49Var2);
                            if (objB == jc3Var) {
                                return jc3Var;
                            }
                            l4 = l2;
                            obj2 = objB;
                            i3 = i;
                            list = (List) obj2;
                            List listM1 = xcg.m1(str8, new String[]{","}, 6);
                            arrayList = new ArrayList(rl2.t0(listM1, 10));
                            it = listM1.iterator();
                            while (it.hasNext()) {
                                arrayList.add(xcg.y1((String) it.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            size = arrayList.size();
                            i4 = i2;
                            while (i4 < size) {
                                obj = arrayList.get(i4);
                                i4++;
                                if (((String) obj).length() > 0) {
                                    arrayList2.add(obj);
                                }
                            }
                            setD1 = ql2.D1(arrayList2);
                            if (!setD1.isEmpty()) {
                                arrayList3 = new ArrayList();
                                for (Object obj3 : list) {
                                    iOrdinal = ((pz7) obj3).b.ordinal();
                                    if (iOrdinal != 0) {
                                        Contains = setD1.contains("movie");
                                    } else if (iOrdinal != 1) {
                                        Contains = i2;
                                    } else {
                                        Contains = setD1.contains("show");
                                    }
                                    if (Contains != 0) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                list = arrayList3;
                            }
                            listG = g(str5, str6, list);
                            size2 = 1;
                            if (i3 < 1) {
                                i3 = 1;
                            }
                            i5 = (i3 - 1) * 100;
                            if (i5 >= listG.size()) {
                                listSubList = mp4.q;
                            } else {
                                listSubList = listG.subList(i5, Math.min(i5 + 100, listG.size()));
                            }
                            if (listG.isEmpty()) {
                                i6 = 100;
                            } else {
                                i6 = 100;
                                size2 = (listG.size() + 99) / 100;
                            }
                            return new m48(listSubList, new b3b(i3, i6, size2, listG.size()));
                        } catch (Exception e3) {
                            e = e3;
                            l3 = l2;
                        }
                    } else {
                        if (i10 != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i3 = b49Var2.z;
                        l3 = b49Var2.y;
                        str6 = b49Var2.x;
                        String str10 = b49Var2.w;
                        str8 = b49Var2.v;
                        try {
                            d26.N(obj2);
                            l4 = l3;
                            str5 = str10;
                            i2 = 0;
                            try {
                                list = (List) obj2;
                                List listM2 = xcg.m1(str8, new String[]{","}, 6);
                                arrayList = new ArrayList(rl2.t0(listM2, 10));
                                it = listM2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(xcg.y1((String) it.next()).toString());
                                }
                                arrayList2 = new ArrayList();
                                size = arrayList.size();
                                i4 = i2;
                                while (i4 < size) {
                                    obj = arrayList.get(i4);
                                    i4++;
                                    if (((String) obj).length() > 0) {
                                        arrayList2.add(obj);
                                    }
                                }
                                setD1 = ql2.D1(arrayList2);
                                if (!setD1.isEmpty()) {
                                    arrayList3 = new ArrayList();
                                    while (r2.hasNext()) {
                                        iOrdinal = ((pz7) obj3).b.ordinal();
                                        if (iOrdinal != 0) {
                                            Contains = setD1.contains("movie");
                                        } else if (iOrdinal != 1) {
                                            Contains = i2;
                                        } else {
                                            Contains = setD1.contains("show");
                                        }
                                        if (Contains != 0) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    list = arrayList3;
                                }
                                listG = g(str5, str6, list);
                                size2 = 1;
                                if (i3 < 1) {
                                    i3 = 1;
                                }
                                i5 = (i3 - 1) * 100;
                                if (i5 >= listG.size()) {
                                    listSubList = mp4.q;
                                } else {
                                    listSubList = listG.subList(i5, Math.min(i5 + 100, listG.size()));
                                }
                                if (listG.isEmpty()) {
                                    i6 = 100;
                                } else {
                                    i6 = 100;
                                    size2 = (listG.size() + 99) / 100;
                                }
                                return new m48(listSubList, new b3b(i3, i6, size2, listG.size()));
                            } catch (Exception e4) {
                                e = e4;
                                l3 = l4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    }
                    leg.g0(ef8Var.a, "Error fetching list " + l3 + " items", e);
                    return new acd(e);
                } catch (CancellationException e6) {
                    throw e6;
                }
            default:
                if (la3Var instanceof slf) {
                    slfVar = (slf) la3Var;
                    int i11 = slfVar.A;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        slfVar.A = i11 - Integer.MIN_VALUE;
                    } else {
                        slfVar = new slf(this, la3Var);
                    }
                } else {
                    slfVar = new slf(this, la3Var);
                }
                Object objB2 = slfVar.y;
                int i12 = slfVar.A;
                try {
                    if (i12 != 0) {
                        if (i12 != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i7 = slfVar.w;
                        j2 = slfVar.x;
                        str7 = slfVar.v;
                        try {
                            d26.N(objB2);
                            pbdVar = (pbd) objB2;
                            Object obj4 = pbdVar.d;
                            i8 = pbdVar.a;
                            c8f c8fVar = (c8f) obj4;
                            if (pbdVar.a() || c8fVar == null) {
                                ef8Var.b("Failed to fetch Simkl list " + j2 + " page " + i7 + ": " + i8);
                                return new acd(new Exception(q7b.W(i8)));
                            }
                            wcf wcfVar = c8fVar.b;
                            if (c8fVar.c()) {
                                return new acd(new Exception("Simkl lists need a PRO or VIP account."));
                            }
                            List list3 = c8fVar.c;
                            if (list3 == null) {
                                return new acd(new Exception(q7b.W(i8)));
                            }
                            List listM3 = xcg.m1(str7, new String[]{","}, 6);
                            ArrayList arrayList4 = new ArrayList(rl2.t0(listM3, 10));
                            Iterator it2 = listM3.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(xcg.y1((String) it2.next()).toString());
                            }
                            ArrayList arrayList5 = new ArrayList();
                            int size3 = arrayList4.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                Object obj5 = arrayList4.get(i13);
                                i13++;
                                if (((String) obj5).length() > 0) {
                                    arrayList5.add(obj5);
                                }
                            }
                            Set setD2 = ql2.D1(arrayList5);
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                pz7 pz7VarH = h((f8f) it3.next());
                                if (pz7VarH != null) {
                                    arrayList6.add(pz7VarH);
                                }
                            }
                            ArrayList arrayList7 = new ArrayList();
                            int size4 = arrayList6.size();
                            int i14 = 0;
                            while (i14 < size4) {
                                Object obj6 = arrayList6.get(i14);
                                i14++;
                                pz7 pz7Var = (pz7) obj6;
                                if (setD2.isEmpty()) {
                                    list2 = list3;
                                } else {
                                    int iOrdinal2 = pz7Var.b.ordinal();
                                    if (iOrdinal2 != 0) {
                                        list2 = list3;
                                        zContains = iOrdinal2 != 1 ? false : setD2.contains("show");
                                    } else {
                                        list2 = list3;
                                        zContains = setD2.contains("movie");
                                    }
                                    if (zContains) {
                                    }
                                    list3 = list2;
                                }
                                arrayList7.add(obj6);
                                list3 = list2;
                            }
                            return new m48(arrayList7, new b3b(i7, 100, list3.isEmpty() ? i7 : Math.min((wcfVar == null || (num = wcfVar.a) == null) ? i7 : num.intValue(), 100), (wcfVar == null || (num2 = wcfVar.b) == null) ? arrayList7.size() : num2.intValue()));
                        } catch (Exception e7) {
                            e = e7;
                            leg.g0(ef8Var.a, bjb.k(j2, "Error fetching Simkl list ", " items"), e);
                            return new acd(e);
                        }
                    }
                    d26.N(objB2);
                    Long lJ1 = edg.J0(xcg.y1(xcg.s1('/', str, str)).toString());
                    if (lJ1 == null) {
                        return new acd(new IllegalArgumentException("Not a Simkl list id: ".concat(str)));
                    }
                    long jLongValue = lJ1.longValue();
                    int iU = zsk.u(i, 1, 100);
                    try {
                        eff effVar = (eff) this.c;
                        slfVar.v = str8;
                        slfVar.x = jLongValue;
                        slfVar.w = iU;
                        slfVar.A = 1;
                        j = jLongValue;
                        try {
                            objB2 = effVar.b(j, iU, 100, slfVar);
                            if (objB2 == jc3Var) {
                                return jc3Var;
                            }
                            str7 = str8;
                            j2 = j;
                            i7 = iU;
                            pbdVar = (pbd) objB2;
                            Object obj7 = pbdVar.d;
                            i8 = pbdVar.a;
                            c8f c8fVar2 = (c8f) obj7;
                            if (pbdVar.a()) {
                            }
                            ef8Var.b("Failed to fetch Simkl list " + j2 + " page " + i7 + ": " + i8);
                            return new acd(new Exception(q7b.W(i8)));
                        } catch (Exception e8) {
                            e = e8;
                            j2 = j;
                            leg.g0(ef8Var.a, bjb.k(j2, "Error fetching Simkl list ", " items"), e);
                            return new acd(e);
                        }
                    } catch (Exception e9) {
                        e = e9;
                        j = jLongValue;
                    }
                } catch (CancellationException e10) {
                    throw e10;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u4d
    public final Object d(String str, la3 la3Var) {
        a49 a49Var;
        Long l;
        pbd pbdVar;
        List list;
        nu8 nu8Var;
        rlf rlfVar;
        String string;
        uoe uoeVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = str;
        byte b = this.a;
        Object acdVar = jc3.q;
        Long l2 = null;
        switch (b) {
            case 0:
                if (la3Var instanceof a49) {
                    a49Var = (a49) la3Var;
                    int i = a49Var.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        a49Var.y = i - Integer.MIN_VALUE;
                    } else {
                        a49Var = new a49(this, la3Var);
                    }
                } else {
                    a49Var = new a49(this, la3Var);
                }
                Object objB = a49Var.w;
                int i2 = a49Var.y;
                ef8 ef8Var = this.b;
                try {
                    try {
                        if (i2 == 0) {
                            d26.N(objB);
                            String strF = f(str6);
                            if (strF == null) {
                                Long lJ0 = edg.J0(xcg.y1(xcg.s1('/', str6, str6)).toString());
                                if (lJ0 == null) {
                                    return new acd(new IllegalArgumentException("Not an MDBList list id: ".concat(str6)));
                                }
                                l2 = new Long(lJ0.longValue());
                            }
                            try {
                                ao8 ao8Var = (ao8) this.c;
                                if (strF != null) {
                                    a49Var.v = l2;
                                    a49Var.y = 1;
                                    objB = ao8Var.c(strF, a49Var);
                                    if (objB != acdVar) {
                                        l = l2;
                                        pbdVar = (pbd) objB;
                                    }
                                } else {
                                    l2.getClass();
                                    long jLongValue = l2.longValue();
                                    a49Var.v = l2;
                                    a49Var.y = 2;
                                    objB = ao8Var.b(jLongValue, a49Var);
                                    if (objB != acdVar) {
                                        l = l2;
                                        pbdVar = (pbd) objB;
                                    }
                                }
                                return acdVar;
                            } catch (Exception e) {
                                e = e;
                                str6 = l2;
                                leg.g0(ef8Var.a, "Error fetching list " + str6 + " info", e);
                                return new acd(e);
                            }
                        }
                        if (i2 == 1) {
                            l = a49Var.v;
                            d26.N(objB);
                            pbdVar = (pbd) objB;
                        } else {
                            if (i2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            l = a49Var.v;
                            d26.N(objB);
                            pbdVar = (pbd) objB;
                        }
                        boolean zA = pbdVar.a();
                        int i3 = pbdVar.a;
                        if (zA) {
                            lw8 lw8Var = (lw8) pbdVar.d;
                            acdVar = (lw8Var == null || (list = lw8Var.a) == null || (nu8Var = (nu8) ql2.M0(list)) == null) ? new acd(new Exception(q7b.W(404))) : i(nu8Var);
                        } else {
                            ef8Var.b("Failed to fetch list " + l + " info: " + i3);
                            acdVar = new acd(new Exception(q7b.W(i3)));
                        }
                        return acdVar;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
                break;
            default:
                if (la3Var instanceof rlf) {
                    rlfVar = (rlf) la3Var;
                    int i4 = rlfVar.y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        rlfVar.y = i4 - Integer.MIN_VALUE;
                    } else {
                        rlfVar = new rlf(this, la3Var);
                    }
                } else {
                    rlfVar = new rlf(this, la3Var);
                }
                Object objC = rlfVar.w;
                int i5 = rlfVar.y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        string = rlfVar.v;
                        d26.N(objC);
                    } else {
                        if (i5 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(objC);
                    }
                    uoeVar = (uoe) objC;
                    if (uoeVar != null) {
                        return new acd(new Exception("This list is no longer available. It may have been deleted or made private."));
                    }
                    str2 = uoeVar.c;
                    String str7 = uoeVar.a;
                    String str8 = uoeVar.b;
                    String str9 = uoeVar.f;
                    int i6 = uoeVar.g;
                    str3 = uoeVar.d;
                    if (str3 == null) {
                        str3 = str2;
                    } else {
                        if (xcg.X0(str3)) {
                            str3 = null;
                        }
                        if (str3 == null) {
                            str3 = str2;
                        }
                    }
                    if (xcg.X0(str3)) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    String str10 = uoeVar.e;
                    if (xcg.X0(str2)) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    return new e28(null, str7, str7, str8, str9, null, null, i6, false, false, str4, str10, false, str5, null, uoeVar.l, 0, 0, false, false, null, null, false, false, 66785792);
                }
                d26.N(objC);
                string = xcg.y1(xcg.s1('/', str6, str6)).toString();
                ya8 ya8Var = (ya8) this.d;
                rlfVar.v = string;
                rlfVar.y = 1;
                objC = ya8Var.c(string, rlfVar);
                if (objC == acdVar) {
                    return acdVar;
                }
                za8 za8Var = (za8) objC;
                if (za8Var != null) {
                    return new e28(null, za8Var.c, za8Var.d, za8Var.e, za8Var.f, za8Var.g, za8Var.l, za8Var.m, false, false, null, null, false, null, za8Var.n, za8Var.o, 0, 0, false, false, null, null, true, false, 62599680);
                }
                cpe cpeVar = (cpe) this.e;
                rlfVar.v = null;
                rlfVar.y = 2;
                objC = cpeVar.f(string, rlfVar);
                if (objC == acdVar) {
                    return acdVar;
                }
                uoeVar = (uoe) objC;
                if (uoeVar != null) {
                    return new acd(new Exception("This list is no longer available. It may have been deleted or made private."));
                }
                str2 = uoeVar.c;
                String str11 = uoeVar.a;
                String str12 = uoeVar.b;
                String str13 = uoeVar.f;
                int i7 = uoeVar.g;
                str3 = uoeVar.d;
                if (str3 == null) {
                    str3 = str2;
                } else {
                    if (xcg.X0(str3)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = str2;
                    }
                }
                if (xcg.X0(str3)) {
                    str4 = str3;
                } else {
                    str4 = null;
                }
                String str14 = uoeVar.e;
                if (xcg.X0(str2)) {
                    str5 = str2;
                } else {
                    str5 = null;
                }
                return new e28(null, str11, str11, str12, str13, null, null, i7, false, false, str4, str14, false, str5, null, uoeVar.l, 0, 0, false, false, null, null, false, false, 66785792);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00af -> B:34:0x00b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable e(java.lang.Long r34, java.lang.String r35, defpackage.la3 r36) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d49.e(java.lang.Long, java.lang.String, la3):java.io.Serializable");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    public final List g(String str, String str2, List list) {
        List listN1;
        if (!((Set) this.e).contains(str)) {
            return list;
        }
        byte b = 1;
        boolean zX0 = edg.x0(str2, "desc", true);
        switch (str) {
            case "percentage":
                listN1 = ql2.n1(list, new rv2(new c49(b)));
                break;
            case "released":
                listN1 = ql2.n1(list, new rv2(new c49((byte) 2)));
                break;
            case "added":
                listN1 = ql2.n1(list, new rv2(new c49((byte) 3)));
                break;
            case "title":
                String.CASE_INSENSITIVE_ORDER.getClass();
                listN1 = ql2.n1(list, new c49((byte) 0));
                break;
            default:
                listN1 = ql2.n1(list, new rv2(new c49((byte) 4)));
                break;
        }
        return zX0 ? ql2.j1(listN1) : listN1;
    }

    public d49(eff effVar, ya8 ya8Var, cpe cpeVar) {
        effVar.getClass();
        ya8Var.getClass();
        cpeVar.getClass();
        this.c = effVar;
        this.d = ya8Var;
        this.e = cpeVar;
        this.b = new ef8("SimklListDetailSrc");
    }
}
