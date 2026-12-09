package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g4i {
    public static final f4i Companion = new f4i();
    public static final zj7[] d = {e77.H(ip7.t, new u3i(5)), null, null};
    public final List a;
    public final Integer b;
    public final hai c;

    public /* synthetic */ g4i(int i, List list, Integer num, hai haiVar) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, e4i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = haiVar;
    }

    public final Integer a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final hai c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4i)) {
            return false;
        }
        g4i g4iVar = (g4i) obj;
        return e77.i(this.a, g4iVar.a) && e77.i(this.b, g4iVar.b) && e77.i(this.c, g4iVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TraktPersonShowCrewCredit(jobs=" + this.a + ", episodeCount=" + this.b + ", show=" + this.c + ")";
    }
}
