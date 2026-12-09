package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sth {
    public static final rth Companion = new rth();
    public static final zj7[] e = {null, e77.H(ip7.t, new psh(2)), null, null};
    public final String a;
    public final List b;
    public final h3i c;
    public final pth d;

    public /* synthetic */ sth(int i, String str, List list, h3i h3iVar, pth pthVar) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, qth.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        this.c = h3iVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = pthVar;
        }
    }

    public final String a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final h3i c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sth)) {
            return false;
        }
        sth sthVar = (sth) obj;
        return e77.i(this.a, sthVar.a) && e77.i(this.b, sthVar.b) && e77.i(this.c, sthVar.c) && e77.i(this.d, sthVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        pth pthVar = this.d;
        return iHashCode2 + (pthVar != null ? pthVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktCastMember(character=" + this.a + ", characters=" + this.b + ", person=" + this.c + ", images=" + this.d + ")";
    }
}
