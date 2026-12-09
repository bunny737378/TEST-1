package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b40 implements CharSequence {
    public static final /* synthetic */ int w = 0;
    public final List q;
    public final String t;
    public final ArrayList u;
    public final ArrayList v;

    static {
        pq6 pq6Var = knd.a;
    }

    public b40(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.q = list;
        this.t = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                a40 a40Var = (a40) list.get(i);
                Object obj = a40Var.a;
                if (obj instanceof f2g) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(a40Var);
                } else if (obj instanceof t3b) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(a40Var);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.u = arrayList;
        this.v = arrayList2;
        List listN1 = arrayList2 != null ? ql2.n1(arrayList2, new pk5((byte) 8)) : null;
        if (listN1 == null || listN1.isEmpty()) {
            return;
        }
        int i2 = ((a40) ql2.K0(listN1)).c;
        z2a z2aVar = m47.a;
        z2a z2aVar2 = new z2a(1);
        z2aVar2.a(i2);
        int size2 = listN1.size();
        for (int i3 = 1; i3 < size2; i3++) {
            a40 a40Var2 = (a40) listN1.get(i3);
            while (z2aVar2.b != 0) {
                int iD = z2aVar2.d();
                if (a40Var2.b < iD) {
                    int i4 = a40Var2.c;
                    if (i4 <= iD) {
                        break;
                    }
                    k17.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iD);
                    break;
                }
                z2aVar2.e(z2aVar2.b - 1);
            }
            z2aVar2.a(a40Var2.c);
        }
    }

    public final List a(int i) {
        List list = this.q;
        if (list == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            a40 a40Var = (a40) obj;
            if ((a40Var.a instanceof pv7) && c40.b(0, i, a40Var.b, a40Var.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b(int i, String str) {
        List list = this.q;
        if (list == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a40 a40Var = (a40) list.get(i2);
            if ((a40Var.a instanceof jcg) && e77.i(str, a40Var.d) && c40.b(0, i, a40Var.b, a40Var.c)) {
                arrayList.add(a7e.h1(a40Var));
            }
        }
        return arrayList;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final b40 subSequence(int i, int i2) {
        if (i > i2) {
            k17.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.t;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        b40 b40Var = c40.a;
        if (i > i2) {
            k17.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.q;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                a40 a40Var = (a40) list.get(i3);
                int i4 = a40Var.b;
                int i5 = a40Var.c;
                if (c40.b(i, i2, i4, i5)) {
                    arrayList2.add(new a40(Math.max(i, a40Var.b) - i, Math.min(i2, i5) - i, a40Var.a, a40Var.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new b40(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.t.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) obj;
        return e77.i(this.t, b40Var.t) && e77.i(this.q, b40Var.q);
    }

    public final int hashCode() {
        int iHashCode = this.t.hashCode() * 31;
        List list = this.q;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.t.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.t;
    }

    public /* synthetic */ b40(String str) {
        this(str, mp4.q);
    }

    public b40(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
