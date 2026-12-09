package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class lyj implements u4d {
    public static final Map h = jk8.S(new k3b("title", "title"), new k3b("released", "release_date"), new k3b("runtime", "runtime"), new k3b("popularity", "popularity"), new k3b("votes", "votes"), new k3b("percentage", "avg_rating"));
    public static final Map i = jk8.S(new k3b("rank", "editor_rank"), new k3b("added", "added"), new k3b("title", "title"), new k3b("released", "release_date"), new k3b("runtime", "runtime"), new k3b("popularity", "popularity"), new k3b("votes", "votes"), new k3b("percentage", "rating"));
    public static final Map j = jk8.S(new k3b("movie", "movies"), new k3b("show", "shows"), new k3b("season", "seasons"), new k3b("episode", "episodes"), new k3b("person", "people"));
    public final rcj a;
    public final erj b;
    public final ya8 c;
    public final am5 d;
    public final cpe e;
    public final ef8 f;
    public final Set g;

    public lyj(rcj rcjVar, erj erjVar, ya8 ya8Var, am5 am5Var, cpe cpeVar) {
        rcjVar.getClass();
        erjVar.getClass();
        ya8Var.getClass();
        am5Var.getClass();
        cpeVar.getClass();
        this.a = rcjVar;
        this.b = erjVar;
        this.c = ya8Var;
        this.d = am5Var;
        this.e = cpeVar;
        this.f = new ef8("WetrakrListDetailSrc");
        this.g = i.keySet();
    }

    public static Long e(String str) {
        String string = xcg.y1(xcg.s1('/', str, str)).toString();
        if (!edg.E0(string, "collection:", false)) {
            string = null;
        }
        if (string != null) {
            return edg.I0(10, xcg.f1(string, "collection:"));
        }
        return null;
    }

    public static pz7 k(qh9 qh9Var) {
        String str = qh9Var.a;
        wh9 wh9Var = qh9Var.b;
        String str2 = qh9Var.c;
        Integer num = qh9Var.d;
        String str3 = qh9Var.f;
        String str4 = qh9Var.g;
        String str5 = qh9Var.e;
        String str6 = qh9Var.m;
        Map map = qh9Var.j;
        String str7 = (String) map.get(zs6.u);
        String str8 = (String) map.get(zs6.v);
        Integer numG0 = str8 != null ? edg.G0(10, str8) : null;
        String str9 = (String) map.get(zs6.w);
        return new pz7(str, wh9Var, false, str2, num, str3, str4, str5, null, str6, null, null, null, null, str7, numG0, null, str9 != null ? edg.G0(10, str9) : null, null, null, null, null, null, 8207364);
    }

    public static pz7 l(xrj xrjVar) {
        return new pz7(xrjVar.b, xrjVar.a, false, xrjVar.c, xrjVar.d, xrjVar.e, null, xrjVar.f, null, xrjVar.g, Long.valueOf(xrjVar.p), xrjVar.q, null, null, xrjVar.i, xrjVar.h, null, xrjVar.j, xrjVar.k, xrjVar.l, xrjVar.m, null, xrjVar.n, 2175044);
    }

    public static e28 m(xcj xcjVar, long j2) {
        String strM = tb2.m("collection:", j2);
        String str = xcjVar.b;
        adj adjVar = xcjVar.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = xcjVar.c;
        String str4 = (str3 == null || xcg.X0(str3)) ? null : str3;
        List list = adjVar != null ? adjVar.a : null;
        List list2 = mp4.q;
        if (list == null) {
            list = list2;
        }
        int size = list.size();
        List list3 = adjVar != null ? adjVar.b : null;
        if (list3 != null) {
            list2 = list3;
        }
        return new e28(null, strM, null, str2, str4, null, null, list2.size() + size, false, true, null, null, false, null, null, null, 0, 0, false, false, null, null, false, false, 33239040);
    }

    public static e28 n(kmj kmjVar, long j2) {
        qmj qmjVar;
        Integer num;
        qmj qmjVar2;
        Integer num2;
        voj vojVar;
        String str;
        Long l;
        yoj yojVar;
        String strValueOf = String.valueOf(j2);
        String strValueOf2 = String.valueOf(j2);
        String str2 = kmjVar.b;
        tmj tmjVar = kmjVar.s;
        soj sojVar = kmjVar.r;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = kmjVar.c;
        String strConcat = null;
        if (str3 == null || xcg.X0(str3)) {
            str3 = null;
        }
        String str4 = kmjVar.d;
        String strI = wnj.i(j2);
        Integer num3 = kmjVar.h;
        int iIntValue = 0;
        int iIntValue2 = num3 != null ? num3.intValue() : 0;
        String str5 = (sojVar == null || (yojVar = sojVar.b) == null) ? null : yojVar.a;
        String strValueOf3 = (sojVar == null || (l = sojVar.a) == null) ? null : String.valueOf(l.longValue());
        if (sojVar != null && (vojVar = sojVar.c) != null && (str = vojVar.a) != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                strConcat = "https://api.wetrakr.com/uploads/avatars/".concat(str);
            }
        }
        String str6 = kmjVar.t;
        String str7 = kmjVar.u;
        int iIntValue3 = (tmjVar == null || (qmjVar2 = tmjVar.a) == null || (num2 = qmjVar2.a) == null) ? 0 : num2.intValue();
        if (tmjVar != null && (qmjVar = tmjVar.a) != null && (num = qmjVar.b) != null) {
            iIntValue = num.intValue();
        }
        int i2 = iIntValue;
        Boolean bool = kmjVar.e;
        return new e28(null, strValueOf, strValueOf2, str2, str3, str4, strI, iIntValue2, false, false, str5, strConcat, false, strValueOf3, str6, str7, iIntValue3, i2, bool != null ? bool.booleanValue() : true, false, kmjVar.f, kmjVar.g, false, false, 63443456);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    public static e28 o(kmj kmjVar, long j2) {
        j38 j38Var;
        String str;
        String str2;
        String str3;
        String str4;
        String strP;
        zhj zhjVar;
        String str5;
        e28 e28VarN = n(kmjVar, j2);
        whj whjVar = kmjVar.n;
        if (whjVar != null) {
            fij fijVar = whjVar.a;
            String str6 = fijVar != null ? fijVar.a : null;
            if (fijVar == null || (zhjVar = fijVar.d) == null || (str5 = zhjVar.a) == null) {
                str = null;
            } else {
                String lowerCase = xcg.f1(xcg.t1(xcg.t1(xcg.t1(xcg.r1(str5, "://", str5), '/'), '?'), '#'), "www.").toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (xcg.X0(lowerCase)) {
                    lowerCase = null;
                }
                str = lowerCase;
            }
            Iterable<iij> iterable = whjVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (iij iijVar : iterable) {
                String str7 = iijVar.a;
                String str8 = iijVar.c;
                if (e77.i(str7, "source") || (strP = iijVar.b) == null) {
                    strP = null;
                } else {
                    if (xcg.X0(strP)) {
                        strP = null;
                    }
                    if (strP == null) {
                        strP = null;
                    } else if (str8 != null && !xcg.X0(str8) && !str8.equals("1")) {
                        strP = lra.p(strP, ": ", str8);
                    }
                }
                if (strP != null) {
                    arrayList.add(strP);
                }
            }
            boolean zI = e77.i(whjVar.b, "collect");
            cij cijVar = whjVar.e;
            if (cijVar != null) {
                str2 = cijVar.b;
                str3 = cijVar.c;
            } else {
                str2 = null;
                str3 = null;
            }
            j38Var = new j38(str6, str, arrayList, zI, str2, str3, (cijVar == null || (str4 = cijVar.a) == null || xcg.X0(str4) || str4.equals("ok")) ? null : str4);
        } else {
            j38Var = null;
        }
        String str9 = e28VarN.b;
        String str10 = e28VarN.c;
        String str11 = e28VarN.d;
        String str12 = e28VarN.e;
        String str13 = e28VarN.f;
        String str14 = e28VarN.g;
        int i2 = e28VarN.h;
        boolean z = e28VarN.j;
        String str15 = e28VarN.k;
        String str16 = e28VarN.l;
        boolean z2 = e28VarN.m;
        String str17 = e28VarN.n;
        String str18 = e28VarN.o;
        String str19 = e28VarN.p;
        int i3 = e28VarN.q;
        int i4 = e28VarN.r;
        boolean z3 = e28VarN.s;
        boolean z4 = e28VarN.t;
        String str20 = e28VarN.u;
        String str21 = e28VarN.v;
        boolean z5 = e28VarN.y;
        boolean z6 = e28VarN.z;
        str11.getClass();
        return new e28(null, str9, str10, str11, str12, str13, str14, i2, false, z, str15, str16, z2, str17, str18, str19, i3, i4, z3, z4, str20, str21, true, j38Var, z5, z6);
    }

    @Override // defpackage.u4d
    public final Set a() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x02bf A[Catch: IOException -> 0x0316, o9e -> 0x036d, PHI: r2 r3 r5 r7 r9 r10 r11 r12 r16 r17 r19 r20
      0x02bf: PHI (r2v49 java.util.Set) = (r2v44 java.util.Set), (r2v51 java.util.Set) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r3v24 int) = (r3v20 int), (r3v26 int) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r5v60 java.lang.Object) = (r5v52 java.lang.Object), (r5v68 java.lang.Object) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r7v28 ??) = (r7v41 ??), (r7v30 ??) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r9v24 java.lang.String) = (r9v20 java.lang.String), (r9v25 java.lang.String) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r10v16 int) = (r10v13 int), (r10v18 int) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r11v12 java.lang.String) = (r11v10 java.lang.String), (r11v14 java.lang.String) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r12v21 java.lang.String) = (r12v18 java.lang.String), (r12v24 java.lang.String) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r16v14 boolean) = (r16v10 boolean), (r16v15 boolean) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r17v4 int) = (r17v2 int), (r17v5 int) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r19v3 int) = (r19v1 int), (r19v4 int) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r20v8 java.lang.String) = (r20v1 java.lang.String), (r20v9 java.lang.String) binds: [B:111:0x02bd, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE], TryCatch #15 {IOException -> 0x0316, blocks: (B:112:0x02bf, B:117:0x02cd, B:119:0x02d1, B:110:0x02b9), top: B:257:0x02b9 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:116:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d1 A[Catch: IOException -> 0x0316, o9e -> 0x036d, TRY_LEAVE, TryCatch #15 {IOException -> 0x0316, blocks: (B:112:0x02bf, B:117:0x02cd, B:119:0x02d1, B:110:0x02b9), top: B:257:0x02b9 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:127:0x030a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0321  */
    /* JADX WARN: Code duplicated, block: B:140:0x0344  */
    /* JADX WARN: Code duplicated, block: B:168:0x038f  */
    /* JADX WARN: Code duplicated, block: B:179:0x03c6 A[Catch: IOException -> 0x0409, o9e -> 0x046f, TRY_ENTER, TryCatch #6 {IOException -> 0x0409, blocks: (B:179:0x03c6, B:182:0x03d0, B:187:0x03e6, B:191:0x03f9, B:193:0x0405), top: B:249:0x03c4 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:185:0x03e0 A[Catch: o9e -> 0x046f, IOException -> 0x0472, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0472, blocks: (B:177:0x03c0, B:185:0x03e0, B:188:0x03e8, B:189:0x03f3, B:197:0x040b, B:199:0x0417, B:201:0x0426, B:203:0x042c, B:205:0x0441, B:206:0x0445, B:208:0x0455, B:209:0x0465, B:176:0x03be, B:173:0x03b7), top: B:245:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x03e6 A[Catch: IOException -> 0x0409, o9e -> 0x046f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0409, blocks: (B:179:0x03c6, B:182:0x03d0, B:187:0x03e6, B:191:0x03f9, B:193:0x0405), top: B:249:0x03c4 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03f9 A[Catch: IOException -> 0x0409, o9e -> 0x046f, TRY_ENTER, TryCatch #6 {IOException -> 0x0409, blocks: (B:179:0x03c6, B:182:0x03d0, B:187:0x03e6, B:191:0x03f9, B:193:0x0405), top: B:249:0x03c4 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x0417 A[Catch: o9e -> 0x046f, IOException -> 0x0472, TryCatch #4 {IOException -> 0x0472, blocks: (B:177:0x03c0, B:185:0x03e0, B:188:0x03e8, B:189:0x03f3, B:197:0x040b, B:199:0x0417, B:201:0x0426, B:203:0x042c, B:205:0x0441, B:206:0x0445, B:208:0x0455, B:209:0x0465, B:176:0x03be, B:173:0x03b7), top: B:245:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0426 A[Catch: o9e -> 0x046f, IOException -> 0x0472, TryCatch #4 {IOException -> 0x0472, blocks: (B:177:0x03c0, B:185:0x03e0, B:188:0x03e8, B:189:0x03f3, B:197:0x040b, B:199:0x0417, B:201:0x0426, B:203:0x042c, B:205:0x0441, B:206:0x0445, B:208:0x0455, B:209:0x0465, B:176:0x03be, B:173:0x03b7), top: B:245:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0455 A[Catch: o9e -> 0x046f, IOException -> 0x0472, LOOP:2: B:207:0x0453->B:208:0x0455, LOOP_END, TryCatch #4 {IOException -> 0x0472, blocks: (B:177:0x03c0, B:185:0x03e0, B:188:0x03e8, B:189:0x03f3, B:197:0x040b, B:199:0x0417, B:201:0x0426, B:203:0x042c, B:205:0x0441, B:206:0x0445, B:208:0x0455, B:209:0x0465, B:176:0x03be, B:173:0x03b7), top: B:245:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x029d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0441 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:91:0x023f  */
    /* JADX WARN: Code duplicated, block: B:94:0x024a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0259 A[Catch: IOException -> 0x038c, o9e -> 0x0481, TRY_LEAVE, TryCatch #12 {o9e -> 0x0481, blocks: (B:14:0x0041, B:17:0x0055, B:22:0x0078, B:25:0x009f, B:28:0x00b7, B:92:0x0242, B:96:0x0259, B:34:0x00f3, B:87:0x021d, B:89:0x0225), top: B:242:0x0032 }] */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03bb, code lost:
    
        if (r6 == r14) goto L175;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0487: MOVE (r5 I:??[long, double]) = (r9 I:??[long, double]) (LINE:1160), block:B:228:0x0487 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0489: MOVE (r5 I:??[long, double]) = (r9 I:??[long, double]) (LINE:1162), block:B:229:0x0489 */
    /* JADX WARN: Type inference failed for: r0v21, types: [erj] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [int] */
    /* JADX WARN: Type inference failed for: r12v27, types: [int] */
    /* JADX WARN: Type inference failed for: r23v0, types: [lyj] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v32, types: [long] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [long] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40, types: [long] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v51, types: [erj] */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6, types: [long] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v7, types: [long] */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v89 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r5v90 */
    /* JADX WARN: Type inference failed for: r5v91 */
    /* JADX WARN: Type inference failed for: r5v92 */
    /* JADX WARN: Type inference failed for: r5v93 */
    /* JADX WARN: Type inference failed for: r5v94 */
    /* JADX WARN: Type inference failed for: r5v95 */
    /* JADX WARN: Type inference failed for: r5v96 */
    /* JADX WARN: Type inference failed for: r5v97 */
    /* JADX WARN: Type inference failed for: r5v98 */
    /* JADX WARN: Type inference failed for: r6v18, types: [rcj] */
    /* JADX WARN: Type inference failed for: r6v24, types: [rcj] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [long] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [long] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [long] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u4d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r24, int r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lyj.b(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5 A[DONT_INVERT, PHI: r2 r14
      0x00e5: PHI (r2v6 long) = (r2v1 long), (r2v4 long), (r2v7 long) binds: [B:47:0x00e4, B:41:0x00d0, B:45:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r14v14 boolean) = (r14v11 boolean), (r14v12 boolean), (r14v15 boolean) binds: [B:47:0x00e4, B:41:0x00d0, B:45:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[Catch: o9e -> 0x0167, IOException -> 0x017a, TRY_ENTER, TryCatch #4 {IOException -> 0x017a, o9e -> 0x0167, blocks: (B:19:0x0048, B:51:0x00f4, B:53:0x00fc, B:58:0x0110, B:49:0x00e7), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4 A[Catch: o9e -> 0x0167, IOException -> 0x017a, PHI: r2 r14 r15
      0x00f4: PHI (r2v10 long) = (r2v6 long), (r2v11 long) binds: [B:50:0x00f2, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r14v18 boolean) = (r14v14 boolean), (r14v19 boolean) binds: [B:50:0x00f2, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r15v26 java.lang.Object) = (r15v21 java.lang.Object), (r15v1 java.lang.Object) binds: [B:50:0x00f2, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {IOException -> 0x017a, o9e -> 0x0167, blocks: (B:19:0x0048, B:51:0x00f4, B:53:0x00fc, B:58:0x0110, B:49:0x00e7), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[Catch: o9e -> 0x0167, IOException -> 0x017a, TRY_LEAVE, TryCatch #4 {IOException -> 0x017a, o9e -> 0x0167, blocks: (B:19:0x0048, B:51:0x00f4, B:53:0x00fc, B:58:0x0110, B:49:0x00e7), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110 A[Catch: o9e -> 0x0167, IOException -> 0x017a, PHI: r2 r14
      0x0110: PHI (r2v9 long) = (r2v6 long), (r2v10 long) binds: [B:48:0x00e5, B:52:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r14v17 boolean) = (r14v14 boolean), (r14v18 boolean) binds: [B:48:0x00e5, B:52:0x00fa] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x017a, o9e -> 0x0167, blocks: (B:19:0x0048, B:51:0x00f4, B:53:0x00fc, B:58:0x0110, B:49:0x00e7), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130 A[Catch: o9e -> 0x0163, IOException -> 0x0165, TryCatch #3 {IOException -> 0x0165, o9e -> 0x0163, blocks: (B:13:0x0036, B:56:0x010d, B:63:0x0124, B:65:0x0130, B:68:0x0139, B:71:0x0148, B:74:0x0159, B:76:0x015e, B:16:0x003f, B:62:0x0122), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: o9e -> 0x0163, IOException -> 0x0165, TryCatch #3 {IOException -> 0x0165, o9e -> 0x0163, blocks: (B:13:0x0036, B:56:0x010d, B:63:0x0124, B:65:0x0130, B:68:0x0139, B:71:0x0148, B:74:0x0159, B:76:0x015e, B:16:0x003f, B:62:0x0122), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0159 A[Catch: o9e -> 0x0163, IOException -> 0x0165, TryCatch #3 {IOException -> 0x0165, o9e -> 0x0163, blocks: (B:13:0x0036, B:56:0x010d, B:63:0x0124, B:65:0x0130, B:68:0x0139, B:71:0x0148, B:74:0x0159, B:76:0x015e, B:16:0x003f, B:62:0x0122), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x015e A[Catch: o9e -> 0x0163, IOException -> 0x0165, TRY_LEAVE, TryCatch #3 {IOException -> 0x0165, o9e -> 0x0163, blocks: (B:13:0x0036, B:56:0x010d, B:63:0x0124, B:65:0x0130, B:68:0x0139, B:71:0x0148, B:74:0x0159, B:76:0x015e, B:16:0x003f, B:62:0x0122), top: B:91:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (r15 != r8) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ja3, jyj, la3] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u4d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lyj.d(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j2, la3 la3Var) {
        eyj eyjVar;
        long j3;
        if (la3Var instanceof eyj) {
            eyjVar = (eyj) la3Var;
            int i2 = eyjVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eyjVar.A = i2 - Integer.MIN_VALUE;
            } else {
                eyjVar = new eyj(this, la3Var);
            }
        } else {
            eyjVar = new eyj(this, la3Var);
        }
        Object objA = eyjVar.y;
        int i3 = eyjVar.A;
        try {
            if (i3 == 0) {
                d26.N(objA);
                rcj rcjVar = this.a;
                eyjVar.x = this;
                eyjVar.v = j2;
                eyjVar.w = j2;
                eyjVar.A = 1;
                objA = rcjVar.a(j2, eyjVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
                j3 = j2;
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j4 = eyjVar.w;
                long j5 = eyjVar.v;
                this = eyjVar.x;
                d26.N(objA);
                j3 = j4;
                j2 = j5;
            }
            try {
                pbd pbdVar = (pbd) objA;
                xcj xcjVar = (xcj) pbdVar.d;
                try {
                    if (pbdVar.a()) {
                        return xcjVar == null ? new acd(new Exception(q7b.W(404))) : m(xcjVar, j2);
                    }
                    return new acd(new Exception(q7b.W(pbdVar.a)));
                } catch (IOException e) {
                    e = e;
                    j2 = j3;
                    leg.X0(this.f.a, null, b3.l(j2, "Collection ", " unreadable: ", e.getMessage()), false);
                    return new acd(e);
                } catch (o9e e2) {
                    e = e2;
                    j2 = j3;
                    leg.X0(this.f.a, null, b3.l(j2, "Collection ", " unreadable: ", e.getMessage()), false);
                    return new acd(e);
                }
            } catch (IOException e3) {
                e = e3;
            } catch (o9e e4) {
                e = e4;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (o9e e6) {
            e = e6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa A[Catch: o9e -> 0x01ea, IOException -> 0x01ec, TRY_LEAVE, TryCatch #12 {IOException -> 0x01ec, o9e -> 0x01ea, blocks: (B:52:0x00f4, B:54:0x00fa, B:93:0x01b1, B:94:0x01c2, B:96:0x01c8, B:97:0x01d6), top: B:118:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:69:0x015c A[Catch: o9e -> 0x01a9, IOException -> 0x01ad, TRY_ENTER, TryCatch #11 {IOException -> 0x01ad, o9e -> 0x01a9, blocks: (B:59:0x013a, B:69:0x015c, B:72:0x0163, B:73:0x016c, B:75:0x0172), top: B:120:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172 A[Catch: o9e -> 0x01a9, IOException -> 0x01ad, TRY_LEAVE, TryCatch #11 {IOException -> 0x01ad, o9e -> 0x01a9, blocks: (B:59:0x013a, B:69:0x015c, B:72:0x0163, B:73:0x016c, B:75:0x0172), top: B:120:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0186 A[Catch: o9e -> 0x01a5, IOException -> 0x01a7, TryCatch #9 {IOException -> 0x01a7, o9e -> 0x01a5, blocks: (B:77:0x017e, B:79:0x0186, B:83:0x0195), top: B:124:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r9v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0131 -> B:120:0x013a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(long r27, int r29, java.util.Set r30, java.lang.String r31, java.lang.String r32, defpackage.la3 r33) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lyj.g(long, int, java.util.Set, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(long j2, la3 la3Var) {
        gyj gyjVar;
        String str = this.f.a;
        if (la3Var instanceof gyj) {
            gyjVar = (gyj) la3Var;
            int i2 = gyjVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gyjVar.y = i2 - Integer.MIN_VALUE;
            } else {
                gyjVar = new gyj(this, la3Var);
            }
        } else {
            gyjVar = new gyj(this, la3Var);
        }
        Object objB = gyjVar.w;
        int i3 = gyjVar.y;
        try {
            if (i3 == 0) {
                d26.N(objB);
                erj erjVar = this.b;
                gyjVar.v = j2;
                gyjVar.y = 1;
                objB = erjVar.b(j2, gyjVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = gyjVar.v;
                d26.N(objB);
            }
            pbd pbdVar = (pbd) objB;
            kmj kmjVar = (kmj) pbdVar.d;
            if (kmjVar != null) {
                if (!pbdVar.a()) {
                    kmjVar = null;
                }
                if (kmjVar != null) {
                    return n(kmjVar, j2);
                }
            }
        } catch (IOException e) {
            leg.X0(str, null, b3.l(j2, "Followed list ", " unreadable signed in: ", e.getMessage()), false);
        } catch (o9e e2) {
            leg.X0(str, null, b3.l(j2, "Followed list ", " unreadable signed in: ", e2.getMessage()), false);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j2, la3 la3Var) {
        hyj hyjVar;
        Iterable iterable;
        if (la3Var instanceof hyj) {
            hyjVar = (hyj) la3Var;
            int i2 = hyjVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hyjVar.y = i2 - Integer.MIN_VALUE;
            } else {
                hyjVar = new hyj(this, la3Var);
            }
        } else {
            hyjVar = new hyj(this, la3Var);
        }
        Object obj = hyjVar.w;
        int i3 = hyjVar.y;
        if (i3 == 0) {
            d26.N(obj);
            Set set = ab8.b;
            String strValueOf = String.valueOf(j2);
            hyjVar.v = set;
            hyjVar.y = 1;
            Object objC = this.c.c(strValueOf, hyjVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            obj = objC;
            iterable = set;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iterable = hyjVar.v;
            d26.N(obj);
        }
        za8 za8Var = (za8) obj;
        return Boolean.valueOf(ql2.E0(iterable, za8Var != null ? za8Var.r : null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(long j2, la3 la3Var) {
        iyj iyjVar;
        if (la3Var instanceof iyj) {
            iyjVar = (iyj) la3Var;
            int i2 = iyjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iyjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                iyjVar = new iyj(this, la3Var);
            }
        } else {
            iyjVar = new iyj(this, la3Var);
        }
        Object objF = iyjVar.v;
        int i3 = iyjVar.x;
        if (i3 == 0) {
            d26.N(objF);
            String strValueOf = String.valueOf(j2);
            iyjVar.x = 1;
            objF = this.e.f(strValueOf, iyjVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        return Boolean.valueOf(objF != null);
    }
}
