package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class odd {
    public static final z1d b = new z1d("\\s*\\([^)]*\\)\\s*$");
    public final n5g a = o5g.a(np4.q);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        jdd jddVar;
        ou1 ou1Var;
        if (la3Var instanceof jdd) {
            jddVar = (jdd) la3Var;
            int i = jddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jddVar.x = i - Integer.MIN_VALUE;
            } else {
                jddVar = new jdd(this, la3Var);
            }
        } else {
            jddVar = new jdd(this, la3Var);
        }
        Object objB = jddVar.v;
        int i2 = jddVar.x;
        int i3 = 0;
        if (i2 == 0) {
            d26.N(objB);
            ojc ojcVar = ojc.b;
            ojc ojcVarZ = v7h.Z();
            nu1 nu1Var = nu1.FETCH_CURRENT;
            jddVar.x = 1;
            ojd ojdVar = new ojd(ayc.J(jddVar), jc3.t);
            oc3 oc3Var = new oc3(ojdVar, (byte) 0);
            oc3 oc3Var2 = new oc3(ojdVar, (byte) 1);
            nu1Var.getClass();
            pjc pjcVar = ojcVarZ.a;
            int i4 = pu1.a[nu1Var.ordinal()];
            byte b2 = 4;
            if (i4 == 1) {
                ou1Var = ou1.CACHE_ONLY;
            } else if (i4 == 2) {
                ou1Var = ou1.FETCH_CURRENT;
            } else if (i4 == 3) {
                ou1Var = ou1.NOT_STALE_CACHED_OR_CURRENT;
            } else {
                if (i4 != 4) {
                    qp3.c();
                    return null;
                }
                ou1Var = ou1.CACHED_OR_FETCHED;
            }
            ou1 ou1Var2 = ou1Var;
            pn6 pn6Var = new pn6(oc3Var, (byte) 22);
            pn6 pn6Var2 = new pn6(oc3Var2, (byte) 23);
            ou1Var2.getClass();
            pq6 pq6Var = new pq6(pn6Var2, pn6Var, b2);
            vkc vkcVar = pjcVar.q;
            vkcVar.z.d(vkcVar.w.f(), ou1Var2, vkcVar.M.a().b, vkcVar.f(), true, pq6Var);
            objB = ojdVar.b();
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        ol3 ol3Var = (ol3) objB;
        kn3 kn3Var = ol3Var.b;
        ArrayList arrayList = ol3Var.d;
        xr4 xr4Var = (xr4) kn3Var.a.get("pro");
        boolean z = xr4Var != null && xr4Var.b();
        Set set = ol3Var.a;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            arrayList2.add(((mfi) obj).a());
        }
        Set setD1 = ql2.D1(arrayList2);
        xr4 xr4Var2 = (xr4) ol3Var.b.a.get("pro");
        Long lA = xr4Var2 != null ? xr4Var2.a() : null;
        Collection collectionValues = ol3Var.c.values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (((veg) obj2).c() == null) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size2 = arrayList3.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj3 = arrayList3.get(i6);
            i6++;
            veg vegVar = (veg) obj3;
            Long lA2 = vegVar.a();
            bjb.x(lA2 != null ? lA2.longValue() : vegVar.b(), arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj4 = arrayList.get(i7);
            i7++;
            if (e77.i(((mfi) obj4).a(), "supporter_lifetime")) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
        int size4 = arrayList5.size();
        while (i3 < size4) {
            Object obj5 = arrayList5.get(i3);
            i3++;
            bjb.x(((mfi) obj5).b(), arrayList6);
        }
        return new em3(z, set, setD1, aab.j0(lA, arrayList4, arrayList6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Serializable b(ArrayList arrayList, la3 la3Var) {
        kdd kddVar;
        String strK;
        String str;
        if (la3Var instanceof kdd) {
            kddVar = (kdd) la3Var;
            int i = kddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kddVar.x = i - Integer.MIN_VALUE;
            } else {
                kddVar = new kdd(this, la3Var);
            }
        } else {
            kddVar = new kdd(this, la3Var);
        }
        Object objB = kddVar.v;
        int i2 = kddVar.x;
        if (i2 == 0) {
            d26.N(objB);
            ojc ojcVar = ojc.b;
            ojc ojcVarZ = v7h.Z();
            kddVar.x = 1;
            ojd ojdVar = new ojd(ayc.J(kddVar), jc3.t);
            boolean z = false;
            pc3 pc3Var = new pc3(ojdVar, (byte) 0);
            pc3 pc3Var2 = new pc3(ojdVar, (byte) 1);
            arrayList.getClass();
            pjc pjcVar = ojcVarZ.a;
            oj8 oj8Var = new oj8(new o69(pc3Var2, (byte) 28), new o69(pc3Var, (byte) 27), (byte) 18);
            vkc vkcVar = pjcVar.q;
            Set setF1 = ze0.f1(new ntb[]{ntb.SUBS, ntb.INAPP});
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (!xcg.K0((String) obj, ":", false)) {
                    arrayList2.add(obj);
                }
            }
            Set setD1 = ql2.D1(arrayList2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                String str2 = (String) obj2;
                if (xcg.K0(str2, ":", z)) {
                    String strU1 = xcg.u1(str2, ":");
                    String strR1 = xcg.r1(str2, ":", str2);
                    if (!setD1.contains(strU1)) {
                        Object obj3 = linkedHashMap.get(strU1);
                        if (obj3 == null) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            linkedHashMap.put(strU1, linkedHashSet);
                            obj3 = linkedHashSet;
                        }
                        ((Set) obj3).add(strR1);
                    }
                    str2 = strU1;
                }
                arrayList3.add(str2);
                z = false;
            }
            Set setD2 = ql2.D1(arrayList3);
            j27 j27Var = new j27((Object) linkedHashMap, (Object) oj8Var, (byte) 23);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : setF1) {
                if (((ntb) obj4) != ntb.UNKNOWN) {
                    arrayList4.add(obj4);
                }
            }
            vkcVar.j(setD2, ql2.D1(arrayList4), mp4.q, null, j27Var);
            objB = ojdVar.b();
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        List<px> list = (List) objB;
        int iQ = kk8.Q(rl2.t0(list, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
        for (Object obj5 : list) {
            linkedHashMap2.put(((px) obj5).a(), obj5);
        }
        this.a.n(null, linkedHashMap2);
        ArrayList arrayList5 = new ArrayList(rl2.t0(list, 10));
        for (px pxVar : list) {
            String strA = pxVar.a();
            String strG = b.g(pxVar.d(), "");
            String strC = pxVar.c().c();
            long jB = pxVar.c().b();
            dm dmVarB = pxVar.b();
            if (dmVarB != null) {
                int i5 = idd.a[dmVarB.i().ordinal()];
                if (i5 == 1) {
                    str = "D";
                } else if (i5 == 2) {
                    str = "W";
                } else if (i5 == 3) {
                    str = "M";
                } else if (i5 != 4) {
                    strK = "";
                } else {
                    str = "Y";
                }
                strK = tb2.k(dmVarB.j(), "P", str);
            } else {
                strK = null;
            }
            arrayList5.add(new mag(jB, strA, strG, strC, strK == null ? "" : strK));
        }
        return arrayList5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, la3 la3Var) {
        ldd lddVar;
        Object obj;
        if (la3Var instanceof ldd) {
            lddVar = (ldd) la3Var;
            int i = lddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lddVar.x = i - Integer.MIN_VALUE;
            } else {
                lddVar = new ldd(this, la3Var);
            }
        } else {
            lddVar = new ldd(this, la3Var);
        }
        Object obj2 = lddVar.v;
        int i2 = lddVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                px pxVar = (px) ((Map) this.a.getValue()).get(str);
                if (pxVar == null) {
                    return new bjc("Product not found");
                }
                ojc ojcVar = ojc.b;
                ojc ojcVarZ = v7h.Z();
                lddVar.x = 1;
                Object objM = ry1.m(ojcVarZ, pxVar, lddVar);
                jc3 jc3Var = jc3.q;
                if (objM == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
            }
            return djc.a;
        } catch (alc e) {
            if (e.t) {
                obj = ajc.a;
            } else {
                tjc tjcVar = e.q;
                if (tjcVar.a != vjc.PaymentPendingError) {
                    String str2 = tjcVar.c;
                    return new bjc(str2 != null ? str2 : "Purchase failed");
                }
                obj = cjc.a;
            }
            return obj;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            return new bjc(message != null ? message : "Purchase failed");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0363  */
    /* JADX WARN: Code duplicated, block: B:102:0x036d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0381  */
    /* JADX WARN: Code duplicated, block: B:104:0x038c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0396  */
    /* JADX WARN: Code duplicated, block: B:107:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0404  */
    /* JADX WARN: Code duplicated, block: B:118:0x040e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0422  */
    /* JADX WARN: Code duplicated, block: B:120:0x042d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0437  */
    /* JADX WARN: Code duplicated, block: B:123:0x044a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0454  */
    /* JADX WARN: Code duplicated, block: B:126:0x0467  */
    /* JADX WARN: Code duplicated, block: B:128:0x0471  */
    /* JADX WARN: Code duplicated, block: B:129:0x0484  */
    /* JADX WARN: Code duplicated, block: B:130:0x048e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0498  */
    /* JADX WARN: Code duplicated, block: B:134:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:136:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:140:0x0502 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0201  */
    /* JADX WARN: Code duplicated, block: B:63:0x0215  */
    /* JADX WARN: Code duplicated, block: B:64:0x0220  */
    /* JADX WARN: Code duplicated, block: B:66:0x022a  */
    /* JADX WARN: Code duplicated, block: B:67:0x023e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0248  */
    /* JADX WARN: Code duplicated, block: B:70:0x025c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0266  */
    /* JADX WARN: Code duplicated, block: B:73:0x027a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0284  */
    /* JADX WARN: Code duplicated, block: B:76:0x0298  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:82:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:83:0x02de  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0305  */
    /* JADX WARN: Code duplicated, block: B:89:0x0318  */
    /* JADX WARN: Code duplicated, block: B:90:0x0322  */
    /* JADX WARN: Code duplicated, block: B:92:0x032c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0346  */
    /* JADX WARN: Code duplicated, block: B:97:0x0354  */
    /* JADX WARN: Code duplicated, block: B:99:0x0358  */
    public final Object d(la3 la3Var) throws Throwable {
        mdd mddVar;
        String strL;
        String str;
        Date date;
        Object objB;
        jc3 jc3Var;
        skc skcVar;
        se8 se8Var;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        qe8 qe8Var;
        skc skcVar2;
        se8 se8Var11;
        se8 se8Var12;
        se8 se8Var13;
        se8 se8Var14;
        se8 se8Var15;
        se8 se8Var16;
        se8 se8Var17;
        se8 se8Var18;
        se8 se8Var19;
        se8 se8Var20;
        if (la3Var instanceof mdd) {
            mddVar = (mdd) la3Var;
            int i = mddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mddVar.x = i - Integer.MIN_VALUE;
            } else {
                mddVar = new mdd(this, la3Var);
            }
        } else {
            mddVar = new mdd(this, la3Var);
        }
        Object obj = mddVar.v;
        int i2 = mddVar.x;
        byte b2 = 1;
        if (i2 == 0) {
            d26.N(obj);
            ojc ojcVar = ojc.b;
            ojc ojcVarZ = v7h.Z();
            mddVar.x = 1;
            ojd ojdVar = new ojd(ayc.J(mddVar), jc3.t);
            pc3 pc3Var = new pc3(ojdVar, (byte) 2);
            byte b3 = 3;
            pc3 pc3Var2 = new pc3(ojdVar, (byte) 3);
            pjc pjcVar = ojcVarZ.a;
            xzc pq6Var = new pq6(new njc(pc3Var2, (byte) 0), new o69(pc3Var, (byte) 29), (byte) 4);
            vkc vkcVar = pjcVar.q;
            it6 it6Var = vkcVar.w;
            m64 m64Var = vkcVar.C;
            qe8 qe8Var2 = qe8.DEBUG;
            skc skcVar3 = new skc(qe8Var2, (byte) 0);
            int[] iArr = ye8.a;
            switch (iArr[qe8Var2.ordinal()]) {
                case 1:
                    se8 se8Var21 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var21) <= 0) {
                        strL = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar3.b();
                        Log.d(strL, str);
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var = ou1.CACHED_OR_FETCHED;
                        ou1Var.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) skcVar3.b());
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var2 = ou1.CACHED_OR_FETCHED;
                        ou1Var2.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var2, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar2 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar2.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 3:
                    se8 se8Var22 = se8.WARN;
                    if (m23.a.compareTo(se8Var22) <= 0) {
                        Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var3 = ou1.CACHED_OR_FETCHED;
                        ou1Var3.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var3, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar3 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar3.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 4:
                    se8 se8Var23 = se8.INFO;
                    if (m23.a.compareTo(se8Var23) <= 0) {
                        Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var4 = ou1.CACHED_OR_FETCHED;
                        ou1Var4.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var4, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar4 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar4.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 5:
                    se8 se8Var24 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var24) <= 0) {
                        strL = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar3.b();
                        Log.d(strL, str);
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var5 = ou1.CACHED_OR_FETCHED;
                        ou1Var5.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var5, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar5 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar5.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) skcVar3.b());
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var6 = ou1.CACHED_OR_FETCHED;
                        ou1Var6.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var6, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar6 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar6.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 7:
                    se8 se8Var25 = se8.INFO;
                    if (m23.a.compareTo(se8Var25) <= 0) {
                        Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var7 = ou1.CACHED_OR_FETCHED;
                        ou1Var7.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var7, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar7 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar7.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 8:
                    se8 se8Var26 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var26) <= 0) {
                        strL = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar3.b();
                        Log.d(strL, str);
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var8 = ou1.CACHED_OR_FETCHED;
                        ou1Var8.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var8, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar8 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar8.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 9:
                    se8 se8Var27 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var27) <= 0) {
                        strL = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar3.b();
                        Log.d(strL, str);
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var9 = ou1.CACHED_OR_FETCHED;
                        ou1Var9.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var9, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar9 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar9.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 10:
                    se8 se8Var28 = se8.WARN;
                    if (m23.a.compareTo(se8Var28) <= 0) {
                        Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var10 = ou1.CACHED_OR_FETCHED;
                        ou1Var10.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var10, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar10 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar10.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 11:
                    se8 se8Var29 = se8.WARN;
                    if (m23.a.compareTo(se8Var29) <= 0) {
                        Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var11 = ou1.CACHED_OR_FETCHED;
                        ou1Var11.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var11, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar11 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar11.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) skcVar3.b());
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var12 = ou1.CACHED_OR_FETCHED;
                        ou1Var12.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var12, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar12 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar12.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var30 = se8.WARN;
                    if (m23.a.compareTo(se8Var30) <= 0) {
                        Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) skcVar3.b());
                    }
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var13 = ou1.CACHED_OR_FETCHED;
                        ou1Var13.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var13, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar13 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar13.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) skcVar3.b());
                    if (!vkcVar.f()) {
                        qe8Var = qe8.WARNING;
                        skcVar2 = new skc(qe8Var, (byte) 1);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    if (vkcVar.y.e == e.SIMULATED_STORE) {
                        skcVar = new skc(qe8Var2, (byte) 2);
                        switch (iArr[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        ou1.Companion.getClass();
                        ou1 ou1Var14 = ou1.CACHED_OR_FETCHED;
                        ou1Var14.getClass();
                        vkcVar.z.d(it6Var.f(), ou1Var14, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
                    } else {
                        vkcVar.D.getClass();
                        date = new Date();
                        if (m64Var != null) {
                            m64Var.c(e64.RESTORE_PURCHASES_STARTED, np4.q);
                            pq6Var = new w1((Object) vkcVar, (Object) date, (Object) pq6Var, (byte) 20);
                        }
                        i2b i2bVar14 = new i2b(vkcVar, new hkc(vkcVar, pq6Var, b2), b3);
                        it6Var.getClass();
                        i2bVar14.j(Boolean.FALSE);
                    }
                    objB = ojdVar.b();
                    jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    break;
                default:
                    qp3.c();
                    return null;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) throws Throwable {
        ndd nddVar;
        if (la3Var instanceof ndd) {
            nddVar = (ndd) la3Var;
            int i = nddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nddVar.x = i - Integer.MIN_VALUE;
            } else {
                nddVar = new ndd(this, la3Var);
            }
        } else {
            nddVar = new ndd(this, la3Var);
        }
        Object obj = nddVar.v;
        int i2 = nddVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ojc ojcVar = ojc.b;
            ojc ojcVarZ = v7h.Z();
            nddVar.x = 1;
            ojd ojdVar = new ojd(ayc.J(nddVar), jc3.t);
            oc3 oc3Var = new oc3(ojdVar, (byte) 2);
            oc3 oc3Var2 = new oc3(ojdVar, (byte) 3);
            pjc pjcVar = ojcVarZ.a;
            pjcVar.q.o(new pq6(new pn6(oc3Var2, (byte) 25), new pn6(oc3Var, (byte) 24), (byte) 5));
            Object objB = ojdVar.b();
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
