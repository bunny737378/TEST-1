package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b2d {
    public static final Map a = jk8.S(new k3b("JP", "ja"), new k3b("KR", "ko"), new k3b("CN", "zh"), new k3b("HK", "zh"), new k3b("TW", "zh"), new k3b("SG", "zh"), new k3b("FR", "fr"), new k3b("DE", "de"), new k3b("AT", "de"), new k3b("CH", "de"), new k3b("ES", "es"), new k3b("MX", "es"), new k3b("AR", "es"), new k3b("CO", "es"), new k3b("CL", "es"), new k3b("PE", "es"), new k3b("IT", "it"), new k3b("BR", "pt"), new k3b("PT", "pt"), new k3b("RU", "ru"), new k3b("IN", "hi"), new k3b("ID", "id"), new k3b("TH", "th"), new k3b("TR", "tr"), new k3b("PL", "pl"), new k3b("VN", "vi"), new k3b("NL", "nl"), new k3b("BE", "nl"), new k3b("SE", "sv"), new k3b("NO", "no"), new k3b("DK", "da"), new k3b("FI", "fi"), new k3b("GR", "el"), new k3b("CZ", "cs"), new k3b("HU", "hu"), new k3b("RO", "ro"), new k3b("UA", "uk"), new k3b("SA", "ar"), new k3b("AE", "ar"), new k3b("EG", "ar"), new k3b("IL", "he"), new k3b("US", "en"), new k3b("GB", "en"), new k3b("AU", "en"), new k3b("CA", "en"), new k3b("NZ", "en"), new k3b("IE", "en"));

    public static List a(String str, String str2, List list) {
        list.getClass();
        String strT1 = xcg.t1(str, '-');
        Locale locale = Locale.ROOT;
        String lowerCase = strT1.toLowerCase(locale);
        lowerCase.getClass();
        String str3 = null;
        if (xcg.X0(lowerCase)) {
            lowerCase = null;
        }
        if (str2 != null) {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                String upperCase = str2.toUpperCase(locale);
                upperCase.getClass();
                str3 = (String) a.get(upperCase);
            }
        }
        return ql2.n1(ql2.n1(list, new fvc((byte) 4)), new u45(lowerCase, str3, (byte) 3));
    }

    public static List b(List list, hg7 hg7Var, nd3 nd3Var) {
        list.getClass();
        hg7Var.getClass();
        nd3Var.getClass();
        return a(((kb0) hg7Var.e.q.getValue()).t, (String) nd3Var.b.q.getValue(), list);
    }

    public static String c(v2 v2Var, String str) {
        Object next;
        v2Var.getClass();
        String strD = d(v2Var, str, "w1280");
        if (strD != null) {
            return strD;
        }
        Iterator<E> it = v2Var.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str2 = ((ejh) next).e;
            if (str2 != null && !xcg.X0(str2)) {
                break;
            }
        }
        ejh ejhVar = (ejh) next;
        if (ejhVar != null) {
            return ejhVar.a("w1280");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public static String d(v2 v2Var, String str, String str2) {
        String str3;
        Object next;
        String str4;
        v2Var.getClass();
        if (str == null) {
            str3 = null;
        } else {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                str3 = (String) a.get(upperCase);
            } else {
                str3 = null;
            }
        }
        if (str3 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : v2Var) {
                ejh ejhVar = (ejh) obj;
                String str5 = ejhVar.e;
                if (str5 != null && !xcg.X0(str5) && (str4 = ejhVar.d) != null && str4.equalsIgnoreCase(str3)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Integer num = ((ejh) next).g;
                    int iIntValue = num != null ? num.intValue() : 0;
                    do {
                        Object next2 = it.next();
                        Integer num2 = ((ejh) next2).g;
                        int iIntValue2 = num2 != null ? num2.intValue() : 0;
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            ejh ejhVar2 = (ejh) next;
            if (ejhVar2 != null) {
                return ejhVar2.a(str2);
            }
        }
        return null;
    }
}
