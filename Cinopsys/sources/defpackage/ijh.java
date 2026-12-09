package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ijh {
    public static final hjh Companion = new hjh();
    public static final zj7[] f;
    public final Integer a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    static {
        bdh bdhVar = new bdh((byte) 22);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{null, e77.H(ip7Var, bdhVar), e77.H(ip7Var, new bdh((byte) 23)), e77.H(ip7Var, new bdh((byte) 24)), e77.H(ip7Var, new bdh((byte) 25))};
    }

    public /* synthetic */ ijh(int i, Integer num, List list, List list2, List list3, List list4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list4;
        }
    }

    public final List a() {
        int i;
        Iterable iterable = this.b;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((ejh) next).e;
            if (((str == null || xcg.X0(str)) ? 1 : 0) == 0) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((ejh) obj).e)) {
                arrayList2.add(obj);
            }
        }
        return ql2.n1(arrayList2, new y8f((byte) 20));
    }

    public final List b() {
        int i;
        Iterable iterable = this.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((ejh) next).e;
            if (((str == null || xcg.X0(str)) ? 1 : 0) == 0) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((ejh) obj).e)) {
                arrayList2.add(obj);
            }
        }
        return ql2.n1(arrayList2, new y8f((byte) 21));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ijh)) {
            return false;
        }
        ijh ijhVar = (ijh) obj;
        return e77.i(this.a, ijhVar.a) && e77.i(this.b, ijhVar.b) && e77.i(this.c, ijhVar.c) && e77.i(this.d, ijhVar.d) && e77.i(this.e, ijhVar.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.d;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.e;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbImagesResponse(id=");
        sb.append(this.a);
        sb.append(", backdrops=");
        sb.append(this.b);
        sb.append(", logos=");
        b3.y(sb, this.c, ", posters=", this.d, ", profiles=");
        return ee6.i(")", sb, this.e);
    }
}
