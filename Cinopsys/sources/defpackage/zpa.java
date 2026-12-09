package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zpa {
    public static final z1d a = new z1d("^(movie|show)_([0-9]{1,9})$");

    public static final Integer a(String str) {
        Integer numG0;
        if (str != null) {
            int length = str.length();
            if (1 > length || length >= 10) {
                str = null;
                break;
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('0' > cCharAt || cCharAt >= ':') {
                    str = null;
                    break;
                }
            }
            if (str != null && (numG0 = edg.G0(10, str)) != null && numG0.intValue() > 0) {
                return numG0;
            }
        }
        return null;
    }

    public static final String b(String str) {
        if (str == null) {
            str = "";
        }
        List listL1 = xcg.l1(str, new char[]{'&'}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listL1.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int iT0 = xcg.T0(str2, '=', 0, 6);
            k3b k3bVar = iT0 > 0 ? new k3b(str2.substring(0, iT0), str2.substring(iT0 + 1)) : null;
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        Map mapB0 = jk8.b0(arrayList);
        if (e77.i(mapB0.get("utm_source"), "website") && e77.i(mapB0.get("utm_campaign"), "open")) {
            String str3 = (String) mapB0.get("utm_content");
            ol8 ol8VarD = a.d(str3 != null ? str3 : "");
            if (ol8VarD != null) {
                String str4 = (String) ((ml8) ol8VarD.a()).get(1);
                Integer numA = a((String) ((ml8) ol8VarD.a()).get(2));
                if (numA != null) {
                    return "cinopsys://" + str4 + "?tmdb=" + numA.intValue();
                }
            }
        }
        return null;
    }

    public static final String c(String str, String str2, tv3 tv3Var) {
        Integer numG0;
        Integer numG1;
        Integer num = null;
        if (str.equals("cinopsysapp.com")) {
            if (e77.i(str2 != null ? xcg.A1(str2, '/') : null, "/open")) {
                Integer numA = a((String) tv3Var.j("movie"));
                if (numA != null) {
                    return bjb.C(numA.intValue(), "cinopsys://movie?tmdb=");
                }
                Integer numA2 = a((String) tv3Var.j("show"));
                if (numA2 != null) {
                    int iIntValue = numA2.intValue();
                    String str3 = (String) tv3Var.j("season");
                    if (str3 == null || (numG0 = edg.G0(10, str3)) == null || numG0.intValue() < 0) {
                        numG0 = null;
                    }
                    String str4 = (String) tv3Var.j("episode");
                    if (str4 != null && (numG1 = edg.G0(10, str4)) != null && numG1.intValue() > 0) {
                        num = numG1;
                    }
                    StringBuilder sb = new StringBuilder(bjb.C(iIntValue, "cinopsys://show?tmdb="));
                    if (numG0 != null) {
                        sb.append("&season=" + numG0);
                        if (num != null) {
                            sb.append("&episode=" + num);
                        }
                    }
                    return sb.toString();
                }
            }
        }
        return null;
    }
}
