package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class fih implements xq2 {
    public final dfh q;
    public final ne4 t;
    public final ef8 u;
    public final LinkedHashMap v;
    public final v4a w;

    public fih(dfh dfhVar, ne4 ne4Var) {
        dfhVar.getClass();
        ne4Var.getClass();
        this.q = dfhVar;
        this.t = ne4Var;
        this.u = new ef8("TmdbForeignIdComments");
        this.v = new LinkedHashMap();
        this.w = new v4a();
    }

    @Override // defpackage.xq2
    public final Object A(mr2 mr2Var, ja3 ja3Var) {
        this.q.getClass();
        return null;
    }

    @Override // defpackage.xq2
    public final Set B() {
        this.q.getClass();
        return null;
    }

    @Override // defpackage.xq2
    public final boolean E() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return this.q.v;
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return this.q.J(ythVar, str, z, iiVar);
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return this.q.O(ythVar, str, z, ojgVar);
    }

    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        this.q.getClass();
        return Boolean.TRUE;
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return this.q.u;
    }

    @Override // defpackage.xq2
    public final Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return this.q.O(ythVar, str, z, (ojg) ja3Var);
    }

    @Override // defpackage.xq2
    public final boolean X() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final boolean Y() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        this.q.getClass();
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[LOOP:0: B:50:0x0127->B:122:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0121 A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012d A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0141 A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146 A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TRY_LEAVE, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x018b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0196 A[Catch: Exception -> 0x019c, efh -> 0x01ca, CancellationException -> 0x01cc, TRY_ENTER, TryCatch #3 {Exception -> 0x019c, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:86:0x0196, B:87:0x019b, B:41:0x0108), top: B:112:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r15v1, types: [t4a] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String, v4a] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final Object a(String str, String str2, la3 la3Var) throws efh {
        dih dihVar;
        String str3;
        v4a v4aVar;
        String str4;
        String str5;
        t4a t4aVar;
        boolean zContainsKey;
        String str6;
        Throwable th;
        String str7;
        String str8;
        jc3 jc3Var;
        Object objI;
        Object obj;
        String str9;
        Throwable th2;
        ?? r3;
        pbd pbdVar;
        Iterable iterable;
        Iterator it;
        ?? r8;
        String str10;
        ?? r0;
        m8i m8iVar;
        hai haiVarD;
        yyh yyhVar;
        ?? r5;
        l1i l1iVarB;
        ?? r15;
        ?? r4;
        String str11 = str;
        String str12 = str2;
        if (la3Var instanceof dih) {
            dihVar = (dih) la3Var;
            int i = dihVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                dihVar.D = i - Integer.MIN_VALUE;
            } else {
                dihVar = new dih(this, la3Var);
            }
        } else {
            dihVar = new dih(this, la3Var);
        }
        dih dihVar2 = dihVar;
        Object obj2 = dihVar2.B;
        int i2 = dihVar2.D;
        LinkedHashMap linkedHashMap = this.v;
        v4a v4aVar2 = this.w;
        jc3 jc3Var2 = jc3.q;
        try {
            try {
                if (i2 == 0) {
                    d26.N(obj2);
                    String str13 = str12 + ":" + str11;
                    dihVar2.v = str11;
                    dihVar2.w = str12;
                    dihVar2.x = str13;
                    dihVar2.y = v4aVar2;
                    dihVar2.D = 1;
                    if (v4aVar2.c(dihVar2) != jc3Var2) {
                        str3 = str13;
                        v4aVar = v4aVar2;
                    }
                    return jc3Var2;
                }
                if (i2 == 1) {
                    v4a v4aVar3 = dihVar2.y;
                    String str14 = dihVar2.x;
                    String str15 = dihVar2.w;
                    String str16 = dihVar2.v;
                    d26.N(obj2);
                    str3 = str14;
                    str12 = str15;
                    v4aVar = v4aVar3;
                    str11 = str16;
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            str9 = dihVar2.x;
                            str8 = dihVar2.w;
                            str7 = dihVar2.v;
                            try {
                                d26.N(obj2);
                                obj = obj2;
                                r3 = 0;
                                str6 = str8;
                                jc3Var = jc3Var2;
                                pbdVar = (pbd) obj;
                                if (!pbdVar.a()) {
                                    throw new efh("error_network");
                                }
                                iterable = (List) pbdVar.d;
                                if (iterable == null) {
                                    iterable = mp4.q;
                                }
                                it = iterable.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        r8 = r3;
                                        break;
                                    }
                                    m8iVar = (m8i) it.next();
                                    if (e77.i(str6, "movie")) {
                                        l1iVarB = m8iVar.b();
                                        if (l1iVarB != null || (yyhVar = l1iVarB.c) == null) {
                                            r5 = r3;
                                        } else {
                                            r5 = yyhVar.d;
                                        }
                                    } else {
                                        haiVarD = m8iVar.d();
                                        if (haiVarD != null || (yyhVar = haiVarD.c) == null) {
                                            r5 = r3;
                                        } else {
                                            r5 = yyhVar.d;
                                        }
                                    }
                                    if (r5 != 0 || r5.intValue() <= 0) {
                                        r5 = r3;
                                    }
                                    if (r5 != 0) {
                                        r8 = r5;
                                        break;
                                    }
                                }
                                dihVar2.v = r3;
                                dihVar2.w = r3;
                                dihVar2.x = str9;
                                dihVar2.y = r3;
                                dihVar2.z = r8;
                                dihVar2.A = v4aVar2;
                                dihVar2.D = 4;
                                if (v4aVar2.c(dihVar2) == jc3Var) {
                                    return jc3Var;
                                }
                                str10 = str9;
                                r0 = r8;
                                r4 = r3;
                                r15 = v4aVar2;
                            } catch (Exception e) {
                                e = e;
                                th2 = null;
                                String message = e.getMessage();
                                StringBuilder sbT = tb2.t("TMDB id lookup failed for trakt ", str7, " (", str8, "): ");
                                sbT.append(message);
                                leg.X0(this.u.a, th2, sbT.toString(), false);
                                throw new efh("error_network");
                            }
                        } else {
                            if (i2 != 4) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            v4a v4aVar4 = dihVar2.A;
                            Integer num = (Integer) dihVar2.z;
                            str10 = dihVar2.x;
                            d26.N(obj2);
                            r4 = 0;
                            r0 = num;
                            r15 = v4aVar4;
                        }
                        try {
                            linkedHashMap.put(str10, r0);
                            r15.g(r4);
                            if (r0 != 0) {
                                return new Integer(r0.intValue());
                            }
                            throw new efh("comment_error_no_tmdb_match");
                        } catch (Throwable th3) {
                            r15.g(r4);
                            throw th3;
                        }
                    }
                    t4a t4aVar2 = (t4a) dihVar2.z;
                    String str17 = dihVar2.x;
                    String str18 = dihVar2.w;
                    String str19 = dihVar2.v;
                    d26.N(obj2);
                    str5 = str18;
                    str4 = str19;
                    str3 = str17;
                    t4aVar = t4aVar2;
                    try {
                        zContainsKey = linkedHashMap.containsKey(str3);
                        t4aVar.g(null);
                        if (!zContainsKey) {
                            throw new efh("comment_error_no_tmdb_match");
                        }
                        try {
                            x9i x9iVar = (x9i) this.t.getValue();
                            dihVar2.v = str4;
                            dihVar2.w = str5;
                            dihVar2.x = str3;
                            dihVar2.y = null;
                            dihVar2.z = null;
                            dihVar2.D = 3;
                            jc3Var = jc3Var2;
                            str6 = str5;
                            th = null;
                            try {
                                objI = x9iVar.I("trakt", str4, str6, null, dihVar2);
                                if (objI != jc3Var) {
                                    return jc3Var;
                                }
                                String str20 = str3;
                                obj = objI;
                                str9 = str20;
                                r3 = th;
                                pbdVar = (pbd) obj;
                                if (!pbdVar.a()) {
                                    throw new efh("error_network");
                                }
                                iterable = (List) pbdVar.d;
                                if (iterable == null) {
                                    iterable = mp4.q;
                                }
                                it = iterable.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        r8 = r3;
                                        break;
                                    }
                                    m8iVar = (m8i) it.next();
                                    if (e77.i(str6, "movie")) {
                                        l1iVarB = m8iVar.b();
                                        if (l1iVarB != null) {
                                        }
                                        r5 = r3;
                                    } else {
                                        haiVarD = m8iVar.d();
                                        if (haiVarD != null) {
                                        }
                                        r5 = r3;
                                    }
                                    if (r5 != 0) {
                                        r5 = r3;
                                    } else {
                                        r5 = r3;
                                    }
                                    if (r5 != 0) {
                                        r8 = r5;
                                        break;
                                    }
                                }
                                dihVar2.v = r3;
                                dihVar2.w = r3;
                                dihVar2.x = str9;
                                dihVar2.y = r3;
                                dihVar2.z = r8;
                                dihVar2.A = v4aVar2;
                                dihVar2.D = 4;
                                if (v4aVar2.c(dihVar2) == jc3Var) {
                                    return jc3Var;
                                }
                                str10 = str9;
                                r0 = r8;
                                r4 = r3;
                                r15 = v4aVar2;
                                linkedHashMap.put(str10, r0);
                                r15.g(r4);
                                if (r0 != 0) {
                                    return new Integer(r0.intValue());
                                }
                                throw new efh("comment_error_no_tmdb_match");
                            } catch (Exception e2) {
                                e = e2;
                                str7 = str4;
                                str8 = str6;
                                th2 = th;
                                String message2 = e.getMessage();
                                StringBuilder sbT2 = tb2.t("TMDB id lookup failed for trakt ", str7, " (", str8, "): ");
                                sbT2.append(message2);
                                leg.X0(this.u.a, th2, sbT2.toString(), false);
                                throw new efh("error_network");
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str6 = str5;
                            th = null;
                        }
                    } catch (Throwable th4) {
                        t4aVar.g(null);
                        throw th4;
                    }
                }
                Integer num2 = (Integer) linkedHashMap.get(str3);
                v4aVar.g(null);
                if (num2 != null) {
                    return num2;
                }
                dihVar2.v = str11;
                dihVar2.w = str12;
                dihVar2.x = str3;
                dihVar2.y = null;
                dihVar2.z = v4aVar2;
                dihVar2.D = 2;
                if (v4aVar2.c(dihVar2) != jc3Var2) {
                    str4 = str11;
                    str5 = str12;
                    t4aVar = v4aVar2;
                    zContainsKey = linkedHashMap.containsKey(str3);
                    t4aVar.g(null);
                    if (!zContainsKey) {
                        throw new efh("comment_error_no_tmdb_match");
                    }
                    x9i x9iVar2 = (x9i) this.t.getValue();
                    dihVar2.v = str4;
                    dihVar2.w = str5;
                    dihVar2.x = str3;
                    dihVar2.y = null;
                    dihVar2.z = null;
                    dihVar2.D = 3;
                    jc3Var = jc3Var2;
                    str6 = str5;
                    th = null;
                    objI = x9iVar2.I("trakt", str4, str6, null, dihVar2);
                    if (objI != jc3Var) {
                        return jc3Var;
                    }
                    String str21 = str3;
                    obj = objI;
                    str9 = str21;
                    r3 = th;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        throw new efh("error_network");
                    }
                    iterable = (List) pbdVar.d;
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            r8 = r3;
                            break;
                        }
                        m8iVar = (m8i) it.next();
                        if (e77.i(str6, "movie")) {
                            l1iVarB = m8iVar.b();
                            if (l1iVarB != null) {
                            }
                            r5 = r3;
                        } else {
                            haiVarD = m8iVar.d();
                            if (haiVarD != null) {
                            }
                            r5 = r3;
                        }
                        if (r5 != 0) {
                            r5 = r3;
                        } else {
                            r5 = r3;
                        }
                        if (r5 != 0) {
                            r8 = r5;
                            break;
                        }
                    }
                    dihVar2.v = r3;
                    dihVar2.w = r3;
                    dihVar2.x = str9;
                    dihVar2.y = r3;
                    dihVar2.z = r8;
                    dihVar2.A = v4aVar2;
                    dihVar2.D = 4;
                    if (v4aVar2.c(dihVar2) == jc3Var) {
                        return jc3Var;
                    }
                    str10 = str9;
                    r0 = r8;
                    r4 = r3;
                    r15 = v4aVar2;
                    linkedHashMap.put(str10, r0);
                    r15.g(r4);
                    if (r0 != 0) {
                        return new Integer(r0.intValue());
                    }
                    throw new efh("comment_error_no_tmdb_match");
                }
                return jc3Var2;
            } catch (Throwable th5) {
                v4aVar.g(null);
                throw th5;
            }
        } catch (efh e4) {
            throw e4;
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r6 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.mr2 r5, defpackage.la3 r6) throws defpackage.efh {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.eih
            if (r0 == 0) goto L13
            r0 = r6
            eih r0 = (defpackage.eih) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            eih r0 = new eih
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L28
            defpackage.d26.N(r6)
            goto L71
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r4)
            r4 = 0
            return r4
        L2f:
            defpackage.d26.N(r6)
            goto L4c
        L33:
            defpackage.d26.N(r6)
            boolean r6 = r5 instanceof defpackage.ir2
            jc3 r1 = defpackage.jc3.q
            if (r6 == 0) goto L5c
            ir2 r5 = (defpackage.ir2) r5
            java.lang.String r5 = r5.a()
            r0.x = r3
            java.lang.String r6 = "movie"
            java.lang.Object r6 = r4.a(r5, r6, r0)
            if (r6 == r1) goto L70
        L4c:
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            ir2 r5 = new ir2
            r5.<init>(r4)
            return r5
        L5c:
            boolean r6 = r5 instanceof defpackage.kr2
            if (r6 == 0) goto L80
            kr2 r5 = (defpackage.kr2) r5
            java.lang.String r5 = r5.a()
            r0.x = r2
            java.lang.String r6 = "show"
            java.lang.Object r6 = r4.a(r5, r6, r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            kr2 r5 = new kr2
            r5.<init>(r4)
        L80:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fih.b(mr2, la3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final Object b0(yth ythVar, ja3 ja3Var) {
        return this.q.b0(ythVar, ja3Var);
    }

    @Override // defpackage.xq2
    public final int c0() {
        this.q.getClass();
        return 5;
    }

    @Override // defpackage.xq2
    public final Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return this.q.i(mr2Var, str, z, (ii) ja3Var);
    }

    @Override // defpackage.xq2
    public final boolean d0() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return this.q.J(ythVar, str, z, iiVar);
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return this.q.i(mr2Var, str, z, iiVar);
    }

    @Override // defpackage.xq2
    public final boolean k() {
        this.q.getClass();
        return false;
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        this.q.getClass();
        return null;
    }

    @Override // defpackage.xq2
    public final Set q(mr2 mr2Var) {
        mr2Var.getClass();
        this.q.getClass();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object r(mr2 mr2Var, String str, int i, String str2, la3 la3Var) throws efh {
        cih cihVar;
        dfh dfhVar;
        if (la3Var instanceof cih) {
            cihVar = (cih) la3Var;
            int i2 = cihVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cihVar.B = i2 - Integer.MIN_VALUE;
            } else {
                cihVar = new cih(this, la3Var);
            }
        } else {
            cihVar = new cih(this, la3Var);
        }
        cih cihVar2 = cihVar;
        Object obj = cihVar2.z;
        int i3 = cihVar2.B;
        Object obj2 = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            cihVar2.v = str;
            cihVar2.w = str2;
            dfh dfhVar2 = this.q;
            cihVar2.x = dfhVar2;
            cihVar2.y = i;
            cihVar2.B = 1;
            Object objB = b(mr2Var, cihVar2);
            if (objB != obj2) {
                obj = objB;
                dfhVar = dfhVar2;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = cihVar2.y;
        dfhVar = cihVar2.x;
        str2 = cihVar2.w;
        str = cihVar2.v;
        d26.N(obj);
        cihVar2.v = null;
        cihVar2.w = null;
        cihVar2.x = null;
        cihVar2.y = i;
        cihVar2.B = 2;
        Object objR = dfhVar.r((mr2) obj, str, i, str2, cihVar2);
        return objR == obj2 ? obj2 : objR;
    }

    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        return this.q.s(j, la3Var);
    }

    @Override // defpackage.xq2
    public final Object u(long j, ja3 ja3Var, String str) {
        this.q.getClass();
        return null;
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return this.q.t;
    }
}
