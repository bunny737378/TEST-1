package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cq2 {
    public static final z1d a = new z1d("\\[/?spoiler]", a2d.t);
    public static final z1d b = new z1d("\\[([^\\]]*)]\\([^)]*\\)");
    public static final z1d c = new z1d("(?m)^>\\s?");
    public static final z1d d = new z1d("\\*\\*|~~|`|__");
    public static final z1d e = new z1d("\\*(\\S(?:[^*]*\\S)?)\\*");
    public static final z1d f = new z1d("\\s+");

    public static final List a(yth ythVar, String str) {
        String str2;
        rei reiVar;
        String str3;
        ythVar.getClass();
        str.getClass();
        oei oeiVar = ythVar.m;
        String str4 = null;
        if (oeiVar == null || (str2 = oeiVar.a) == null || xcg.X0(str2)) {
            str2 = null;
        }
        if (oeiVar != null && (reiVar = oeiVar.h) != null && (str3 = reiVar.a) != null && !xcg.X0(str3)) {
            str4 = str3;
        }
        List listM0 = ze0.M0(new String[]{str2, str4});
        ArrayList arrayList = new ArrayList(rl2.t0(listM0, 10));
        ArrayList arrayList2 = (ArrayList) listM0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(str + ":" + lowerCase);
        }
        return ql2.y1(ql2.C1(arrayList));
    }

    public static final String b(yth ythVar, String str) {
        ythVar.getClass();
        str.getClass();
        return str + ":" + ythVar.a;
    }
}
