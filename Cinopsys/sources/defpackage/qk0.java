package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qk0 {
    public static final cvg a = new cvg(new q10((byte) 12));
    public static final cvg b = new cvg(new q10((byte) 13));

    public static String a(float f, float f2, float f3) {
        Object objPrevious;
        String strC = sk0.c(f, f2, f3, new p60((byte) 10));
        if (strC != null) {
            return strC;
        }
        List list = xj0.b;
        list.getClass();
        Iterator it = new sdd(list).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((qdd) it).t;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            List<float[]> list2 = (List) ((Map) b.getValue()).get((String) objPrevious);
            if (list2 != null) {
                boolean z = false;
                for (float[] fArr : list2) {
                    int length = fArr.length - 2;
                    for (int i = 0; i < fArr.length; i += 2) {
                        float f4 = fArr[i];
                        float f5 = fArr[i + 1];
                        float f6 = fArr[length];
                        float f7 = fArr[length + 1];
                        if ((f5 > f2) != (f7 > f2)) {
                            if (f < (((f2 - f5) * (f6 - f4)) / (f7 - f5)) + f4) {
                                z = !z;
                            }
                        }
                        length = i;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        return (String) objPrevious;
    }

    public static final double b(m1d m1dVar, String str) {
        c(m1dVar, str);
        int i = m1dVar.q;
        if (i < str.length() && (str.charAt(m1dVar.q) == '-' || str.charAt(m1dVar.q) == '+')) {
            m1dVar.q++;
        }
        while (m1dVar.q < str.length() && Character.isDigit(str.charAt(m1dVar.q))) {
            m1dVar.q++;
        }
        if (m1dVar.q < str.length() && str.charAt(m1dVar.q) == '.') {
            m1dVar.q++;
            while (m1dVar.q < str.length() && Character.isDigit(str.charAt(m1dVar.q))) {
                m1dVar.q++;
            }
        }
        int i2 = m1dVar.q;
        if (i2 > i) {
            return Double.parseDouble(str.substring(i, i2));
        }
        ds.g(tb2.l("number expected at ", i, " in \"", str, "\""));
        return 0.0d;
    }

    public static final void c(m1d m1dVar, String str) {
        while (m1dVar.q < str.length()) {
            if (str.charAt(m1dVar.q) != ' ' && str.charAt(m1dVar.q) != ',') {
                return;
            } else {
                m1dVar.q++;
            }
        }
    }
}
