package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ycg extends bf3 {
    public static String l0(String str, String str2) {
        return d9e.U(new hgi(new lv7(str, (byte) 2), new b5f(str2, (byte) 16)), "\n");
    }

    public static String m0(String str) {
        List listC1 = xcg.c1(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC1) {
            if (!xcg.X0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!jn4.P(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) ql2.Z0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listC1.size();
        f9g f9gVar = new f9g((byte) 7);
        int size2 = listC1.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listC1.iterator();
        while (true) {
            String str3 = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                ql2.Q0(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            String str4 = (String) next;
            if (((i != 0 && i != size2) || !xcg.X0(str4)) && (str3 = (String) f9gVar.j(xcg.M0(iIntValue, str4))) == null) {
                str3 = str4;
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i3;
        }
    }

    public static String n0(String str) {
        String str2;
        if (xcg.X0("|")) {
            ds.i("marginPrefix must be non-blank string.");
            return null;
        }
        List listC1 = xcg.c1(str);
        int length = str.length();
        listC1.size();
        f9g f9gVar = new f9g((byte) 7);
        int size = listC1.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listC1) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i == 0 || i == size) && xcg.X0(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!jn4.P(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 == -1 || !edg.D0(i3, str3, "|", false)) ? null : str3.substring("|".length() + i3);
                if (strSubstring != null && (str2 = (String) f9gVar.j(strSubstring)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        ql2.Q0(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }
}
