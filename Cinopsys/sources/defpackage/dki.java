package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dki implements yc7 {
    public final kg2 q;
    public final String t;
    public final ld7 u;
    public volatile List v;

    public dki(kg2 kg2Var) {
        this.q = kg2Var;
        e77.H(ip7.t, new bf0(this, (byte) 27));
        this.t = "PluginConfigT";
        this.u = ld7.q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dki)) {
            return false;
        }
        dki dkiVar = (dki) obj;
        return e77.i(this.t, dkiVar.t) && this.q.equals(dkiVar.q);
    }

    public final int hashCode() {
        return this.t.hashCode() + (this.q.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.u.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(this.t);
        return sb.toString();
    }
}
