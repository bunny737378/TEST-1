package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aud {
    public static final z1d a = new z1d("\\(?((?:19|20)\\d{2})\\)?");

    public static final ogk a(String str) {
        List listN;
        String str2;
        str.getClass();
        String string = xcg.y1(str).toString();
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        string.getClass();
        int i = 0;
        xcg.j1(0);
        Matcher matcher = patternCompile.matcher(string);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(string.subSequence(iEnd, string.length()).toString());
            listN = arrayList;
        } else {
            listN = bn1.N(string.toString());
        }
        if (listN.size() >= 2) {
            Iterator it = bn1.O(Integer.valueOf(listN.size() - 1), 0).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                ol8 ol8VarD = a.d((CharSequence) listN.get(iIntValue));
                if (ol8VarD != null && (str2 = (String) ((ml8) ol8VarD.a()).get(1)) != null) {
                    int i2 = Integer.parseInt(str2);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listN) {
                        int i3 = i + 1;
                        if (i < 0) {
                            bn1.b0();
                            throw null;
                        }
                        if (i != iIntValue) {
                            arrayList2.add(obj);
                        }
                        i = i3;
                    }
                    return new ogk(ql2.R0(arrayList2, " ", null, null, null, 62), i2);
                }
            }
        }
        return null;
    }

    public static final ArrayList b(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = ((qh9) obj).d;
            if (num == null || num.intValue() != i) {
                arrayList3.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return ql2.f1(arrayList2, arrayList3);
    }
}
