package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k3c {
    public final t3c a;
    public final u3c b;
    public final List c;
    public final List d;
    public final List e;
    public final boolean f;

    public k3c(th9 th9Var, t3c t3cVar, u3c u3cVar, List list, List list2, List list3, boolean z) {
        th9Var.getClass();
        t3cVar.getClass();
        list.getClass();
        this.a = t3cVar;
        this.b = u3cVar;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = z;
    }

    public final int a() {
        boolean z;
        Boolean boolValueOf = Boolean.valueOf(b());
        t3c t3cVar = this.a;
        int i = 0;
        List list = this.c;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (t3cVar.f.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        boolean z2 = this.f;
        List listO = bn1.O(boolValueOf, boolValueOf2, Boolean.valueOf(z2 && !t3cVar.h.isEmpty()), Boolean.valueOf(z2 && !t3cVar.g.isEmpty()));
        if (listO.isEmpty()) {
            return 0;
        }
        Iterator it2 = listO.iterator();
        while (it2.hasNext()) {
            if (((Boolean) it2.next()).booleanValue() && (i = i + 1) < 0) {
                bn1.a0();
                throw null;
            }
        }
        return i;
    }

    public final boolean b() {
        u3c u3cVar = this.b;
        int i = u3cVar == null ? -1 : j3c.a[u3cVar.ordinal()];
        if (i == -1) {
            return false;
        }
        t3c t3cVar = this.a;
        if (i == 1 || i == 2) {
            return t3cVar.e;
        }
        if (i == 3 || i == 4) {
            return t3cVar.d;
        }
        qp3.c();
        return false;
    }
}
