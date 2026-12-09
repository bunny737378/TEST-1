package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vgf {
    public final i23 a = new i23();

    public final boolean a(String str) {
        str.getClass();
        Long l = (Long) this.a.c(str);
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        gu3 gu3Var = gu3.a;
        return gu3.A() - jLongValue <= 21600000;
    }

    public final void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.a.g((String) it.next(), Long.valueOf(jA));
        }
    }
}
