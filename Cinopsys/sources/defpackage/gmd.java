package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gmd {
    public static final Set a = ze0.f1(new String[]{"genres", "years", "runtimes", "ratings", "tmdb_ratings", "imdb_ratings", "certifications", "network_ids", "status", "languages", "countries"});

    public static String a(omd omdVar) {
        omdVar.getClass();
        String str = omdVar.a.q;
        nkd nkdVar = omdVar.b;
        String strN = cg5.n("/", str, "/", nkdVar.q);
        return nkdVar.t ? lra.p(strN, "/", omdVar.c.q) : strN;
    }

    public static String b(omd omdVar) {
        omdVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (!omdVar.d.isEmpty()) {
            lra.A("genres", ql2.R0(omdVar.d, ",", null, null, new pid((byte) 2), 30), arrayList);
        }
        Integer num = omdVar.e;
        Integer num2 = omdVar.f;
        gu3 gu3Var = gu3.a;
        String strI = i(num, num2, 1900, gu3.e() + 10);
        if (strI != null) {
            lra.A("years", strI, arrayList);
        }
        String strI2 = i(omdVar.g, omdVar.h, 0, 360);
        if (strI2 != null) {
            lra.A("runtimes", strI2, arrayList);
        }
        String strI3 = i(omdVar.i, omdVar.j, 0, 100);
        if (strI3 != null) {
            lra.A("ratings", strI3, arrayList);
        }
        String strE = e(omdVar.m, omdVar.n);
        if (strE != null) {
            lra.A("tmdb_ratings", strE, arrayList);
        }
        String strE2 = e(omdVar.k, omdVar.l);
        if (strE2 != null) {
            lra.A("imdb_ratings", strE2, arrayList);
        }
        if (!omdVar.o.isEmpty()) {
            lra.A("certifications", ql2.R0(omdVar.o, ",", null, null, new pid((byte) 3), 30), arrayList);
        }
        if (!omdVar.p.isEmpty()) {
            lra.A("network_ids", ql2.R0(omdVar.p, ",", null, null, null, 62), arrayList);
        }
        if (!omdVar.q.isEmpty()) {
            lra.A("status", ql2.R0(omdVar.q, ",", null, null, new pid((byte) 4), 30), arrayList);
        }
        if (!omdVar.r.isEmpty()) {
            lra.A("languages", ql2.R0(omdVar.r, ",", null, null, new pid((byte) 5), 30), arrayList);
        }
        if (!omdVar.s.isEmpty()) {
            lra.A("countries", ql2.R0(omdVar.s, ",", null, null, new pid((byte) 6), 30), arrayList);
        }
        arrayList.addAll(omdVar.t);
        return ql2.R0(arrayList, "&", null, null, new pid((byte) 7), 30);
    }

    public static ArrayList c(String str) {
        List listL1 = xcg.l1(str, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL1) {
            if (!xcg.X0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String string = (String) obj2;
            string.getClass();
            if (xcg.L0(string, '%') || xcg.L0(string, '+')) {
                StringBuilder sb = new StringBuilder();
                int i2 = 0;
                while (i2 < string.length()) {
                    char cCharAt = string.charAt(i2);
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            sb.append(cCharAt);
                        } else {
                            sb.append(' ');
                        }
                        i2++;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        while (i2 < string.length() && string.charAt(i2) == '%') {
                            if (i2 + 2 >= string.length()) {
                                ds.i("Incomplete trailing escape (%) pattern");
                                return null;
                            }
                            int i3 = i2 + 1;
                            i2 += 3;
                            Integer numG0 = edg.G0(16, string.substring(i3, i2));
                            if (numG0 == null || numG0.intValue() < 0) {
                                ds.i("Illegal hex characters in escape (%) pattern");
                                return null;
                            }
                            arrayList3.add(Byte.valueOf((byte) numG0.intValue()));
                        }
                        sb.append(edg.t0(ql2.s1(arrayList3)));
                    }
                }
                string = sb.toString();
            }
            arrayList2.add(string);
        }
        return arrayList2;
    }

    public static k3b d(String str) {
        List listL1 = xcg.l1(str, new char[]{'-'}, 6);
        if (listL1.size() != 2) {
            return null;
        }
        Double dP0 = ddg.p0((String) listL1.get(0));
        Double dP1 = ddg.p0((String) listL1.get(1));
        k3b k3bVar = new k3b(dP0, dP1);
        if (dP0 == null && dP1 == null) {
            return null;
        }
        return k3bVar;
    }

    public static String e(Double d, Double d2) {
        double dDoubleValue;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            if (d2 == null) {
                return null;
            }
            dDoubleValue = 0.0d;
        }
        return dDoubleValue + "-" + (d2 != null ? d2.doubleValue() : 10.0d);
    }

    public static String f(String str) {
        return edg.B0(as4.K(str), "+", "%20", false);
    }

    public static k3b g(String str) {
        List listL1 = xcg.l1(str, new char[]{'-'}, 6);
        if (listL1.size() != 2) {
            Integer numG0 = edg.G0(10, str);
            if (numG0 == null) {
                return null;
            }
            int iIntValue = numG0.intValue();
            return new k3b(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
        }
        Integer numH0 = edg.H0((String) listL1.get(0));
        Integer numH1 = edg.H0((String) listL1.get(1));
        k3b k3bVar = new k3b(numH0, numH1);
        if (numH0 == null && numH1 == null) {
            return null;
        }
        return k3bVar;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static omd h(String str, String str2, String str3) {
        Object next;
        k3b k3bVar;
        Double d;
        Double d2;
        omd omdVarA;
        Double d3;
        Double d4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Object next2;
        Object next3;
        bjb.z(str, str2, str3);
        nmd.t.getClass();
        Iterator it = nmd.x.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((nmd) next).q.equals(str));
        nmd nmdVar = (nmd) next;
        if (nmdVar != null) {
            nmd nmdVar2 = nmd.u;
            if (nmdVar != nmdVar2 && nmdVar != nmd.v) {
                nmdVar = null;
            }
            if (nmdVar != null) {
                char[] cArr = {'/'};
                int length = str2.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean zT0 = ze0.t0(cArr, str2.charAt(!z ? i : length));
                    if (z) {
                        if (!zT0) {
                            break;
                        }
                        length--;
                    } else if (zT0) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                List listL1 = xcg.l1(str2.subSequence(i, length + 1).toString(), new char[]{'/'}, 6);
                if (listL1.size() < 2 || !e77.i(listL1.get(0), nmdVar.q)) {
                    k3bVar = null;
                } else {
                    Iterator it2 = nkd.x.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!e77.i(((nkd) next2).q, listL1.get(1)));
                    nkd nkdVar = (nkd) next2;
                    if (nkdVar == null) {
                        k3bVar = null;
                    } else {
                        if (nkdVar.u && nmdVar != nmdVar2) {
                            nkdVar = null;
                        }
                        if (nkdVar != null) {
                            boolean z2 = nkdVar.t;
                            dmd dmdVar = dmd.t;
                            if (z2) {
                                if (listL1.size() >= 3) {
                                    Iterator it3 = dmd.v.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            next3 = null;
                                            break;
                                        }
                                        next3 = it3.next();
                                    } while (!((dmd) next3).q.equals(listL1.get(2)));
                                    dmdVar = (dmd) next3;
                                }
                            } else if (listL1.size() > 2) {
                                dmdVar = null;
                            }
                            if (dmdVar != null) {
                                k3bVar = new k3b(nkdVar, dmdVar);
                            } else {
                                k3bVar = null;
                            }
                        } else {
                            k3bVar = null;
                        }
                    }
                }
                if (k3bVar != null) {
                    omd omdVar = new omd(nmdVar, (nkd) k3bVar.q, (dmd) k3bVar.t, 1048568);
                    ArrayList arrayList = new ArrayList();
                    omd omdVar2 = omdVar;
                    for (String str4 : xcg.l1(str3, new char[]{'&'}, 6)) {
                        if (!xcg.X0(str4)) {
                            String strT1 = xcg.t1(str4, '=');
                            String strQ1 = xcg.q1('=', str4, "");
                            if (a.contains(strT1)) {
                                switch (strT1.hashCode()) {
                                    case -2091923495:
                                        if (strT1.equals("imdb_ratings")) {
                                            k3b k3bVarD = d(strQ1);
                                            if (k3bVarD != null) {
                                                Double d5 = (Double) k3bVarD.q;
                                                d2 = (Double) k3bVarD.t;
                                                d = d5;
                                            } else {
                                                d = null;
                                                d2 = null;
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, d, d2, null, null, null, null, null, null, null, null, 1045503);
                                        }
                                        break;
                                    case -1940301529:
                                        if (strT1.equals("network_ids")) {
                                            List listL2 = xcg.l1(strQ1, new char[]{','}, 6);
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator it4 = listL2.iterator();
                                            while (it4.hasNext()) {
                                                Integer numH0 = edg.H0(xcg.y1((String) it4.next()).toString());
                                                if (numH0 != null) {
                                                    arrayList2.add(numH0);
                                                }
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList2, null, null, null, null, 1015807);
                                        }
                                        break;
                                    case -1249499312:
                                        if (strT1.equals("genres")) {
                                            omdVarA = omd.a(omdVar2, null, null, null, c(strQ1), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                                        }
                                        break;
                                    case -892481550:
                                        if (strT1.equals("status")) {
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c(strQ1), null, null, null, 983039);
                                        }
                                        break;
                                    case -672013586:
                                        if (strT1.equals("tmdb_ratings")) {
                                            k3b k3bVarD2 = d(strQ1);
                                            if (k3bVarD2 != null) {
                                                Double d6 = (Double) k3bVarD2.q;
                                                d4 = (Double) k3bVarD2.t;
                                                d3 = d6;
                                            } else {
                                                d3 = null;
                                                d4 = null;
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, d3, d4, null, null, null, null, null, null, 1036287);
                                        }
                                        break;
                                    case 114851798:
                                        if (strT1.equals("years")) {
                                            k3b k3bVarG = g(strQ1);
                                            if (k3bVarG != null) {
                                                Integer num7 = (Integer) k3bVarG.q;
                                                num2 = (Integer) k3bVarG.t;
                                                num = num7;
                                            } else {
                                                num = null;
                                                num2 = null;
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, num, num2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048527);
                                        }
                                        break;
                                    case 835201947:
                                        if (strT1.equals("runtimes")) {
                                            k3b k3bVarG2 = g(strQ1);
                                            if (k3bVarG2 != null) {
                                                Integer num8 = (Integer) k3bVarG2.q;
                                                num4 = (Integer) k3bVarG2.t;
                                                num3 = num8;
                                            } else {
                                                num3 = null;
                                                num4 = null;
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, num3, num4, null, null, null, null, null, null, null, null, null, null, null, null, 1048383);
                                        }
                                        break;
                                    case 983597686:
                                        if (strT1.equals("ratings")) {
                                            k3b k3bVarG3 = g(strQ1);
                                            if (k3bVarG3 != null) {
                                                Integer num9 = (Integer) k3bVarG3.q;
                                                num6 = (Integer) k3bVarG3.t;
                                                num5 = num9;
                                            } else {
                                                num5 = null;
                                                num6 = null;
                                            }
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, num5, num6, null, null, null, null, null, null, null, null, null, null, 1047807);
                                        }
                                        break;
                                    case 1352637108:
                                        if (strT1.equals("countries")) {
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c(strQ1), null, 786431);
                                        }
                                        break;
                                    case 1494565625:
                                        if (strT1.equals("certifications")) {
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c(strQ1), null, null, null, null, null, 1032191);
                                        }
                                        break;
                                    case 1518327835:
                                        if (strT1.equals("languages")) {
                                            omdVarA = omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c(strQ1), null, null, 917503);
                                        }
                                        break;
                                    default:
                                        continue;
                                }
                                omdVar2 = omdVarA;
                            } else {
                                lra.A(strT1, strQ1, arrayList);
                            }
                        }
                    }
                    return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, 524287);
                }
            }
        }
        return null;
    }

    public static String i(Integer num, Integer num2, int i, int i2) {
        if (num != null) {
            i = num.intValue();
        } else if (num2 == null) {
            return null;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        }
        return i + "-" + i2;
    }
}
