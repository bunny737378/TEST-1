package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class w7f implements w73 {
    public final m6f a;
    public final klf b;
    public final u5f c;
    public final fff d;
    public final gw0 e;
    public final i9a f;
    public final ate g;
    public final mv9 h;
    public final zmh i;
    public final hhi j;
    public final gnf k;
    public final inf l;
    public final cqf m;
    public final yy0 n;
    public final ne4 o;
    public final ne4 p;
    public final ef8 q;
    public final rji r;
    public final rji s;
    public final rji t;
    public final rji u;

    public w7f(m6f m6fVar, klf klfVar, u5f u5fVar, fff fffVar, gw0 gw0Var, i9a i9aVar, ate ateVar, mv9 mv9Var, zmh zmhVar, hhi hhiVar, gnf gnfVar, inf infVar, cqf cqfVar, yy0 yy0Var, ne4 ne4Var, ne4 ne4Var2) {
        m6fVar.getClass();
        klfVar.getClass();
        u5fVar.getClass();
        fffVar.getClass();
        gw0Var.getClass();
        i9aVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        gnfVar.getClass();
        infVar.getClass();
        cqfVar.getClass();
        yy0Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        this.a = m6fVar;
        this.b = klfVar;
        this.c = u5fVar;
        this.d = fffVar;
        this.e = gw0Var;
        this.f = i9aVar;
        this.g = ateVar;
        this.h = mv9Var;
        this.i = zmhVar;
        this.j = hhiVar;
        this.k = gnfVar;
        this.l = infVar;
        this.m = cqfVar;
        this.n = yy0Var;
        this.o = ne4Var;
        this.p = ne4Var2;
        this.q = new ef8("SimklContentSource");
        this.r = new rji(60000L);
        this.s = new rji(60000L);
        this.t = new rji(1800000L);
        this.u = new rji(60000L);
        ov0 ov0Var = wv0.Companion;
    }

    public static List R(List list, List list2, ga4 ga4Var) {
        List list3;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list3 = mp4.q;
            if (!zHasNext) {
                break;
            }
            List listC = ((fqf) it.next()).c();
            if (listC != null) {
                list3 = listC;
            }
            vl2.x0(arrayList, list3);
        }
        List listZ = Z(dr4.Z(ga4Var.a), arrayList);
        List listZ2 = Z(dr4.A(ga4Var.a), arrayList);
        List list4 = ga4Var.b;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String strE = ((fqf) it2.next()).e();
            if (strE != null) {
                arrayList2.add(strE);
            }
        }
        if (!list4.isEmpty()) {
            HashSet hashSet = new HashSet();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hashSet.add(Integer.valueOf(((String) obj).hashCode()));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list4) {
                if (hashSet.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                    arrayList3.add(obj2);
                }
            }
            list4 = arrayList3;
        }
        if (!((ArrayList) listZ).isEmpty() || !((ArrayList) listZ2).isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                List listC2 = ((fqf) obj3).c();
                if (listC2 == null) {
                    listC2 = list3;
                }
                if (dr4.D(listC2, listZ, listZ2)) {
                    arrayList4.add(obj3);
                }
            }
            list = arrayList4;
        }
        if (list4.isEmpty()) {
            return list;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list) {
            String strE2 = ((fqf) obj4).e();
            if (ql2.E0(list4, strE2 != null ? Integer.valueOf(strE2.hashCode()) : null)) {
                arrayList5.add(obj4);
            }
        }
        return arrayList5;
    }

    public static o73 W(int i, ArrayList arrayList) {
        return new o73(ql2.q1(ql2.G0(arrayList, (i - 1) * 30), 30), new b3b(i, 30, arrayList.isEmpty() ? 1 : (arrayList.size() + 29) / 30, arrayList.size()));
    }

    public static ea8 X(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        try {
            acdVar = ca8.b(ea8.Companion, xcg.t1(str, 'T'));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (ea8) (acdVar instanceof acd ? null : acdVar);
    }

    public static List Z(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            hashSet.add(lowerCase);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (hashSet.contains(lowerCase2)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    public static Object d0(w7f w7fVar, String str, Boolean bool, la3 la3Var, int i) {
        return w7fVar.s.b(w7fVar.S(str), false, new hr((i & 2) != 0 ? null : bool, w7fVar, str, null, (byte) 13), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, PHI: r12 r13 r14
      0x00cc: PHI (r12v5 wh9) = (r12v24 wh9), (r12v25 wh9), (r12v26 wh9) binds: [B:56:0x00ca, B:47:0x00a1, B:49:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r13v1 int) = (r13v2 int), (r13v3 int), (r13v3 int) binds: [B:56:0x00ca, B:47:0x00a1, B:49:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r14v1 java.lang.String) = (r14v2 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:56:0x00ca, B:47:0x00a1, B:49:0x00ab] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TRY_ENTER, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0112 A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0116 A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011c A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0121 A[Catch: Exception -> 0x0128, CancellationException -> 0x0131, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0131, blocks: (B:17:0x0034, B:63:0x00f8, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0121, B:22:0x0041, B:67:0x010a, B:25:0x004c, B:52:0x00c3, B:55:0x00c8, B:57:0x00cc, B:61:0x00d6, B:64:0x00fb, B:28:0x005a, B:46:0x009f, B:48:0x00a3, B:50:0x00ad, B:33:0x006a, B:40:0x0084, B:42:0x0088, B:43:0x008c, B:37:0x0073, B:38:0x0078), top: B:86:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r11 != r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c1, code lost:
    
        if (r11 != r8) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f6, code lost:
    
        if (r11 != r8) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0107, code lost:
    
        if (r11 == r8) goto L66;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(defpackage.la3 r11, defpackage.wh9 r12, java.lang.Integer r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7f.A(la3, wh9, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r3 == r9) goto L35;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(defpackage.gc5 r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7f.B(gc5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object C(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        d7f d7fVar;
        if (la3Var instanceof d7f) {
            d7fVar = (d7f) la3Var;
            int i = d7fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d7fVar.x = i - Integer.MIN_VALUE;
            } else {
                d7fVar = new d7f(this, la3Var);
            }
        } else {
            d7fVar = new d7f(this, la3Var);
        }
        Object obj = d7fVar.v;
        int i2 = d7fVar.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    return ((nv9) obj).g();
                }
                if (i2 == 2) {
                    d26.N(obj);
                    return ((cte) obj).l();
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            int iOrdinal = wh9Var.ordinal();
            Object obj2 = jc3.q;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    d7fVar.x = 2;
                    Object objJ = w73.j(this, str, z, d7fVar, 4);
                    if (objJ != obj2) {
                        obj = objJ;
                        return ((cte) obj).l();
                    }
                }
                return mp4.q;
            }
            d7fVar.x = 1;
            Object objP = p(d7fVar, str, z);
            if (objP != obj2) {
                obj = objP;
                return ((nv9) obj).g();
            }
            return obj2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object D(na4 na4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        v6f v6fVar;
        List listK;
        if (ja3Var instanceof v6f) {
            v6fVar = (v6f) ja3Var;
            int i2 = v6fVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v6fVar.A = i2 - Integer.MIN_VALUE;
            } else {
                v6fVar = new v6f(this, (la3) ja3Var);
            }
        } else {
            v6fVar = new v6f(this, (la3) ja3Var);
        }
        Object objT = v6fVar.y;
        int i3 = v6fVar.A;
        x73 x73Var = x73.q;
        if (i3 == 0) {
            d26.N(objT);
            String str = ga4Var.d;
            v6fVar.v = na4Var;
            v6fVar.w = ga4Var;
            v6fVar.x = i;
            v6fVar.A = 1;
            objT = T(x73Var, str, z, v6fVar);
            Object obj = jc3.q;
            if (objT == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = v6fVar.x;
            ga4Var = v6fVar.w;
            na4Var = v6fVar.v;
            d26.N(objT);
        }
        List list = (List) objT;
        gu3 gu3Var = gu3.a;
        long epochDay = gu3.N().q.toEpochDay();
        int iOrdinal = na4Var.ordinal();
        if (iOrdinal == 0) {
            bgd.Y(list);
            listK = list;
        } else if (iOrdinal == 2) {
            listK = bgd.k(list);
        } else if (iOrdinal == 7) {
            listK = bgd.G(list);
        } else if (iOrdinal != 8) {
            switch (iOrdinal) {
                case 10:
                    listK = bgd.X(list);
                    break;
                case 11:
                    listK = bgd.B(epochDay, list);
                    break;
                case 12:
                    listK = bgd.x(list);
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    listK = bgd.O(list, new n6f((byte) 4));
                    break;
                default:
                    return new o73(mp4.q, null);
            }
        } else {
            listK = bgd.i(list);
        }
        List listR = R(listK, list, ga4Var);
        ArrayList arrayList = new ArrayList(rl2.t0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.i((fqf) it.next(), x73Var));
        }
        return W(i, arrayList);
    }

    @Override // defpackage.w73
    public final Object F(int i, la3 la3Var) {
        return String.valueOf(i);
    }

    @Override // defpackage.w73
    public final Object G(String str, Integer num, ja3 ja3Var) {
        return U((la3) ja3Var, str, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Serializable H(String str, x73 x73Var, la3 la3Var) {
        l7f l7fVar;
        String str2;
        if (la3Var instanceof l7f) {
            l7fVar = (l7f) la3Var;
            int i = l7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                l7fVar.y = i - Integer.MIN_VALUE;
            } else {
                l7fVar = new l7f(this, la3Var);
            }
        } else {
            l7fVar = new l7f(this, la3Var);
        }
        Object objC = l7fVar.w;
        int i2 = l7fVar.y;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(objC);
                int iOrdinal = x73Var.ordinal();
                if (iOrdinal == 0) {
                    str2 = "movie";
                } else if (iOrdinal == 1) {
                    str2 = "tv";
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    str2 = "anime";
                }
                m6f m6fVar = this.a;
                l7fVar.v = x73Var;
                l7fVar.y = 1;
                objC = m6f.c(m6fVar, str2, str, l7fVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x73Var = l7fVar.v;
                d26.N(objC);
            }
            pbd pbdVar = (pbd) objC;
            if (pbdVar.a()) {
                List list = (List) pbdVar.d;
                if (list == null) {
                    list = mp4Var;
                }
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.d.g((lmf) it.next(), x73Var));
                }
                return arrayList;
            }
        } catch (o9e unused) {
        }
        return mp4Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
    
        if (r13 == r9) goto L32;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I(java.lang.String r12, defpackage.ja3 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.c7f
            if (r0 == 0) goto L14
            r0 = r13
            c7f r0 = (defpackage.c7f) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1c
        L14:
            c7f r0 = new c7f
            la3 r13 = (defpackage.la3) r13
            r0.<init>(r11, r13)
            goto L12
        L1c:
            java.lang.Object r13 = r6.x
            int r0 = r6.z
            r7 = 2
            r1 = 1
            r8 = 0
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L3d
            if (r0 == r1) goto L35
            if (r0 != r7) goto L2f
            defpackage.d26.N(r13)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            goto L99
        L2f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r8
        L35:
            int r12 = r6.w
            java.lang.String r0 = r6.v
            defpackage.d26.N(r13)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            goto L76
        L3d:
            defpackage.d26.N(r13)
            java.lang.Integer r13 = defpackage.edg.H0(r12)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            if (r13 == 0) goto Lab
            int r13 = r13.intValue()     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            zmh r0 = r11.i     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            hhi r2 = r11.j     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            java.lang.String r2 = r2.k()     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.v = r12     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.w = r13     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.z = r1     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            bm2 r1 = r0.a     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r0 = r2
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            java.lang.String r3 = "person/{person_id}/combined_credits"
            xn8 r4 = new xn8     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r5 = 11
            r4.<init>(r13, r0, r5)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            ymh r5 = new ymh     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r0 = 6
            r5.<init>(r1, r0)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            java.lang.Object r0 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            if (r0 == r9) goto L98
            r10 = r0
            r0 = r12
            r12 = r13
            r13 = r10
        L76:
            pbd r13 = (defpackage.pbd) r13     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            boolean r1 = r13.a()     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            if (r1 == 0) goto Lab
            java.lang.Object r13 = r13.d     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            nkh r13 = (defpackage.nkh) r13     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            if (r13 == 0) goto La5
            kgb r13 = defpackage.h7e.M(r13)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            v2 r13 = r13.a()     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.v = r0     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.w = r12     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r6.z = r7     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            java.io.Serializable r13 = r11.Y(r13, r6)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            if (r13 != r9) goto L99
        L98:
            return r9
        L99:
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            v2 r11 = defpackage.ayc.k0(r13)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            kgb r12 = new kgb     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r12.<init>(r11)     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            return r12
        La5:
            kgb r11 = new kgb     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            r11.<init>()     // Catch: java.lang.Exception -> Lac java.util.concurrent.CancellationException -> Lb2
            return r11
        Lab:
            return r8
        Lac:
            r0 = move-exception
            r11 = r0
            r11.getMessage()
            return r8
        Lb2:
            r0 = move-exception
            r11 = r0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7f.I(java.lang.String, ja3):java.lang.Object");
    }

    @Override // defpackage.w73
    public final Object J(String str, wh9 wh9Var, ja3 ja3Var) {
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object L(zs6 zs6Var, String str, boolean z, la3 la3Var) {
        e7f e7fVar;
        if (la3Var instanceof e7f) {
            e7fVar = (e7f) la3Var;
            int i = e7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e7fVar.y = i - Integer.MIN_VALUE;
            } else {
                e7fVar = new e7f(this, la3Var);
            }
        } else {
            e7fVar = new e7f(this, la3Var);
        }
        e7f e7fVar2 = e7fVar;
        Object objE = e7fVar2.w;
        int i2 = e7fVar2.y;
        if (i2 == 0) {
            d26.N(objE);
            String strN = dq4.n(zs6Var);
            if (strN != null) {
                String str2 = z ? "movie" : "show";
                e7fVar2.v = z;
                e7fVar2.y = 1;
                bm2 bm2Var = this.b.a;
                objE = bm2Var.e(qo6.b, "redirect?to=simkl", new ulb(strN, str, str2, (byte) 1), new dff(bm2Var, (byte) 8), e7fVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            }
            return dmh.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = e7fVar2.v;
        d26.N(objE);
        pbd pbdVar = (pbd) objE;
        int i3 = pbdVar.a;
        if ((200 > i3 || i3 >= 400) && i3 != 404) {
            ds.r(bjb.n("Simkl redirect failed: ", i3));
            return null;
        }
        z1d z1dVar = jlf.a;
        zlf zlfVarA = jlf.a(pbdVar.c.a("Location"));
        if (zlfVarA != null) {
            if (z) {
                if (zlfVarA.c() || zlfVarA.b()) {
                    return new cmh(zlfVarA.a(), zlfVarA.b());
                }
            } else {
                if (zlfVarA.b()) {
                    return new bmh(zlfVarA.a());
                }
                if (!zlfVarA.c()) {
                    return new cmh(zlfVarA.a());
                }
            }
        }
        return dmh.a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[Catch: all -> 0x0162, TRY_ENTER, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c9 A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0114 A[Catch: all -> 0x0162, TryCatch #0 {all -> 0x0162, blocks: (B:70:0x015d, B:36:0x0097, B:40:0x00ab, B:42:0x00bf, B:43:0x00c3, B:45:0x00c9, B:61:0x012f, B:63:0x0136, B:66:0x013d, B:46:0x00cc, B:48:0x00d8, B:50:0x00ec, B:51:0x00f0, B:53:0x00fc, B:55:0x010a, B:57:0x0114, B:60:0x012b), top: B:86:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:84:0x018e  */
    /* JADX WARN: Code duplicated, block: B:94:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [tp4] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.HashSet] */
    @Override // defpackage.w73
    public final Object M(cte cteVar, la3 la3Var) {
        z6f z6fVar;
        cte cteVar2;
        Object acdVar;
        Throwable thA;
        Boolean bool;
        cte cteVar3;
        w7f w7fVar;
        w7f w7fVar2;
        ArrayList arrayList;
        boolean zBooleanValue;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        ?? hashSet;
        int size3;
        int i3;
        o9f o9fVar;
        Integer numI;
        k3b k3bVar;
        int iIntValue;
        Integer numC;
        Object obj;
        ?? r14;
        yy0 yy0Var;
        wv0 wv0Var;
        kl2 kl2Var;
        boolean z;
        Object obj2;
        if (la3Var instanceof z6f) {
            z6fVar = (z6f) la3Var;
            int i4 = z6fVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                z6fVar.B = i4 - Integer.MIN_VALUE;
            } else {
                z6fVar = new z6f(this, la3Var);
            }
        } else {
            z6fVar = new z6f(this, la3Var);
        }
        Object objD0 = z6fVar.z;
        int i5 = z6fVar.B;
        jc3 jc3Var = jc3.q;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    w7fVar = z6fVar.w;
                    cteVar3 = z6fVar.v;
                    d26.N(objD0);
                } else if (i5 == 2) {
                    arrayList = z6fVar.x;
                    w7f w7fVar3 = z6fVar.w;
                    cteVar3 = z6fVar.v;
                    d26.N(objD0);
                    w7fVar2 = w7fVar3;
                    cteVar2 = cteVar3;
                    try {
                        Boolean bool2 = (Boolean) objD0;
                        zBooleanValue = bool2.booleanValue();
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i = 0;
                        while (i < size) {
                            obj2 = arrayList.get(i);
                            i++;
                            if (edg.x0(((o9f) obj2).k(), "special", true)) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (cteVar2.t()) {
                            hashSet = tp4.q;
                        } else {
                            arrayList3 = new ArrayList();
                            size2 = arrayList.size();
                            i2 = 0;
                            while (i2 < size2) {
                                obj = arrayList.get(i2);
                                i2++;
                                if (!edg.x0(((o9f) obj).k(), "special", true)) {
                                    arrayList3.add(obj);
                                }
                            }
                            hashSet = new HashSet();
                            size3 = arrayList3.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                o9fVar = (o9f) obj3;
                                numI = o9fVar.i();
                                if (numI != null) {
                                    iIntValue = numI.intValue();
                                    numC = o9fVar.c();
                                    if (numC != null) {
                                        k3bVar = new k3b(new Integer(iIntValue), new Integer(numC.intValue()));
                                    } else {
                                        k3bVar = null;
                                    }
                                } else {
                                    k3bVar = null;
                                }
                                if (k3bVar != null) {
                                    hashSet.add(k3bVar);
                                }
                            }
                        }
                        r14 = hashSet;
                        if (!arrayList2.isEmpty() && r14.isEmpty()) {
                            return bool2;
                        }
                        yy0Var = w7fVar2.n;
                        wv0Var = wv0.v;
                        kl2Var = new kl2(arrayList2, w7fVar2, cteVar2, r14, null, (byte) 5);
                        z6fVar.v = cteVar2;
                        z6fVar.w = null;
                        z6fVar.x = null;
                        z6fVar.y = zBooleanValue;
                        z6fVar.B = 3;
                        if (yy0Var.b(wv0Var, kl2Var, z6fVar) != jc3Var) {
                            z = zBooleanValue;
                        }
                        return jc3Var;
                    } catch (Throwable th) {
                        th = th;
                        acdVar = new acd(th);
                    }
                } else {
                    if (i5 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = z6fVar.y;
                    cte cteVar4 = z6fVar.v;
                    try {
                        d26.N(objD0);
                        cteVar2 = cteVar4;
                    } catch (Throwable th2) {
                        th = th2;
                        cteVar2 = cteVar4;
                        acdVar = new acd(th);
                    }
                }
                acdVar = Boolean.valueOf(z);
                thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.X0(this.q.a, thA, bjb.p("specials air-date heal failed for ", cteVar2.d()), true);
                }
                bool = Boolean.FALSE;
                if (acdVar instanceof acd) {
                    return bool;
                }
                return acdVar;
            }
            d26.N(objD0);
            try {
                String strD = cteVar.d();
                Boolean boolValueOf = Boolean.valueOf(cteVar.t());
                cteVar3 = cteVar;
                z6fVar.v = cteVar3;
                z6fVar.w = this;
                z6fVar.B = 1;
                objD0 = d0(this, strD, boolValueOf, z6fVar, 4);
                if (objD0 != jc3Var) {
                    w7fVar = this;
                }
                return jc3Var;
            } catch (Throwable th3) {
                th = th3;
                cteVar2 = cteVar;
                acdVar = new acd(th);
            }
            ArrayList arrayListZ0 = a7e.Z0((List) ((k3b) objD0).t, cteVar3.t());
            cqf cqfVar = w7fVar.m;
            z6fVar.v = cteVar3;
            z6fVar.w = w7fVar;
            z6fVar.x = arrayListZ0;
            z6fVar.B = 2;
            Object objA = cqfVar.a(cteVar3, arrayListZ0, z6fVar);
            if (objA != jc3Var) {
                w7fVar2 = w7fVar;
                arrayList = arrayListZ0;
                objD0 = objA;
                cteVar2 = cteVar3;
                Boolean bool3 = (Boolean) objD0;
                zBooleanValue = bool3.booleanValue();
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList.get(i);
                    i++;
                    if (edg.x0(((o9f) obj2).k(), "special", true)) {
                        arrayList2.add(obj2);
                    }
                }
                if (cteVar2.t()) {
                    hashSet = tp4.q;
                } else {
                    arrayList3 = new ArrayList();
                    size2 = arrayList.size();
                    i2 = 0;
                    while (i2 < size2) {
                        obj = arrayList.get(i2);
                        i2++;
                        if (!edg.x0(((o9f) obj).k(), "special", true)) {
                            arrayList3.add(obj);
                        }
                    }
                    hashSet = new HashSet();
                    size3 = arrayList3.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        o9fVar = (o9f) obj4;
                        numI = o9fVar.i();
                        if (numI != null) {
                            iIntValue = numI.intValue();
                            numC = o9fVar.c();
                            if (numC != null) {
                                k3bVar = new k3b(new Integer(iIntValue), new Integer(numC.intValue()));
                            } else {
                                k3bVar = null;
                            }
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            hashSet.add(k3bVar);
                        }
                    }
                }
                r14 = hashSet;
                if (!arrayList2.isEmpty()) {
                }
                yy0Var = w7fVar2.n;
                wv0Var = wv0.v;
                kl2Var = new kl2(arrayList2, w7fVar2, cteVar2, r14, null, (byte) 5);
                z6fVar.v = cteVar2;
                z6fVar.w = null;
                z6fVar.x = null;
                z6fVar.y = zBooleanValue;
                z6fVar.B = 3;
                if (yy0Var.b(wv0Var, kl2Var, z6fVar) != jc3Var) {
                    z = zBooleanValue;
                    acdVar = Boolean.valueOf(z);
                    thA = dcd.a(acdVar);
                    if (thA != null) {
                        leg.X0(this.q.a, thA, bjb.p("specials air-date heal failed for ", cteVar2.d()), true);
                    }
                    bool = Boolean.FALSE;
                    if (acdVar instanceof acd) {
                        return bool;
                    }
                    return acdVar;
                }
            }
            return jc3Var;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.w73
    public final Object N(nv9 nv9Var, g0a g0aVar) {
        Object objF = ((kgf) this.p.getValue()).f(nv9Var, g0aVar);
        return objF == jc3.q ? objF : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object O(cte cteVar, la3 la3Var) {
        p7f p7fVar;
        if (la3Var instanceof p7f) {
            p7fVar = (p7f) la3Var;
            int i = p7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                p7fVar.y = i - Integer.MIN_VALUE;
            } else {
                p7fVar = new p7f(this, la3Var);
            }
        } else {
            p7fVar = new p7f(this, la3Var);
        }
        Object objD0 = p7fVar.w;
        int i2 = p7fVar.y;
        if (i2 == 0) {
            d26.N(objD0);
            String strD = cteVar.d();
            Boolean boolValueOf = Boolean.valueOf(cteVar.t());
            p7fVar.v = cteVar;
            p7fVar.y = 1;
            objD0 = d0(this, strD, boolValueOf, p7fVar, 4);
            jc3 jc3Var = jc3.q;
            if (objD0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cteVar = p7fVar.v;
            d26.N(objD0);
        }
        k3b k3bVar = (k3b) objD0;
        cte cteVar2 = (cte) k3bVar.q;
        List list = (List) k3bVar.t;
        List<d0e> listN = cteVar.n();
        if (listN.isEmpty()) {
            listN = null;
        }
        if (listN == null) {
            listN = cteVar2.n();
        }
        gu3 gu3Var = gu3.a;
        String strM = gu3.M();
        ArrayList arrayListZ0 = a7e.Z0(list, cteVar.t());
        ArrayList arrayList = new ArrayList();
        int size = arrayListZ0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListZ0.get(i4);
            i4++;
            o9f o9fVar = (o9f) obj;
            String strB = o9fVar.b();
            String strT1 = strB != null ? xcg.t1(strB, 'T') : null;
            if (o9fVar.i() != null && strT1 != null && strT1.compareTo(strM) <= 0) {
                arrayList.add(obj);
            }
        }
        Map mapY = dr4.y(new vc0(arrayList, (byte) 2));
        zi8 zi8Var = new zi8();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayListZ0.size();
        while (i3 < size2) {
            Object obj2 = arrayListZ0.get(i3);
            i3++;
            Integer numI = ((o9f) obj2).i();
            Object objV = linkedHashMap.get(numI);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, numI);
            }
            ((List) objV).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            List list2 = (List) entry.getValue();
            if (num != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ea8 ea8VarX = X(((o9f) it.next()).b());
                    if (ea8VarX != null) {
                        arrayList2.add(ea8VarX);
                    }
                }
                ea8 ea8Var = (ea8) ql2.Z0(arrayList2);
                if (ea8Var != null) {
                    zi8Var.put(num, ea8Var);
                }
            }
        }
        zi8 zi8VarB = zi8Var.b();
        ArrayList arrayList3 = new ArrayList(rl2.t0(listN, 10));
        for (d0e d0eVar : listN) {
            Integer numD = (Integer) bjb.g(d0eVar.h(), mapY);
            if (numD == null) {
                numD = d0eVar.d();
            }
            arrayList3.add(d0e.a(d0eVar, numD, (ea8) zi8VarB.get(new Integer(d0eVar.h())), null, 1999));
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object P(String str, wh9 wh9Var, boolean z, ja3 ja3Var) {
        r6f r6fVar;
        if (ja3Var instanceof r6f) {
            r6fVar = (r6f) ja3Var;
            int i = r6fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r6fVar.x = i - Integer.MIN_VALUE;
            } else {
                r6fVar = new r6f(this, (la3) ja3Var);
            }
        } else {
            r6fVar = new r6f(this, (la3) ja3Var);
        }
        Object objB = r6fVar.v;
        int i2 = r6fVar.x;
        if (i2 == 0) {
            d26.N(objB);
            zo3 zo3Var = new zo3(z, this, str, wh9Var, null);
            r6fVar.x = 1;
            objB = this.u.b(wh9Var + ":" + z + ":" + str, false, zo3Var, r6fVar);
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
        if (((Number) objB).doubleValue() > 0.0d) {
            return objB;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(int i, la3 la3Var, Integer num, String str) {
        q6f q6fVar;
        vjh vjhVar;
        if (la3Var instanceof q6f) {
            q6fVar = (q6f) la3Var;
            int i2 = q6fVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q6fVar.z = i2 - Integer.MIN_VALUE;
            } else {
                q6fVar = new q6f(this, la3Var);
            }
        } else {
            q6fVar = new q6f(this, la3Var);
        }
        Object objE = q6fVar.x;
        int i3 = q6fVar.z;
        if (i3 == 0) {
            d26.N(objE);
            q6fVar.v = str;
            q6fVar.w = num;
            q6fVar.z = 1;
            objE = zmh.e(this.i, i, "credits", q6fVar, 2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num = q6fVar.w;
            str = q6fVar.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a() || (vjhVar = (vjh) pbdVar.d) == null) {
            return null;
        }
        if (o7g.r0(vjhVar.i(), num, vjhVar.f(), str)) {
            zfh zfhVarD = vjhVar.d();
            return zfhVarD != null ? g.n(zfhVarD) : new jd9();
        }
        vjhVar.i();
        return null;
    }

    public final String S(String str) {
        hhi hhiVar = this.j;
        return hhiVar.i() ? cg5.m(str, "@", hhiVar.k()) : str;
    }

    public final Object T(x73 x73Var, String str, boolean z, la3 la3Var) {
        String str2;
        if (str == null) {
            str = "month";
        }
        String str3 = str;
        int iOrdinal = x73Var.ordinal();
        if (iOrdinal == 0) {
            str2 = "movies";
        } else if (iOrdinal == 1) {
            str2 = "tv";
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            str2 = "anime";
        }
        String str4 = str2;
        return this.t.b(lra.p(str4, "/", str3), z, new hr(this, str4, str3, null, (byte) 12), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object U(la3 la3Var, String str, boolean z) throws Throwable {
        y6f y6fVar;
        Object acdVar;
        boolean z2;
        Object objD0;
        o6f o6fVar;
        Long lD;
        String strValueOf;
        o6f o6fVar2;
        Object acdVar2;
        if (la3Var instanceof y6f) {
            y6fVar = (y6f) la3Var;
            int i = y6fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                y6fVar.y = i - Integer.MIN_VALUE;
            } else {
                y6fVar = new y6f(this, la3Var);
            }
        } else {
            y6fVar = new y6f(this, la3Var);
        }
        Object obj = y6fVar.w;
        int i2 = y6fVar.y;
        try {
            if (i2 == 0) {
                d26.N(obj);
                z2 = z;
                y6fVar.v = z2;
                y6fVar.y = 1;
                objD0 = d0(this, str, null, y6fVar, 6);
                jc3 jc3Var = jc3.q;
                if (objD0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z3 = y6fVar.v;
                d26.N(obj);
                z2 = z3;
                objD0 = obj;
            }
            k3b k3bVar = (k3b) objD0;
            ArrayList arrayListZ0 = a7e.Z0((List) k3bVar.t, ((cte) k3bVar.q).t());
            gu3 gu3Var = gu3.a;
            ea8 ea8VarN = gu3.N();
            ArrayList arrayList = new ArrayList();
            int size = arrayListZ0.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                o9f o9fVar = (o9f) arrayListZ0.get(i3);
                Integer numI = o9fVar.i();
                if (numI != null) {
                    int iIntValue = numI.intValue();
                    Integer numC = o9fVar.c();
                    if (numC != null) {
                        int iIntValue2 = numC.intValue();
                        try {
                            String strB = o9fVar.b();
                            acdVar2 = strB != null ? ca8.b(ea8.Companion, xcg.t1(strB, 'T')) : null;
                        } catch (Throwable th) {
                            acdVar2 = new acd(th);
                        }
                        if (acdVar2 instanceof acd) {
                            acdVar2 = null;
                        }
                        ea8 ea8Var = (ea8) acdVar2;
                        if (ea8Var != null) {
                            o6fVar2 = new o6f(iIntValue, iIntValue2, ea8Var, o9fVar);
                        } else {
                            o6fVar2 = null;
                        }
                    } else {
                        o6fVar2 = null;
                    }
                } else {
                    o6fVar2 = null;
                }
                if (o6fVar2 != null) {
                    arrayList.add(o6fVar2);
                }
                i3 = i4;
            }
            if (z2) {
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    if (((o6f) obj2).a().compareTo(ea8VarN) > 0) {
                        arrayList2.add(obj2);
                    }
                }
                o6fVar = (o6f) ql2.c1(arrayList2, v76.y(new rne((byte) 27), new rne((byte) 28), new rne((byte) 29)));
            } else {
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayList.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    if (((o6f) obj3).a().compareTo(ea8VarN) <= 0) {
                        arrayList3.add(obj3);
                    }
                }
                o6fVar = (o6f) ql2.Y0(arrayList3, v76.y(new n6f((byte) 0), new n6f((byte) 1), new n6f((byte) 2)));
            }
            if (o6fVar == null || (lD = o6fVar.b().d().d()) == null || (strValueOf = String.valueOf(lD.longValue())) == null) {
                acdVar = null;
            } else {
                int iC = o6fVar.c();
                String strJ = o6fVar.b().j();
                String strA = strJ != null ? wl6.a(strJ) : null;
                ea8 ea8VarA = o6fVar.a();
                String strY = c6e.Y(yaf.v, o6fVar.b().e(), zaf.v);
                int iD = o6fVar.d();
                Integer numH = o6fVar.b().h();
                String strF = o6fVar.b().f();
                acdVar = new nx4(iC, strA, ea8VarA, strY, iD, strValueOf, numH, strF != null ? wl6.a(strF) : null, (Double) null, 768);
            }
        } catch (Throwable th2) {
            acdVar = new acd(th2);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA == null) {
            return acdVar;
        }
        if (thA instanceof CancellationException) {
            throw thA;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object V(gc5 gc5Var, la3 la3Var) {
        a7f a7fVar;
        if (la3Var instanceof a7f) {
            a7fVar = (a7f) la3Var;
            int i = a7fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a7fVar.x = i - Integer.MIN_VALUE;
            } else {
                a7fVar = new a7f(this, la3Var);
            }
        } else {
            a7fVar = new a7f(this, la3Var);
        }
        Object objK = a7fVar.v;
        int i2 = a7fVar.x;
        boolean z = false;
        if (i2 == 0) {
            d26.N(objK);
            if (!gc5Var.f()) {
                String strB = gc5Var.b();
                a7fVar.x = 1;
                objK = this.g.k(strB, a7fVar);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objK);
        cze czeVar = (cze) objK;
        if (czeVar != null && czeVar.H()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:106:0x0200  */
    /* JADX WARN: Code duplicated, block: B:108:0x0209  */
    /* JADX WARN: Code duplicated, block: B:109:0x0215  */
    /* JADX WARN: Code duplicated, block: B:111:0x021d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180 A[Catch: all -> 0x01ba, TryCatch #3 {all -> 0x01ba, blocks: (B:13:0x0033, B:78:0x016f, B:79:0x017a, B:81:0x0180, B:83:0x018c, B:86:0x01af, B:87:0x01b3), top: B:120:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x018c A[Catch: all -> 0x01ba, TryCatch #3 {all -> 0x01ba, blocks: (B:13:0x0033, B:78:0x016f, B:79:0x017a, B:81:0x0180, B:83:0x018c, B:86:0x01af, B:87:0x01b3), top: B:120:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:97:0x01cf  */
    public final Serializable Y(v2 v2Var, la3 la3Var) {
        g7f g7fVar;
        List listY1;
        v2 v2Var2;
        v2<gc5> v2Var3;
        List list;
        Map map;
        Object acdVar;
        Map map2;
        v2 v2Var4;
        Object acdVar2;
        Map map3;
        Map map4;
        Map map5;
        ArrayList arrayList;
        Integer numD;
        int iIntValue;
        k3b k3bVar;
        String str;
        Throwable thA;
        Object obj;
        ArrayList arrayList2;
        Integer numB;
        k3b k3bVar2;
        if (la3Var instanceof g7f) {
            g7fVar = (g7f) la3Var;
            int i = g7fVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                g7fVar.A = i - Integer.MIN_VALUE;
            } else {
                g7fVar = new g7f(this, la3Var);
            }
        } else {
            g7fVar = new g7f(this, la3Var);
        }
        Object objO = g7fVar.y;
        int i2 = g7fVar.A;
        np4 np4Var = np4.q;
        byte b = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(objO);
            for (Object obj2 : v2Var) {
                if (((gc5) obj2).f()) {
                    arrayListV.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayListV.size();
            byte b2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayListV.get(i3);
                i3++;
                Integer numD2 = ((gc5) obj3).d();
                if (numD2 != null) {
                    arrayList3.add(numD2);
                }
            }
            List listY2 = ql2.y1(ql2.C1(arrayList3));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : v2Var) {
                if (!((gc5) obj4).f()) {
                    arrayList4.add(obj4);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList4.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj5 = arrayList4.get(i4);
                i4++;
                Integer numD3 = ((gc5) obj5).d();
                if (numD3 != null) {
                    arrayList5.add(numD3);
                }
            }
            listY1 = ql2.y1(ql2.C1(arrayList5));
            if (listY2.isEmpty()) {
                v2Var3 = v2Var;
                list = listY1;
                map = np4Var;
                map5 = map;
                map4 = np4Var;
                if (!list.isEmpty()) {
                    try {
                        h7f h7fVar = new h7f(this, ja3Var, b);
                        g7fVar.v = v2Var3;
                        g7fVar.w = null;
                        g7fVar.x = map;
                        g7fVar.A = 2;
                        objO = ul8.o(list, 900, h7fVar, g7fVar);
                        if (objO != jc3Var) {
                            map2 = map;
                            v2Var4 = v2Var3;
                            arrayList2 = new ArrayList();
                            for (zre zreVar : (Iterable) objO) {
                                numB = zreVar.b();
                                if (numB != null) {
                                    k3bVar2 = new k3b(new Integer(numB.intValue()), new k3b(zreVar.a(), Boolean.valueOf(zreVar.c())));
                                } else {
                                    k3bVar2 = null;
                                }
                                if (k3bVar2 != null) {
                                    arrayList2.add(k3bVar2);
                                }
                            }
                            acdVar2 = jk8.b0(arrayList2);
                            map3 = map2;
                            v2Var3 = v2Var4;
                            thA = dcd.a(acdVar2);
                            if (thA == null) {
                                obj = acdVar2;
                            } else {
                                thA.getMessage();
                                obj = np4Var;
                            }
                            map5 = map3;
                            map4 = (Map) obj;
                        }
                    } catch (Throwable th) {
                        th = th;
                        map2 = map;
                        v2Var4 = v2Var3;
                        acdVar2 = new acd(th);
                        v2Var3 = v2Var4;
                        map3 = map2;
                    }
                }
                arrayList = new ArrayList(rl2.t0(v2Var3, 10));
                for (gc5 gc5VarA : v2Var3) {
                    numD = gc5VarA.d();
                    if (numD != null) {
                        iIntValue = numD.intValue();
                        if (gc5VarA.f()) {
                            str = (String) bjb.g(iIntValue, map5);
                            if (str != null) {
                                gc5VarA = gc5.a(gc5VarA, str, null, null, false, false, 1048574);
                            }
                        } else {
                            k3bVar = (k3b) bjb.g(iIntValue, map4);
                            if (k3bVar != null) {
                                gc5VarA = gc5.a(gc5VarA, (String) k3bVar.q, null, null, ((Boolean) k3bVar.t).booleanValue(), false, 1044478);
                            }
                        }
                    }
                    arrayList.add(gc5VarA);
                }
                return arrayList;
            }
            try {
                h7f h7fVar2 = new h7f(this, ja3Var, b2);
                v2Var2 = v2Var;
                try {
                    g7fVar.v = v2Var2;
                    g7fVar.w = listY1;
                    g7fVar.x = null;
                    g7fVar.A = 1;
                    objO = ul8.o(listY2, 900, h7fVar2, g7fVar);
                    if (objO != jc3Var) {
                        v2Var3 = v2Var2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    v2Var3 = v2Var2;
                    acdVar = new acd(th);
                }
            } catch (Throwable th3) {
                th = th3;
                v2Var2 = v2Var;
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map2 = g7fVar.x;
            v2Var4 = g7fVar.v;
            try {
                d26.N(objO);
                map2 = map2;
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    numB = zreVar.b();
                    if (numB != null) {
                        k3bVar2 = new k3b(new Integer(numB.intValue()), new k3b(zreVar.a(), Boolean.valueOf(zreVar.c())));
                    } else {
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        arrayList2.add(k3bVar2);
                    }
                }
                acdVar2 = jk8.b0(arrayList2);
                map3 = map2;
                v2Var3 = v2Var4;
            } catch (Throwable th4) {
                th = th4;
                acdVar2 = new acd(th);
                v2Var3 = v2Var4;
                map3 = map2;
            }
            thA = dcd.a(acdVar2);
            if (thA == null) {
                obj = acdVar2;
            } else {
                thA.getMessage();
                obj = np4Var;
            }
            map5 = map3;
            map4 = (Map) obj;
            arrayList = new ArrayList(rl2.t0(v2Var3, 10));
            while (r1.hasNext()) {
                numD = gc5VarA.d();
                if (numD != null) {
                    iIntValue = numD.intValue();
                    if (gc5VarA.f()) {
                        str = (String) bjb.g(iIntValue, map5);
                        if (str != null) {
                            gc5VarA = gc5.a(gc5VarA, str, null, null, false, false, 1048574);
                        }
                    } else {
                        k3bVar = (k3b) bjb.g(iIntValue, map4);
                        if (k3bVar != null) {
                            gc5VarA = gc5.a(gc5VarA, (String) k3bVar.q, null, null, ((Boolean) k3bVar.t).booleanValue(), false, 1044478);
                        }
                    }
                }
                arrayList.add(gc5VarA);
            }
            return arrayList;
        }
        listY1 = g7fVar.w;
        v2Var3 = g7fVar.v;
        try {
            d26.N(objO);
        } catch (Throwable th5) {
            th = th5;
            acdVar = new acd(th);
        }
        ArrayList arrayList6 = new ArrayList();
        for (du9 du9Var : (Iterable) objO) {
            Integer numB2 = du9Var.b();
            k3b k3bVar3 = numB2 != null ? new k3b(new Integer(numB2.intValue()), du9Var.a()) : null;
            if (k3bVar3 != null) {
                arrayList6.add(k3bVar3);
            }
        }
        acdVar = jk8.b0(arrayList6);
        Throwable thA2 = dcd.a(acdVar);
        Object obj6 = acdVar;
        if (thA2 != null) {
            thA2.getMessage();
            obj6 = np4Var;
        }
        List list2 = listY1;
        map = (Map) obj6;
        list = list2;
        map5 = map;
        map4 = np4Var;
        if (!list.isEmpty()) {
            h7f h7fVar3 = new h7f(this, ja3Var, b);
            g7fVar.v = v2Var3;
            g7fVar.w = null;
            g7fVar.x = map;
            g7fVar.A = 2;
            objO = ul8.o(list, 900, h7fVar3, g7fVar);
            if (objO != jc3Var) {
                map2 = map;
                v2Var4 = v2Var3;
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    numB = zreVar.b();
                    if (numB != null) {
                        k3bVar2 = new k3b(new Integer(numB.intValue()), new k3b(zreVar.a(), Boolean.valueOf(zreVar.c())));
                    } else {
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        arrayList2.add(k3bVar2);
                    }
                }
                acdVar2 = jk8.b0(arrayList2);
                map3 = map2;
                v2Var3 = v2Var4;
                thA = dcd.a(acdVar2);
                if (thA == null) {
                    obj = acdVar2;
                } else {
                    thA.getMessage();
                    obj = np4Var;
                }
                map5 = map3;
                map4 = (Map) obj;
            }
            return jc3Var;
        }
        arrayList = new ArrayList(rl2.t0(v2Var3, 10));
        while (r1.hasNext()) {
            numD = gc5VarA.d();
            if (numD != null) {
                iIntValue = numD.intValue();
                if (gc5VarA.f()) {
                    str = (String) bjb.g(iIntValue, map5);
                    if (str != null) {
                        gc5VarA = gc5.a(gc5VarA, str, null, null, false, false, 1048574);
                    }
                } else {
                    k3bVar = (k3b) bjb.g(iIntValue, map4);
                    if (k3bVar != null) {
                        gc5VarA = gc5.a(gc5VarA, (String) k3bVar.q, null, null, ((Boolean) k3bVar.t).booleanValue(), false, 1044478);
                    }
                }
            }
            arrayList.add(gc5VarA);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object a(la3 la3Var, String str, boolean z) {
        q7f q7fVar;
        if (la3Var instanceof q7f) {
            q7fVar = (q7f) la3Var;
            int i = q7fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                q7fVar.x = i - Integer.MIN_VALUE;
            } else {
                q7fVar = new q7f(this, la3Var);
            }
        } else {
            q7fVar = new q7f(this, la3Var);
        }
        Object objB = q7fVar.v;
        int i2 = q7fVar.x;
        if (i2 == 0) {
            d26.N(objB);
            Boolean boolValueOf = Boolean.valueOf(z);
            q7fVar.x = 1;
            objB = this.s.b(S(str), false, new hr(boolValueOf, this, str, null, (byte) 13), q7fVar);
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
        return ((k3b) objB).q;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (r12 != r10) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
    
        if (r12 != r10) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ef, code lost:
    
        if (r12 == r10) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a0(defpackage.la3 r12, defpackage.wh9 r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7f.a0(la3, wh9, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01be  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01db  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00dd, code lost:
    
        if (r3 != r2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0109, code lost:
    
        if (r3 != r2) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x012c, code lost:
    
        if (r3 != r2) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014e, code lost:
    
        if (r3 != r2) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0170, code lost:
    
        if (r3 != r2) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0192, code lost:
    
        if (r3 != r2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b3, code lost:
    
        if (r3 == r2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01b5, code lost:
    
        return r2;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.zs6 r19, java.lang.String r20, defpackage.x73 r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7f.b(zs6, java.lang.String, x73, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b0(int i, boolean z, la3 la3Var) {
        j7f j7fVar;
        if (la3Var instanceof j7f) {
            j7fVar = (j7f) la3Var;
            int i2 = j7fVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j7fVar.y = i2 - Integer.MIN_VALUE;
            } else {
                j7fVar = new j7f(this, la3Var);
            }
        } else {
            j7fVar = new j7f(this, la3Var);
        }
        j7f j7fVar2 = j7fVar;
        Object objE = j7fVar2.w;
        int i3 = j7fVar2.y;
        if (i3 == 0) {
            d26.N(objE);
            String strValueOf = String.valueOf(i);
            String str = z ? "movie" : "show";
            j7fVar2.v = z;
            j7fVar2.y = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "redirect?to=simkl", new ulb("tmdb", strValueOf, str, (byte) 1), new dff(bm2Var, (byte) 8), j7fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = j7fVar2.v;
            d26.N(objE);
        }
        z1d z1dVar = jlf.a;
        zlf zlfVarA = jlf.a(((pbd) objE).c.a("Location"));
        if (zlfVarA == null || zlfVarA.c() != z) {
            return null;
        }
        return new rad(zlfVarA.a(), zlfVarA.b());
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object c(String str, la3 la3Var) {
        m7f m7fVar;
        int i;
        qh9 qh9VarG;
        x73 x73Var;
        if (la3Var instanceof m7f) {
            m7fVar = (m7f) la3Var;
            int i2 = m7fVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m7fVar.x = i2 - Integer.MIN_VALUE;
            } else {
                m7fVar = new m7f(this, la3Var);
            }
        } else {
            m7fVar = new m7f(this, la3Var);
        }
        Object objC = m7fVar.v;
        int i3 = m7fVar.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i3 == 0) {
                d26.N(objC);
                m6f m6fVar = this.a;
                m7fVar.x = 1;
                objC = m6f.c(m6fVar, "all", str, m7fVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objC);
            }
            pbd pbdVar = (pbd) objC;
            if (!pbdVar.a()) {
                return mp4Var;
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4Var;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                lmf lmfVar = (lmf) it.next();
                String strB = lmfVar.b();
                if (strB == null) {
                    qh9VarG = null;
                } else {
                    int iHashCode = strB.hashCode();
                    if (iHashCode != -1068259517) {
                        if (iHashCode != 3714) {
                            if (iHashCode == 92962932 && strB.equals("anime")) {
                                x73Var = x73.u;
                                try {
                                    try {
                                        qh9VarG = this.d.g(lmfVar, x73Var);
                                    } catch (CancellationException e) {
                                        throw e;
                                    }
                                } catch (Exception e2) {
                                    leg.X0(this.q.a, null, "Simkl search/all: skipped an item without a usable id (" + e2.getMessage() + ")", false);
                                    qh9VarG = null;
                                }
                            } else {
                                qh9VarG = null;
                            }
                        } else if (strB.equals("tv")) {
                            x73Var = x73.t;
                            qh9VarG = this.d.g(lmfVar, x73Var);
                        } else {
                            qh9VarG = null;
                        }
                    } else if (strB.equals("movies")) {
                        x73Var = x73.q;
                        qh9VarG = this.d.g(lmfVar, x73Var);
                    } else {
                        qh9VarG = null;
                    }
                }
                if (qh9VarG != null) {
                    arrayList.add(qh9VarG);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qh9 qh9Var = (qh9) obj;
                if (hashSet.add(new k3b(qh9Var.a, qh9Var.b))) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (o9e unused) {
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c0(String str, String str2, gt5 gt5Var, la3 la3Var) {
        k7f k7fVar;
        shh shhVar;
        if (la3Var instanceof k7f) {
            k7fVar = (k7f) la3Var;
            int i = k7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                k7fVar.y = i - Integer.MIN_VALUE;
            } else {
                k7fVar = new k7f(this, la3Var);
            }
        } else {
            k7fVar = new k7f(this, la3Var);
        }
        Object objA = k7fVar.w;
        int i2 = k7fVar.y;
        try {
            if (i2 == 0) {
                d26.N(objA);
                zmh zmhVar = this.i;
                k7fVar.v = gt5Var;
                k7fVar.y = 1;
                objA = zmhVar.a(str, str2, k7fVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gt5Var = k7fVar.v;
                d26.N(objA);
            }
            pbd pbdVar = (pbd) objA;
            int i3 = pbdVar.a;
            if (pbdVar.a() && (shhVar = (shh) pbdVar.d) != null) {
                return (Integer) gt5Var.j(shhVar);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object e(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        v7f v7fVar;
        List listL;
        if (la3Var instanceof v7f) {
            v7fVar = (v7f) la3Var;
            int i = v7fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v7fVar.x = i - Integer.MIN_VALUE;
            } else {
                v7fVar = new v7f(this, la3Var);
            }
        } else {
            v7fVar = new v7f(this, la3Var);
        }
        Object obj = v7fVar.v;
        int i2 = v7fVar.x;
        String str2 = null;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                int iOrdinal = wh9Var.ordinal();
                Object obj2 = jc3.q;
                if (iOrdinal == 0) {
                    v7fVar.x = 1;
                    Object objP = p(v7fVar, str, z);
                    if (objP != obj2) {
                        obj = objP;
                        listL = ((nv9) obj).l();
                    }
                } else if (iOrdinal != 1) {
                    listL = mp4Var;
                } else {
                    v7fVar.x = 2;
                    Object objD0 = d0(this, str, null, v7fVar, 6);
                    if (objD0 != obj2) {
                        obj = objD0;
                        listL = ((cte) ((k3b) obj).q).s();
                    }
                }
                return obj2;
            }
            if (i2 == 1) {
                d26.N(obj);
                listL = ((nv9) obj).l();
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                listL = ((cte) ((k3b) obj).q).s();
            }
            ArrayList arrayList = new ArrayList(rl2.t0(listL, 10));
            Iterator it = listL.iterator();
            while (it.hasNext()) {
                arrayList.add(new ai9((String) it.next(), myi.q, str2, 124));
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e0(nv9 nv9Var, la3 la3Var) {
        t7f t7fVar;
        Integer numG0;
        nv9 nv9Var2;
        String strJ;
        if (la3Var instanceof t7f) {
            t7fVar = (t7f) la3Var;
            int i = t7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                t7fVar.y = i - Integer.MIN_VALUE;
            } else {
                t7fVar = new t7f(this, la3Var);
            }
        } else {
            t7fVar = new t7f(this, la3Var);
        }
        Object objC = t7fVar.w;
        int i2 = t7fVar.y;
        if (i2 == 0) {
            d26.N(objC);
            String str = (String) nv9Var.d().get(zs6.v);
            if (str != null && (numG0 = edg.G0(10, str)) != null) {
                hhi hhiVar = this.j;
                if (!hhiVar.i()) {
                    numG0 = null;
                }
                if (numG0 != null) {
                    int iIntValue = numG0.intValue();
                    t7fVar.v = nv9Var;
                    t7fVar.y = 1;
                    objC = hhiVar.c(iIntValue, t7fVar);
                    jc3 jc3Var = jc3.q;
                    if (objC == jc3Var) {
                        return jc3Var;
                    }
                    nv9Var2 = nv9Var;
                }
            }
            return nv9Var;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nv9 nv9Var3 = t7fVar.v;
        d26.N(objC);
        nv9Var2 = nv9Var3;
        c1a c1aVar = (c1a) objC;
        if (c1aVar == null) {
            return nv9Var2;
        }
        String strC = c1aVar.c();
        if (strC != null) {
            String str2 = (xcg.X0(strC) || strC.equals(nv9Var2.k())) ? null : strC;
            if (str2 != null) {
                String strC2 = nv9Var2.c();
                if (strC2 == null) {
                    strC2 = nv9Var2.k();
                }
                String str3 = strC2;
                String strA = c1aVar.a();
                if (strA == null) {
                    strA = nv9Var2.e();
                } else {
                    if (xcg.X0(strA)) {
                        strA = null;
                    }
                    if (strA == null) {
                        strA = nv9Var2.e();
                    }
                }
                String str4 = strA;
                String strB = c1aVar.b();
                if (strB == null) {
                    strJ = nv9Var2.j();
                } else {
                    strJ = xcg.X0(strB) ? null : strB;
                    if (strJ == null) {
                        strJ = nv9Var2.j();
                    }
                }
                return nv9.a(nv9Var2, null, str2, str4, null, null, null, null, null, null, null, null, null, null, strJ, str3, null, null, null, null, 267845621);
            }
        }
        String strA2 = c1aVar.a();
        if (strA2 == null) {
            strA2 = nv9Var2.e();
        } else {
            if (xcg.X0(strA2)) {
                strA2 = null;
            }
            if (strA2 == null) {
                strA2 = nv9Var2.e();
            }
        }
        String str5 = strA2;
        String strB2 = c1aVar.b();
        if (strB2 == null) {
            strJ = nv9Var2.j();
        } else {
            strJ = xcg.X0(strB2) ? null : strB2;
            if (strJ == null) {
                strJ = nv9Var2.j();
            }
        }
        return nv9.a(nv9Var2, null, null, str5, null, null, null, null, null, null, null, null, null, null, strJ, null, null, null, null, null, 268369911);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object f(x73 x73Var, ja3 ja3Var) {
        u6f u6fVar;
        if (ja3Var instanceof u6f) {
            u6fVar = (u6f) ja3Var;
            int i = u6fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u6fVar.x = i - Integer.MIN_VALUE;
            } else {
                u6fVar = new u6f(this, (la3) ja3Var);
            }
        } else {
            u6fVar = new u6f(this, (la3) ja3Var);
        }
        Object objT = u6fVar.v;
        int i2 = u6fVar.x;
        int i3 = 0;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(objT);
                u6fVar.x = 1;
                objT = T(x73Var, "month", false, u6fVar);
                Object obj = jc3.q;
                if (objT == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) objT).iterator();
            while (it.hasNext()) {
                List listC = ((fqf) it.next()).c();
                if (listC == null) {
                    listC = mp4Var;
                }
                vl2.x0(arrayList, listC);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (!xcg.X0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            List<String> listM1 = ql2.m1(ql2.y1(ql2.C1(arrayList2)));
            ArrayList arrayList3 = new ArrayList(rl2.t0(listM1, 10));
            for (String str : listM1) {
                arrayList3.add(new ha4(str, str));
            }
            return arrayList3;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f0(cte cteVar, la3 la3Var) {
        u7f u7fVar;
        Integer numG0;
        cte cteVar2;
        String strP;
        if (la3Var instanceof u7f) {
            u7fVar = (u7f) la3Var;
            int i = u7fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                u7fVar.y = i - Integer.MIN_VALUE;
            } else {
                u7fVar = new u7f(this, la3Var);
            }
        } else {
            u7fVar = new u7f(this, la3Var);
        }
        Object objG = u7fVar.w;
        int i2 = u7fVar.y;
        if (i2 == 0) {
            d26.N(objG);
            String str = (String) cteVar.f().get(zs6.v);
            if (str != null && (numG0 = edg.G0(10, str)) != null) {
                hhi hhiVar = this.j;
                if (!hhiVar.i()) {
                    numG0 = null;
                }
                if (numG0 != null) {
                    int iIntValue = numG0.intValue();
                    u7fVar.v = cteVar;
                    u7fVar.y = 1;
                    objG = hhiVar.g(iIntValue, u7fVar);
                    jc3 jc3Var = jc3.q;
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                    cteVar2 = cteVar;
                }
            }
            return cteVar;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        cte cteVar3 = u7fVar.v;
        d26.N(objG);
        cteVar2 = cteVar3;
        j1f j1fVar = (j1f) objG;
        if (j1fVar == null) {
            return cteVar2;
        }
        String strA = j1fVar.a();
        if (strA != null) {
            String str2 = (xcg.X0(strA) || strA.equals(cteVar2.q())) ? null : strA;
            if (str2 != null) {
                String strE = cteVar2.e();
                if (strE == null) {
                    strE = cteVar2.q();
                }
                String str3 = strE;
                String strB = j1fVar.b();
                if (strB == null) {
                    strB = cteVar2.j();
                } else {
                    if (xcg.X0(strB)) {
                        strB = null;
                    }
                    if (strB == null) {
                        strB = cteVar2.j();
                    }
                }
                String str4 = strB;
                String strC = j1fVar.c();
                if (strC == null) {
                    strP = cteVar2.p();
                } else {
                    strP = xcg.X0(strC) ? null : strC;
                    if (strP == null) {
                        strP = cteVar2.p();
                    }
                }
                return cte.a(cteVar2, null, str2, str4, null, null, null, null, null, null, null, null, null, null, null, null, null, strP, str3, null, null, null, null, -301989899, 31);
            }
        }
        String strB2 = j1fVar.b();
        if (strB2 == null) {
            strB2 = cteVar2.j();
        } else {
            if (xcg.X0(strB2)) {
                strB2 = null;
            }
            if (strB2 == null) {
                strB2 = cteVar2.j();
            }
        }
        String str5 = strB2;
        String strC2 = j1fVar.c();
        if (strC2 == null) {
            strP = cteVar2.p();
        } else {
            strP = xcg.X0(strC2) ? null : strC2;
            if (strP == null) {
                strP = cteVar2.p();
            }
        }
        return cte.a(cteVar2, null, null, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, strP, null, null, null, null, null, -33554441, 31);
    }

    @Override // defpackage.w73
    public final Object h(cte cteVar, pye pyeVar) {
        List list;
        Object objG;
        String strS = S(cteVar.d());
        strS.getClass();
        k3b k3bVar = (k3b) this.s.a(strS);
        return (k3bVar == null || (list = (List) k3bVar.t) == null || (objG = ((kgf) this.p.getValue()).g(cteVar, list, pyeVar)) != jc3.q) ? woi.a : objG;
    }

    @Override // defpackage.w73
    public final boolean k(ty1 ty1Var) {
        wv0 wv0Var = wv0.v;
        Set set = gw0.b;
        return this.e.b(wv0Var, ty1Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object m(zb4 zb4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        x6f x6fVar;
        List listK;
        if (ja3Var instanceof x6f) {
            x6fVar = (x6f) ja3Var;
            int i2 = x6fVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x6fVar.A = i2 - Integer.MIN_VALUE;
            } else {
                x6fVar = new x6f(this, (la3) ja3Var);
            }
        } else {
            x6fVar = new x6f(this, (la3) ja3Var);
        }
        Object objT = x6fVar.y;
        int i3 = x6fVar.A;
        x73 x73Var = x73.t;
        if (i3 == 0) {
            d26.N(objT);
            String str = ga4Var.d;
            x6fVar.v = zb4Var;
            x6fVar.w = ga4Var;
            x6fVar.x = i;
            x6fVar.A = 1;
            objT = T(x73Var, str, z, x6fVar);
            Object obj = jc3.q;
            if (objT == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = x6fVar.x;
            ga4Var = x6fVar.w;
            zb4Var = x6fVar.v;
            d26.N(objT);
        }
        List list = (List) objT;
        gu3 gu3Var = gu3.a;
        long epochDay = gu3.N().q.toEpochDay();
        int iOrdinal = zb4Var.ordinal();
        if (iOrdinal == 0) {
            bgd.Y(list);
            listK = list;
        } else if (iOrdinal == 2) {
            listK = bgd.k(list);
        } else if (iOrdinal != 7) {
            switch (iOrdinal) {
                case 9:
                    listK = bgd.X(list);
                    break;
                case 10:
                    listK = bgd.B(epochDay, list);
                    break;
                case 11:
                    listK = bgd.x(list);
                    break;
                case 12:
                    listK = bgd.E(list);
                    break;
                default:
                    return new o73(mp4.q, null);
            }
        } else {
            listK = bgd.G(list);
        }
        List listR = R(listK, list, ga4Var);
        ArrayList arrayList = new ArrayList(rl2.t0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.i((fqf) it.next(), x73Var));
        }
        return W(i, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object n(x73 x73Var, ja3 ja3Var) {
        w6f w6fVar;
        if (ja3Var instanceof w6f) {
            w6fVar = (w6f) ja3Var;
            int i = w6fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w6fVar.x = i - Integer.MIN_VALUE;
            } else {
                w6fVar = new w6f(this, (la3) ja3Var);
            }
        } else {
            w6fVar = new w6f(this, (la3) ja3Var);
        }
        Object objT = w6fVar.v;
        int i2 = w6fVar.x;
        try {
            if (i2 == 0) {
                d26.N(objT);
                w6fVar.x = 1;
                objT = T(x73Var, "month", false, w6fVar);
                Object obj = jc3.q;
                if (objT == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) objT).iterator();
            while (it.hasNext()) {
                String strE = ((fqf) it.next()).e();
                if (strE == null || xcg.X0(strE)) {
                    strE = null;
                }
                if (strE != null) {
                    arrayList.add(strE);
                }
            }
            List<String> listM1 = ql2.m1(ql2.y1(ql2.C1(arrayList)));
            ArrayList arrayList2 = new ArrayList(rl2.t0(listM1, 10));
            for (String str : listM1) {
                arrayList2.add(new oa4(str.hashCode(), str, null));
            }
            return arrayList2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4.q;
        }
    }

    @Override // defpackage.w73
    public final Object o(String str, wh9 wh9Var, ja3 ja3Var) {
        return mp4.q;
    }

    @Override // defpackage.w73
    public final Object p(la3 la3Var, String str, boolean z) {
        return this.r.b(S(str), false, new d09(z, this, str, null), la3Var);
    }

    @Override // defpackage.w73
    public final wv0 q() {
        return wv0.v;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0262  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0282  */
    /* JADX WARN: Code duplicated, block: B:109:0x0289  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:133:0x032e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0343  */
    /* JADX WARN: Code duplicated, block: B:149:0x036e  */
    /* JADX WARN: Code duplicated, block: B:165:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:69:0x0193  */
    /* JADX WARN: Code duplicated, block: B:70:0x019e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0213  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0222  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0233  */
    /* JADX WARN: Code duplicated, block: B:99:0x0245  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w73
    public final Object r(int i, la3 la3Var, Integer num, String str) {
        o7f o7fVar;
        Integer numG0;
        String str2;
        int i2;
        Object obj;
        cte cteVar;
        Object next;
        Integer num2;
        d0e d0eVar;
        String str3;
        cte cteVar2;
        int i3;
        Integer num3;
        List<o9f> list;
        Map map;
        List list2;
        String str4;
        d0e d0eVar2;
        ArrayList arrayList;
        Iterator it;
        Integer num4;
        int iIntValue;
        int i4;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet;
        int size;
        int i5;
        ArrayList arrayList3;
        int size2;
        int i6;
        ArrayList arrayList4;
        String str5;
        Map map2;
        ArrayList arrayList5;
        String str6;
        List list3;
        LinkedHashSet linkedHashSet2;
        int iIntValue2;
        String strJ;
        String strA;
        cte cteVar3;
        Object acdVar;
        Long lD;
        String strN;
        String strF;
        String strA2;
        String strB;
        o9f o9fVar;
        Integer num5;
        Integer numC;
        int i7;
        Integer numC2;
        ArrayList arrayList6;
        Iterator it2;
        ea8 ea8VarX;
        if (la3Var instanceof o7f) {
            o7fVar = (o7f) la3Var;
            int i8 = o7fVar.H;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                o7fVar.H = i8 - Integer.MIN_VALUE;
            } else {
                o7fVar = new o7f(this, la3Var);
            }
        } else {
            o7fVar = new o7f(this, la3Var);
        }
        o7f o7fVar2 = o7fVar;
        Object objE = o7fVar2.F;
        int i9 = o7fVar2.H;
        boolean z = true;
        jc3 jc3Var = jc3.q;
        if (i9 == 0) {
            d26.N(objE);
            o7fVar2.v = str;
            numG0 = num;
            o7fVar2.w = numG0;
            o7fVar2.E = i;
            o7fVar2.H = 1;
            Object objD0 = d0(this, str, null, o7fVar2, 6);
            if (objD0 != jc3Var) {
                str2 = str;
                i2 = i;
                obj = objD0;
            }
            return jc3Var;
        }
        if (i9 == 1) {
            i2 = o7fVar2.E;
            Integer num6 = o7fVar2.w;
            str2 = o7fVar2.v;
            d26.N(objE);
            obj = objE;
            numG0 = num6;
        } else {
            if (i9 == 2) {
                i2 = o7fVar2.E;
                num2 = o7fVar2.A;
                list2 = o7fVar2.z;
                d0eVar2 = o7fVar2.y;
                cteVar = o7fVar2.x;
                str4 = o7fVar2.v;
                d26.N(objE);
                i3 = i2;
                d0eVar = d0eVar2;
                cteVar2 = cteVar;
                map = (Map) objE;
                num3 = num2;
                list = list2;
                str3 = str4;
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    numC2 = ((o9f) it.next()).c();
                    if (numC2 != null) {
                        arrayList.add(numC2);
                    }
                }
                num4 = (Integer) ql2.U0(arrayList);
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = 0;
                }
                i4 = iIntValue + 1;
                arrayList2 = new ArrayList(rl2.t0(list, 10));
                for (o9f o9fVar2 : list) {
                    numC = o9fVar2.c();
                    if (numC != null) {
                        int iIntValue3 = numC.intValue();
                        i7 = i4;
                        i4 = iIntValue3;
                    } else {
                        i7 = i4 + 1;
                    }
                    arrayList2.add(new k3b(o9fVar2, Integer.valueOf(i4)));
                    i4 = i7;
                }
                linkedHashSet = new LinkedHashSet();
                size = arrayList2.size();
                i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    k3b k3bVar = (k3b) obj2;
                    o9fVar = (o9f) k3bVar.q;
                    int i10 = size;
                    num5 = new Integer(((Number) k3bVar.t).intValue());
                    if (o9fVar.c() == null) {
                        num5 = null;
                    }
                    if (num5 != null) {
                        linkedHashSet.add(num5);
                    }
                    size = i10;
                }
                arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                size2 = arrayList2.size();
                i6 = 0;
                while (i6 < size2) {
                    int i11 = i6 + 1;
                    k3b k3bVar2 = (k3b) arrayList2.get(i6);
                    o9f o9fVar3 = (o9f) k3bVar2.q;
                    iIntValue2 = ((Number) k3bVar2.t).intValue();
                    strJ = o9fVar3.j();
                    if (strJ != null) {
                        strA = wl6.a(strJ);
                    } else {
                        strA = null;
                    }
                    try {
                        strB = o9fVar3.b();
                        if (strB != null) {
                            cteVar3 = cteVar2;
                            try {
                                acdVar = ca8.b(ea8.Companion, xcg.t1(strB, 'T'));
                            } catch (Throwable th) {
                                th = th;
                                acdVar = new acd(th);
                            }
                        } else {
                            cteVar3 = cteVar2;
                            acdVar = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cteVar3 = cteVar2;
                    }
                    if (acdVar instanceof acd) {
                        acdVar = null;
                    }
                    ea8 ea8Var = (ea8) acdVar;
                    ArrayList arrayList7 = arrayList2;
                    String strY = c6e.Y(yaf.v, o9fVar3.e(), zaf.v);
                    lD = o9fVar3.d().d();
                    if (lD != null || (strN = String.valueOf(lD.longValue())) == null) {
                        strN = lra.n(i3, iIntValue2, str3, ":s", ":e");
                    }
                    String str7 = strN;
                    Integer numH = o9fVar3.h();
                    strF = o9fVar3.f();
                    if (strF != null) {
                        strA2 = wl6.a(strF);
                    } else {
                        strA2 = null;
                    }
                    arrayList3.add(new nx4(iIntValue2, strA, ea8Var, strY, i3, str7, numH, strA2, (Double) null, 768));
                    cteVar2 = cteVar3;
                    arrayList2 = arrayList7;
                    i6 = i11;
                }
                cte cteVar4 = cteVar2;
                if (map == null && !map.isEmpty()) {
                    ff9 ff9Var = (ff9) this.o.getValue();
                    Boolean boolValueOf = Boolean.valueOf(cteVar4.t());
                    o7fVar2.v = str3;
                    str5 = null;
                    o7fVar2.w = null;
                    o7fVar2.x = null;
                    o7fVar2.y = d0eVar;
                    o7fVar2.z = list;
                    o7fVar2.A = null;
                    o7fVar2.B = map;
                    o7fVar2.C = linkedHashSet;
                    o7fVar2.D = arrayList3;
                    o7fVar2.E = i3;
                    o7fVar2.H = 3;
                    if (ff9Var.h(str3, i3, arrayList3, num3, boolValueOf, o7fVar2) != jc3Var) {
                        map2 = map;
                        arrayList5 = arrayList3;
                        str6 = str3;
                        list3 = list;
                        linkedHashSet2 = linkedHashSet;
                    }
                    return jc3Var;
                }
                arrayList4 = arrayList3;
                String strG = d0eVar.g();
                arrayList6 = new ArrayList();
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ea8VarX = X(((o9f) it2.next()).b());
                    if (ea8VarX != null) {
                        arrayList6.add(ea8VarX);
                    }
                }
                return new sud(str3, i3, (String) null, (String) null, strG, arrayList4, (Integer) null, (String) null, (ea8) ql2.Z0(arrayList6), 704);
            }
            if (i9 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i12 = o7fVar2.E;
            arrayList5 = o7fVar2.D;
            linkedHashSet2 = o7fVar2.C;
            map2 = o7fVar2.B;
            list3 = o7fVar2.z;
            d0e d0eVar3 = o7fVar2.y;
            str6 = o7fVar2.v;
            d26.N(objE);
            d0eVar = d0eVar3;
            i3 = i12;
            str5 = null;
        }
        ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList5, 10));
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList5.get(i13);
            i13++;
            nx4 nx4VarA = (nx4) obj3;
            qx4 qx4Var = (qx4) bjb.g(nx4VarA.d(), map2);
            if (qx4Var != null) {
                qx4 qx4Var2 = qx4Var;
                if (!linkedHashSet2.contains(new Integer(nx4VarA.d()))) {
                    qx4Var2 = str5;
                }
                if (qx4Var2 != 0) {
                    String strA3 = qx4Var2.a();
                    if (strA3 == null) {
                        strA3 = nx4VarA.g();
                    } else {
                        if (xcg.X0(strA3)) {
                            strA3 = str5;
                        }
                        if (strA3 == null) {
                            strA3 = nx4VarA.g();
                        }
                    }
                    String strB2 = qx4Var2.b();
                    if (strB2 == null) {
                        strB2 = nx4VarA.e();
                    } else {
                        if (xcg.X0(strB2)) {
                            strB2 = str5;
                        }
                        if (strB2 == null) {
                            strB2 = nx4VarA.e();
                        }
                    }
                    nx4VarA = nx4.a(nx4VarA, strA3, strB2, null, null, 893);
                }
            }
            arrayList8.add(nx4VarA);
        }
        list = list3;
        str3 = str6;
        arrayList4 = arrayList8;
        String strG2 = d0eVar.g();
        arrayList6 = new ArrayList();
        it2 = list.iterator();
        while (it2.hasNext()) {
            ea8VarX = X(((o9f) it2.next()).b());
            if (ea8VarX != null) {
                arrayList6.add(ea8VarX);
            }
        }
        return new sud(str3, i3, (String) null, (String) null, strG2, arrayList4, (Integer) null, (String) null, (ea8) ql2.Z0(arrayList6), 704);
        k3b k3bVar3 = (k3b) obj;
        cteVar = (cte) k3bVar3.q;
        List list4 = (List) k3bVar3.t;
        Iterator it3 = cteVar.n().iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            boolean z2 = z;
            if (((d0e) next).h() == i2) {
                break;
            }
            z = z2;
        }
        d0e d0eVar4 = (d0e) next;
        if (d0eVar4 == null) {
            throw new IllegalStateException(("Simkl show " + str2 + " has no season " + i2).toString());
        }
        ArrayList arrayListZ0 = a7e.Z0(list4, cteVar.t());
        ArrayList arrayList9 = new ArrayList();
        int size4 = arrayListZ0.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj4 = arrayListZ0.get(i14);
            i14++;
            Integer numI = ((o9f) obj4).i();
            if (numI != null && numI.intValue() == i2) {
                arrayList9.add(obj4);
            }
        }
        if (numG0 != null) {
            num2 = numG0;
        } else {
            String str8 = (String) cteVar.f().get(zs6.v);
            if (str8 != null) {
                numG0 = edg.G0(10, str8);
                num2 = numG0;
            } else {
                num2 = null;
            }
        }
        if (!cteVar.t() && num2 != null) {
            hhi hhiVar = this.j;
            if (hhiVar.i()) {
                int iIntValue4 = num2.intValue();
                o7fVar2.v = str2;
                o7fVar2.w = null;
                o7fVar2.x = cteVar;
                o7fVar2.y = d0eVar4;
                o7fVar2.z = arrayList9;
                o7fVar2.A = num2;
                o7fVar2.E = i2;
                o7fVar2.H = 2;
                objE = hhiVar.e(iIntValue4, i2, o7fVar2);
                if (objE != jc3Var) {
                    list2 = arrayList9;
                    str4 = str2;
                    d0eVar2 = d0eVar4;
                    i3 = i2;
                    d0eVar = d0eVar2;
                    cteVar2 = cteVar;
                    map = (Map) objE;
                    num3 = num2;
                    list = list2;
                    str3 = str4;
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        numC2 = ((o9f) it.next()).c();
                        if (numC2 != null) {
                            arrayList.add(numC2);
                        }
                    }
                    num4 = (Integer) ql2.U0(arrayList);
                    if (num4 != null) {
                        iIntValue = num4.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    i4 = iIntValue + 1;
                    arrayList2 = new ArrayList(rl2.t0(list, 10));
                    while (r9.hasNext()) {
                        numC = o9fVar2.c();
                        if (numC != null) {
                            int iIntValue5 = numC.intValue();
                            i7 = i4;
                            i4 = iIntValue5;
                        } else {
                            i7 = i4 + 1;
                        }
                        arrayList2.add(new k3b(o9fVar2, Integer.valueOf(i4)));
                        i4 = i7;
                    }
                    linkedHashSet = new LinkedHashSet();
                    size = arrayList2.size();
                    i5 = 0;
                    while (i5 < size) {
                        Object obj5 = arrayList2.get(i5);
                        i5++;
                        k3b k3bVar4 = (k3b) obj5;
                        o9fVar = (o9f) k3bVar4.q;
                        int i15 = size;
                        num5 = new Integer(((Number) k3bVar4.t).intValue());
                        if (o9fVar.c() == null) {
                            num5 = null;
                        }
                        if (num5 != null) {
                            linkedHashSet.add(num5);
                        }
                        size = i15;
                    }
                    arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                    size2 = arrayList2.size();
                    i6 = 0;
                    while (i6 < size2) {
                        int i16 = i6 + 1;
                        k3b k3bVar5 = (k3b) arrayList2.get(i6);
                        o9f o9fVar4 = (o9f) k3bVar5.q;
                        iIntValue2 = ((Number) k3bVar5.t).intValue();
                        strJ = o9fVar4.j();
                        if (strJ != null) {
                            strA = wl6.a(strJ);
                        } else {
                            strA = null;
                        }
                        strB = o9fVar4.b();
                        if (strB != null) {
                            cteVar3 = cteVar2;
                            acdVar = ca8.b(ea8.Companion, xcg.t1(strB, 'T'));
                        } else {
                            cteVar3 = cteVar2;
                            acdVar = null;
                        }
                        if (acdVar instanceof acd) {
                            acdVar = null;
                        }
                        ea8 ea8Var2 = (ea8) acdVar;
                        ArrayList arrayList10 = arrayList2;
                        String strY2 = c6e.Y(yaf.v, o9fVar4.e(), zaf.v);
                        lD = o9fVar4.d().d();
                        if (lD != null) {
                            strN = lra.n(i3, iIntValue2, str3, ":s", ":e");
                        } else {
                            strN = lra.n(i3, iIntValue2, str3, ":s", ":e");
                        }
                        String str9 = strN;
                        Integer numH2 = o9fVar4.h();
                        strF = o9fVar4.f();
                        if (strF != null) {
                            strA2 = wl6.a(strF);
                        } else {
                            strA2 = null;
                        }
                        arrayList3.add(new nx4(iIntValue2, strA, ea8Var2, strY2, i3, str9, numH2, strA2, (Double) null, 768));
                        cteVar2 = cteVar3;
                        arrayList2 = arrayList10;
                        i6 = i16;
                    }
                    cte cteVar5 = cteVar2;
                    if (map == null) {
                    }
                    arrayList4 = arrayList3;
                    String strG3 = d0eVar.g();
                    arrayList6 = new ArrayList();
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        ea8VarX = X(((o9f) it2.next()).b());
                        if (ea8VarX != null) {
                            arrayList6.add(ea8VarX);
                        }
                    }
                    return new sud(str3, i3, (String) null, (String) null, strG3, arrayList4, (Integer) null, (String) null, (ea8) ql2.Z0(arrayList6), 704);
                }
            }
            return jc3Var;
        }
        d0eVar = d0eVar4;
        str3 = str2;
        cteVar2 = cteVar;
        i3 = i2;
        num3 = num2;
        list = arrayList9;
        map = null;
        arrayList = new ArrayList();
        it = list.iterator();
        while (it.hasNext()) {
            numC2 = ((o9f) it.next()).c();
            if (numC2 != null) {
                arrayList.add(numC2);
            }
        }
        num4 = (Integer) ql2.U0(arrayList);
        if (num4 != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        i4 = iIntValue + 1;
        arrayList2 = new ArrayList(rl2.t0(list, 10));
        while (r9.hasNext()) {
            numC = o9fVar2.c();
            if (numC != null) {
                int iIntValue6 = numC.intValue();
                i7 = i4;
                i4 = iIntValue6;
            } else {
                i7 = i4 + 1;
            }
            arrayList2.add(new k3b(o9fVar2, Integer.valueOf(i4)));
            i4 = i7;
        }
        linkedHashSet = new LinkedHashSet();
        size = arrayList2.size();
        i5 = 0;
        while (i5 < size) {
            Object obj6 = arrayList2.get(i5);
            i5++;
            k3b k3bVar6 = (k3b) obj6;
            o9fVar = (o9f) k3bVar6.q;
            int i17 = size;
            num5 = new Integer(((Number) k3bVar6.t).intValue());
            if (o9fVar.c() == null) {
                num5 = null;
            }
            if (num5 != null) {
                linkedHashSet.add(num5);
            }
            size = i17;
        }
        arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        size2 = arrayList2.size();
        i6 = 0;
        while (i6 < size2) {
            int i18 = i6 + 1;
            k3b k3bVar7 = (k3b) arrayList2.get(i6);
            o9f o9fVar5 = (o9f) k3bVar7.q;
            iIntValue2 = ((Number) k3bVar7.t).intValue();
            strJ = o9fVar5.j();
            if (strJ != null) {
                strA = wl6.a(strJ);
            } else {
                strA = null;
            }
            strB = o9fVar5.b();
            if (strB != null) {
                cteVar3 = cteVar2;
                acdVar = ca8.b(ea8.Companion, xcg.t1(strB, 'T'));
            } else {
                cteVar3 = cteVar2;
                acdVar = null;
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            ea8 ea8Var3 = (ea8) acdVar;
            ArrayList arrayList11 = arrayList2;
            String strY3 = c6e.Y(yaf.v, o9fVar5.e(), zaf.v);
            lD = o9fVar5.d().d();
            if (lD != null) {
                strN = lra.n(i3, iIntValue2, str3, ":s", ":e");
            } else {
                strN = lra.n(i3, iIntValue2, str3, ":s", ":e");
            }
            String str10 = strN;
            Integer numH3 = o9fVar5.h();
            strF = o9fVar5.f();
            if (strF != null) {
                strA2 = wl6.a(strF);
            } else {
                strA2 = null;
            }
            arrayList3.add(new nx4(iIntValue2, strA, ea8Var3, strY3, i3, str10, numH3, strA2, (Double) null, 768));
            cteVar2 = cteVar3;
            arrayList2 = arrayList11;
            i6 = i18;
        }
        cte cteVar6 = cteVar2;
        if (map == null) {
        }
        arrayList4 = arrayList3;
        String strG4 = d0eVar.g();
        arrayList6 = new ArrayList();
        it2 = list.iterator();
        while (it2.hasNext()) {
            ea8VarX = X(((o9f) it2.next()).b());
            if (ea8VarX != null) {
                arrayList6.add(ea8VarX);
            }
        }
        return new sud(str3, i3, (String) null, (String) null, strG4, arrayList4, (Integer) null, (String) null, (ea8) ql2.Z0(arrayList6), 704);
    }

    @Override // defpackage.w73
    public final Object s(la3 la3Var, wh9 wh9Var, String str) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object u(e84 e84Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        t6f t6fVar;
        List listK;
        if (ja3Var instanceof t6f) {
            t6fVar = (t6f) ja3Var;
            int i2 = t6fVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t6fVar.A = i2 - Integer.MIN_VALUE;
            } else {
                t6fVar = new t6f(this, (la3) ja3Var);
            }
        } else {
            t6fVar = new t6f(this, (la3) ja3Var);
        }
        Object objT = t6fVar.y;
        int i3 = t6fVar.A;
        x73 x73Var = x73.u;
        if (i3 == 0) {
            d26.N(objT);
            String str = ga4Var.d;
            t6fVar.v = e84Var;
            t6fVar.w = ga4Var;
            t6fVar.x = i;
            t6fVar.A = 1;
            objT = T(x73Var, str, z, t6fVar);
            Object obj = jc3.q;
            if (objT == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = t6fVar.x;
            ga4Var = t6fVar.w;
            e84Var = t6fVar.v;
            d26.N(objT);
        }
        List list = (List) objT;
        gu3 gu3Var = gu3.a;
        long epochDay = gu3.N().q.toEpochDay();
        switch (e84Var.ordinal()) {
            case 0:
                bgd.Y(list);
                listK = list;
                break;
            case 1:
                listK = bgd.k(list);
                break;
            case 2:
                listK = bgd.G(list);
                break;
            case 3:
                listK = bgd.X(list);
                break;
            case 4:
                listK = bgd.B(epochDay, list);
                break;
            case 5:
                listK = bgd.x(list);
                break;
            case 6:
                listK = bgd.j("movie", list);
                break;
            case 7:
                listK = bgd.j("ova", list);
                break;
            default:
                qp3.c();
                return null;
        }
        List listR = R(listK, list, ga4Var);
        ArrayList arrayList = new ArrayList(rl2.t0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.i((fqf) it.next(), x73Var));
        }
        return W(i, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object y(String str, la3 la3Var) {
        b7f b7fVar;
        tkh tkhVar;
        if (la3Var instanceof b7f) {
            b7fVar = (b7f) la3Var;
            int i = b7fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7fVar.x = i - Integer.MIN_VALUE;
            } else {
                b7fVar = new b7f(this, la3Var);
            }
        } else {
            b7fVar = new b7f(this, la3Var);
        }
        Object objH = b7fVar.v;
        int i2 = b7fVar.x;
        try {
            if (i2 == 0) {
                d26.N(objH);
                Integer numH0 = edg.H0(str);
                if (numH0 != null) {
                    int iIntValue = numH0.intValue();
                    zmh zmhVar = this.i;
                    String strK = this.j.k();
                    b7fVar.x = 1;
                    objH = zmhVar.h(iIntValue, b7fVar, strK, "external_ids");
                    jc3 jc3Var = jc3.q;
                    if (objH == jc3Var) {
                        return jc3Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objH);
            pbd pbdVar = (pbd) objH;
            if (pbdVar.a() && (tkhVar = (tkh) pbdVar.d) != null) {
                return h7e.f0(tkhVar);
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }
}
