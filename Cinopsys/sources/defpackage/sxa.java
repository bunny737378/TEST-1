package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sxa {
    public final List a;
    public final List b;

    public sxa(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sxa)) {
            return false;
        }
        sxa sxaVar = (sxa) obj;
        return e77.i(this.a, sxaVar.a) && e77.i(this.b, sxaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MediaIds(shows=" + this.a + ", movies=" + this.b + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ sxa() {
        mp4 mp4Var = mp4.q;
        this(mp4Var, mp4Var);
    }
}
