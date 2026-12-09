package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qug {
    public final rmg a;
    public final List b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public qug(rmg rmgVar, List list, int i) {
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 8) == 0;
        boolean z3 = (i & 16) == 0;
        boolean z4 = (i & 32) == 0;
        rmgVar.getClass();
        list.getClass();
        this.a = rmgVar;
        this.b = list;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qug)) {
            return false;
        }
        qug qugVar = (qug) obj;
        return this.a == qugVar.a && e77.i(this.b, qugVar.b) && this.c == qugVar.c && this.d == qugVar.d && this.e == qugVar.e && this.f == qugVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + tb2.d(tb2.d(tb2.d(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncTask(operationType=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", isStopOnFailure=");
        ee6.t(sb, this.c, ", isComment=", this.d, ", isNote=");
        return lra.s(sb, this.e, ", isScrobbleStop=", this.f, ")");
    }
}
