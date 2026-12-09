package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class hyh implements xq2 {
    public final dvh q;
    public final ne4 t;
    public final ef8 u;
    public final LinkedHashMap v;
    public final v4a w;
    public final ba0 x;
    public final ba0 y;
    public final ba0 z;

    public hyh(dvh dvhVar, ne4 ne4Var) {
        dvhVar.getClass();
        ne4Var.getClass();
        this.q = dvhVar;
        this.t = ne4Var;
        this.u = new ef8("TraktForeignIdComments");
        this.v = new LinkedHashMap();
        this.w = new v4a();
        byte b = 7;
        this.x = new ba0(Boolean.FALSE, b);
        this.y = new ba0(np4.q, b);
        this.z = new ba0(null, b);
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return false;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return true;
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return this.z;
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return new mq2("comment_error_read_only");
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return new mq2("comment_error_read_only");
    }

    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        return Boolean.TRUE;
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return this.y;
    }

    @Override // defpackage.xq2
    public final boolean X() {
        return true;
    }

    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[LOOP:0: B:50:0x0127->B:121:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0121 A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012d A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0141 A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146 A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TRY_LEAVE, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x0182  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d A[Catch: Exception -> 0x0193, iyh -> 0x01c1, CancellationException -> 0x01c3, TRY_ENTER, TryCatch #7 {Exception -> 0x0193, blocks: (B:44:0x0113, B:46:0x011b, B:48:0x0121, B:49:0x0123, B:50:0x0127, B:52:0x012d, B:54:0x013b, B:56:0x0141, B:63:0x0150, B:66:0x0156, B:59:0x0146, B:61:0x014c, B:85:0x018d, B:86:0x0192, B:41:0x0108), top: B:115:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v37 */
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
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final Object a(String str, String str2, la3 la3Var) throws iyh {
        fyh fyhVar;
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
        if (la3Var instanceof fyh) {
            fyhVar = (fyh) la3Var;
            int i = fyhVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                fyhVar.D = i - Integer.MIN_VALUE;
            } else {
                fyhVar = new fyh(this, la3Var);
            }
        } else {
            fyhVar = new fyh(this, la3Var);
        }
        fyh fyhVar2 = fyhVar;
        Object obj2 = fyhVar2.B;
        int i2 = fyhVar2.D;
        LinkedHashMap linkedHashMap = this.v;
        v4a v4aVar2 = this.w;
        jc3 jc3Var2 = jc3.q;
        try {
            try {
                if (i2 == 0) {
                    d26.N(obj2);
                    String str13 = str12 + ":" + str11;
                    fyhVar2.v = str11;
                    fyhVar2.w = str12;
                    fyhVar2.x = str13;
                    fyhVar2.y = v4aVar2;
                    fyhVar2.D = 1;
                    if (v4aVar2.c(fyhVar2) != jc3Var2) {
                        str3 = str13;
                        v4aVar = v4aVar2;
                    }
                    return jc3Var2;
                }
                if (i2 == 1) {
                    v4a v4aVar3 = fyhVar2.y;
                    String str14 = fyhVar2.x;
                    String str15 = fyhVar2.w;
                    String str16 = fyhVar2.v;
                    d26.N(obj2);
                    str3 = str14;
                    str12 = str15;
                    v4aVar = v4aVar3;
                    str11 = str16;
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            str9 = fyhVar2.x;
                            str8 = fyhVar2.w;
                            str7 = fyhVar2.v;
                            try {
                                d26.N(obj2);
                                obj = obj2;
                                r3 = 0;
                                str6 = str8;
                                jc3Var = jc3Var2;
                                pbdVar = (pbd) obj;
                                if (!pbdVar.a()) {
                                    throw new iyh("error_network");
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
                                            r5 = yyhVar.b;
                                        }
                                    } else {
                                        haiVarD = m8iVar.d();
                                        if (haiVarD != null || (yyhVar = haiVarD.c) == null) {
                                            r5 = r3;
                                        } else {
                                            r5 = yyhVar.b;
                                        }
                                    }
                                    if (r5 != 0 || xcg.X0(r5)) {
                                        r5 = r3;
                                    }
                                    if (r5 != 0) {
                                        r8 = r5;
                                        break;
                                    }
                                }
                                fyhVar2.v = r3;
                                fyhVar2.w = r3;
                                fyhVar2.x = str9;
                                fyhVar2.y = r3;
                                fyhVar2.z = r8;
                                fyhVar2.A = v4aVar2;
                                fyhVar2.D = 4;
                                if (v4aVar2.c(fyhVar2) == jc3Var) {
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
                                StringBuilder sbT = tb2.t("Trakt id lookup failed for tmdb ", str7, " (", str8, "): ");
                                sbT.append(message);
                                leg.X0(this.u.a, th2, sbT.toString(), false);
                                throw new iyh("error_network");
                            }
                        } else {
                            if (i2 != 4) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            v4a v4aVar4 = fyhVar2.A;
                            String str17 = (String) fyhVar2.z;
                            str10 = fyhVar2.x;
                            d26.N(obj2);
                            r4 = 0;
                            r0 = str17;
                            r15 = v4aVar4;
                        }
                        try {
                            linkedHashMap.put(str10, r0);
                            r15.g(r4);
                            if (r0 != 0) {
                                return r0;
                            }
                            throw new iyh("comment_error_no_trakt_match");
                        } catch (Throwable th3) {
                            r15.g(r4);
                            throw th3;
                        }
                    }
                    t4a t4aVar2 = (t4a) fyhVar2.z;
                    String str18 = fyhVar2.x;
                    String str19 = fyhVar2.w;
                    String str20 = fyhVar2.v;
                    d26.N(obj2);
                    str5 = str19;
                    str4 = str20;
                    str3 = str18;
                    t4aVar = t4aVar2;
                    try {
                        zContainsKey = linkedHashMap.containsKey(str3);
                        t4aVar.g(null);
                        if (!zContainsKey) {
                            throw new iyh("comment_error_no_trakt_match");
                        }
                        try {
                            x9i x9iVar = (x9i) this.t.getValue();
                            fyhVar2.v = str4;
                            fyhVar2.w = str5;
                            fyhVar2.x = str3;
                            fyhVar2.y = null;
                            fyhVar2.z = null;
                            fyhVar2.D = 3;
                            jc3Var = jc3Var2;
                            str6 = str5;
                            th = null;
                            try {
                                objI = x9iVar.I("tmdb", str4, str6, null, fyhVar2);
                                if (objI != jc3Var) {
                                    return jc3Var;
                                }
                                String str21 = str3;
                                obj = objI;
                                str9 = str21;
                                r3 = th;
                                pbdVar = (pbd) obj;
                                if (!pbdVar.a()) {
                                    throw new iyh("error_network");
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
                                fyhVar2.v = r3;
                                fyhVar2.w = r3;
                                fyhVar2.x = str9;
                                fyhVar2.y = r3;
                                fyhVar2.z = r8;
                                fyhVar2.A = v4aVar2;
                                fyhVar2.D = 4;
                                if (v4aVar2.c(fyhVar2) == jc3Var) {
                                    return jc3Var;
                                }
                                str10 = str9;
                                r0 = r8;
                                r4 = r3;
                                r15 = v4aVar2;
                                linkedHashMap.put(str10, r0);
                                r15.g(r4);
                                if (r0 != 0) {
                                    return r0;
                                }
                                throw new iyh("comment_error_no_trakt_match");
                            } catch (Exception e2) {
                                e = e2;
                                str7 = str4;
                                str8 = str6;
                                th2 = th;
                                String message2 = e.getMessage();
                                StringBuilder sbT2 = tb2.t("Trakt id lookup failed for tmdb ", str7, " (", str8, "): ");
                                sbT2.append(message2);
                                leg.X0(this.u.a, th2, sbT2.toString(), false);
                                throw new iyh("error_network");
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
                String str22 = (String) linkedHashMap.get(str3);
                v4aVar.g(null);
                if (str22 != null) {
                    return str22;
                }
                fyhVar2.v = str11;
                fyhVar2.w = str12;
                fyhVar2.x = str3;
                fyhVar2.y = null;
                fyhVar2.z = v4aVar2;
                fyhVar2.D = 2;
                if (v4aVar2.c(fyhVar2) != jc3Var2) {
                    str4 = str11;
                    str5 = str12;
                    t4aVar = v4aVar2;
                    zContainsKey = linkedHashMap.containsKey(str3);
                    t4aVar.g(null);
                    if (!zContainsKey) {
                        throw new iyh("comment_error_no_trakt_match");
                    }
                    x9i x9iVar2 = (x9i) this.t.getValue();
                    fyhVar2.v = str4;
                    fyhVar2.w = str5;
                    fyhVar2.x = str3;
                    fyhVar2.y = null;
                    fyhVar2.z = null;
                    fyhVar2.D = 3;
                    jc3Var = jc3Var2;
                    str6 = str5;
                    th = null;
                    objI = x9iVar2.I("tmdb", str4, str6, null, fyhVar2);
                    if (objI != jc3Var) {
                        return jc3Var;
                    }
                    String str23 = str3;
                    obj = objI;
                    str9 = str23;
                    r3 = th;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        throw new iyh("error_network");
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
                    fyhVar2.v = r3;
                    fyhVar2.w = r3;
                    fyhVar2.x = str9;
                    fyhVar2.y = r3;
                    fyhVar2.z = r8;
                    fyhVar2.A = v4aVar2;
                    fyhVar2.D = 4;
                    if (v4aVar2.c(fyhVar2) == jc3Var) {
                        return jc3Var;
                    }
                    str10 = str9;
                    r0 = r8;
                    r4 = r3;
                    r15 = v4aVar2;
                    linkedHashMap.put(str10, r0);
                    r15.g(r4);
                    if (r0 != 0) {
                        return r0;
                    }
                    throw new iyh("comment_error_no_trakt_match");
                }
                return jc3Var2;
            } catch (Throwable th5) {
                v4aVar.g(null);
                throw th5;
            }
        } catch (iyh e4) {
            throw e4;
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r9 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r9 != r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.mr2 r8, defpackage.la3 r9) throws defpackage.iyh {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyh.b(mr2, la3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final Object b0(yth ythVar, ja3 ja3Var) {
        return new mq2("comment_error_read_only");
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return new mq2("comment_error_read_only");
    }

    @Override // defpackage.xq2
    public final boolean k() {
        return false;
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return this.q.u.g(j, vu2Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object r(mr2 mr2Var, String str, int i, String str2, la3 la3Var) throws iyh {
        eyh eyhVar;
        dvh dvhVar;
        if (la3Var instanceof eyh) {
            eyhVar = (eyh) la3Var;
            int i2 = eyhVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eyhVar.B = i2 - Integer.MIN_VALUE;
            } else {
                eyhVar = new eyh(this, la3Var);
            }
        } else {
            eyhVar = new eyh(this, la3Var);
        }
        eyh eyhVar2 = eyhVar;
        Object obj = eyhVar2.z;
        int i3 = eyhVar2.B;
        Object obj2 = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            eyhVar2.v = str;
            eyhVar2.w = str2;
            dvh dvhVar2 = this.q;
            eyhVar2.x = dvhVar2;
            eyhVar2.y = i;
            eyhVar2.B = 1;
            Object objB = b(mr2Var, eyhVar2);
            if (objB != obj2) {
                obj = objB;
                dvhVar = dvhVar2;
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
        i = eyhVar2.y;
        dvhVar = eyhVar2.x;
        str2 = eyhVar2.w;
        str = eyhVar2.v;
        d26.N(obj);
        eyhVar2.v = null;
        eyhVar2.w = null;
        eyhVar2.x = null;
        eyhVar2.y = i;
        eyhVar2.B = 2;
        Object objR = dvhVar.r((mr2) obj, str, i, str2, eyhVar2);
        return objR == obj2 ? obj2 : objR;
    }

    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        return this.q.s(j, la3Var);
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return this.x;
    }
}
