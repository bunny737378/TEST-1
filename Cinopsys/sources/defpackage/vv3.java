package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vv3 {
    public final wv0 a;
    public final Map b;
    public final ef8 c;

    public vv3(wv0 wv0Var, Map map) {
        wv0Var.getClass();
        map.getClass();
        this.a = wv0Var;
        this.b = map;
        this.c = new ef8("DeeplinkHandler");
    }

    public static iw3 a(String str, String str2, LinkedHashMap linkedHashMap) {
        if (e77.i(str, "movie")) {
            return new aw3(str2, e77.i(linkedHashMap.get("isAnime"), "true"));
        }
        if (!e77.i(str, "show")) {
            return bw3.a;
        }
        String str3 = (String) linkedHashMap.get("season");
        Integer numG0 = str3 != null ? edg.G0(10, str3) : null;
        String str4 = (String) linkedHashMap.get("episode");
        return numG0 != null ? new gw3(numG0.intValue(), str2, str4 != null ? edg.G0(10, str4) : null) : new hw3(str2);
    }

    public static iw3 b(psi psiVar) {
        ll0 ll0VarD = rpe.D(psiVar.q, (String) psiVar.z.getValue(), new tv3(psiVar, (byte) 1));
        if (ll0VarD == null) {
            return bw3.a;
        }
        return new wv3(ll0VarD.c, ll0VarD.a, ll0VarD.b);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static th9 d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1068259517:
                if (lowerCase.equals("movies")) {
                    return th9.q;
                }
                return null;
            case 92962932:
                if (lowerCase.equals("anime")) {
                    return th9.u;
                }
                return null;
            case 102982549:
                if (lowerCase.equals("lists")) {
                    return th9.v;
                }
                return null;
            case 109413654:
                if (lowerCase.equals("shows")) {
                    return th9.t;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    public final Object c(String str, fd6 fd6Var) {
        Object acdVar;
        a1a a1aVar;
        String str2;
        i1f i1fVar;
        i1f i1fVar2;
        String str3;
        a1a a1aVar2;
        Integer numG0;
        Object cw3Var;
        Integer numG1;
        String str4;
        Integer numG2;
        String str5;
        try {
            acdVar = rn3.o(str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        boolean z = acdVar instanceof acd;
        Object obj = acdVar;
        if (z) {
            obj = null;
        }
        psi psiVar = (psi) obj;
        bw3 bw3Var = bw3.a;
        if (psiVar != null) {
            String str6 = psiVar.q;
            pli pliVar = psiVar.y;
            x3b x3bVar = psiVar.u;
            boolean z2 = false;
            if (pliVar.q.equals("https")) {
                String strC = zpa.c(str6, (String) psiVar.z.getValue(), new tv3(psiVar, (byte) 0));
                if (strC == null) {
                    return b(psiVar);
                }
                Object objC = c(strC, fd6Var);
                return objC == jc3.q ? objC : (iw3) objC;
            }
            if (pliVar.q.equals("cinopsys")) {
                if (str6.length() <= 0) {
                    str6 = null;
                }
                if (str6 != null) {
                    List list = (List) psiVar.w.getValue();
                    if (((String) psiVar.A.getValue()).length() > 0) {
                        z2 = true;
                    }
                    switch (str6.hashCode()) {
                        case -1001078227:
                            if (!str6.equals("progress")) {
                                return bw3Var;
                            }
                            String str7 = (String) ql2.N0(z2, list);
                            th9 th9VarD = str7 != null ? d(str7) : null;
                            if (th9VarD != th9.q || (str3 = (String) ql2.N0(1, list)) == null) {
                                a1aVar = null;
                            } else {
                                String lowerCase = str3.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                int iHashCode = lowerCase.hashCode();
                                if (iHashCode != -279939603) {
                                    if (iHashCode != -178324674) {
                                        if (iHashCode == 1125964206 && lowerCase.equals("watched")) {
                                            a1aVar2 = a1a.t;
                                        } else {
                                            a1aVar2 = null;
                                        }
                                    } else if (lowerCase.equals("calendar")) {
                                        a1aVar2 = a1a.u;
                                    } else {
                                        a1aVar2 = null;
                                    }
                                } else if (lowerCase.equals("watchlist")) {
                                    a1aVar2 = a1a.q;
                                } else {
                                    a1aVar2 = null;
                                }
                                a1aVar = a1aVar2;
                            }
                            if ((th9VarD == th9.t || th9VarD == th9.u) && (str2 = (String) ql2.N0(1, list)) != null) {
                                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                                lowerCase2.getClass();
                                switch (lowerCase2) {
                                    case "watchlist":
                                        i1fVar = i1f.t;
                                        break;
                                    case "calendar":
                                        i1fVar = i1f.v;
                                        break;
                                    case "watching":
                                        i1fVar = i1f.q;
                                        break;
                                    case "watched":
                                        i1fVar = i1f.u;
                                        break;
                                    default:
                                        i1fVar = null;
                                        break;
                                }
                                i1fVar2 = i1fVar;
                            } else {
                                i1fVar2 = null;
                            }
                            String strE = x3bVar.e("show");
                            String strE2 = x3bVar.e("season");
                            Integer numG3 = strE2 != null ? edg.G0(10, strE2) : null;
                            String strE3 = x3bVar.e("episode");
                            return new zv3(sm1.t, th9VarD, a1aVar, i1fVar2, strE, numG3, strE3 != null ? edg.G0(10, strE3) : null);
                        case -991716523:
                            if (!str6.equals("person")) {
                                return bw3Var;
                            }
                            String strE4 = x3bVar.e("tmdb");
                            if (strE4 != null && (numG1 = edg.G0(10, strE4)) != null) {
                                return new cw3(null, new Integer(numG1.intValue()), 1);
                            }
                            String str8 = (String) ql2.N0(z2, list);
                            if (str8 != null && (numG0 = edg.G0(10, str8)) != null) {
                                cw3Var = new cw3(String.valueOf(numG0.intValue()), null, 2);
                                return cw3Var;
                            }
                            break;
                        case -906336856:
                            if (!str6.equals("search")) {
                                return bw3Var;
                            }
                            String str9 = (String) ql2.N0(z2, list);
                            return new fw3(str9 != null ? d(str9) : null);
                        case -309425751:
                            return str6.equals("profile") ? new dw3(null) : bw3Var;
                        case 3005864:
                            return str6.equals("auth") ? b(psiVar) : bw3Var;
                        case 3208415:
                            if (!str6.equals("home")) {
                                return bw3Var;
                            }
                            String str10 = (String) ql2.N0(0, list);
                            return new zv3(str10 != null ? d(str10) : null);
                        case 3322014:
                            if (str6.equals("list") && (str4 = (String) ql2.N0(z2, list)) != null && (numG2 = edg.G0(10, str4)) != null) {
                                cw3Var = new yv3(String.valueOf(numG2.intValue()));
                                return cw3Var;
                            }
                            break;
                        case 3529469:
                            return str6.equals("show") ? e(psiVar, "show", list, z2, fd6Var) : bw3Var;
                        case 3599307:
                            if (str6.equals("user") && (str5 = (String) ql2.N0(z2, list)) != null) {
                                return new dw3(str5);
                            }
                            break;
                        case 104087344:
                            return str6.equals("movie") ? e(psiVar, "movie", list, z2, fd6Var) : bw3Var;
                        case 273184745:
                            if (!str6.equals("discover")) {
                                return bw3Var;
                            }
                            String str11 = (String) ql2.N0(0, list);
                            return new zv3(str11 != null ? d(str11) : null);
                        default:
                            return bw3Var;
                    }
                }
            }
        }
        return bw3Var;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x020d  */
    /* JADX WARN: Code duplicated, block: B:122:0x022b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01cb, code lost:
    
        if (r4 != r8) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e2, code lost:
    
        if (r4 != r8) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f9, code lost:
    
        if (r4 == r8) goto L111;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x020d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0, types: [psi] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, psi] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.psi r17, java.lang.String r18, java.util.List r19, boolean r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv3.e(psi, java.lang.String, java.util.List, boolean, la3):java.lang.Object");
    }
}
