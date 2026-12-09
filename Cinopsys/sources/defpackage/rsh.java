package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rsh {
    public static final List a = bn1.O(new z1d("[?&]v=([A-Za-z0-9_-]{11})"), new z1d("youtu\\.be/([A-Za-z0-9_-]{11})"));

    public static final String a(String str) {
        String str2;
        if (xcg.X0(str)) {
            return null;
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ol8 ol8VarA = ((z1d) it.next()).a(0, str);
            if (ol8VarA != null && (str2 = (String) ql2.N0(1, ol8VarA.a())) != null) {
                return str2;
            }
        }
        return null;
    }
}
