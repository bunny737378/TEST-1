package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yz4 {
    public static final xz4 Companion = new xz4();
    public static final zj7[] b = {e77.H(ip7.t, new ee4(10))};
    public final List a;

    public /* synthetic */ yz4(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, wz4.a.e());
            throw null;
        }
    }

    public final ArrayList a() {
        List list = this.a;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((fy0) it.next()).hashCode()));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yz4) && e77.i(this.a, ((yz4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "EventsRequest(events=" + this.a + ')';
    }

    public yz4(ArrayList arrayList) {
        this.a = arrayList;
    }
}
