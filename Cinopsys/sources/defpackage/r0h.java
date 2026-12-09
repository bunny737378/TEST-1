package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r0h implements CharSequence {
    public final List q;
    public final b4h t;
    public final CharSequence u;
    public final long v;
    public final h5h w;
    public final k3b x;

    public r0h(CharSequence charSequence, long j, h5h h5hVar, k3b k3bVar, List list, List list2, b4h b4hVar, int i) {
        h5hVar = (i & 4) != 0 ? null : h5hVar;
        k3bVar = (i & 8) != 0 ? null : k3bVar;
        list = (i & 16) != 0 ? null : list;
        b4hVar = (i & 64) != 0 ? null : b4hVar;
        this.q = list;
        this.t = b4hVar;
        this.u = charSequence instanceof r0h ? ((r0h) charSequence).u : charSequence;
        this.v = ual.s(charSequence.length(), j);
        this.w = h5hVar != null ? new h5h(ual.s(charSequence.length(), h5hVar.a)) : null;
        this.x = k3bVar != null ? new k3b(k3bVar.q, new h5h(ual.s(charSequence.length(), ((h5h) k3bVar.t).a))) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.u.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r0h.class != obj.getClass()) {
            return false;
        }
        r0h r0hVar = (r0h) obj;
        if (h5h.c(this.v, r0hVar.v) && e77.i(this.w, r0hVar.w) && e77.i(this.x, r0hVar.x) && e77.i(this.q, r0hVar.q)) {
            return edg.s0(this.u, r0hVar.u) && e77.i(this.t, r0hVar.t);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.u.hashCode() * 31;
        int i = h5h.c;
        int iD = bjb.d(iHashCode, 31, this.v);
        h5h h5hVar = this.w;
        int iHashCode2 = (iD + (h5hVar != null ? Long.hashCode(h5hVar.a) : 0)) * 31;
        k3b k3bVar = this.x;
        int iHashCode3 = (iHashCode2 + (k3bVar != null ? k3bVar.hashCode() : 0)) * 31;
        List list = this.q;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        b4h b4hVar = this.t;
        return iHashCode4 + (b4hVar != null ? b4hVar.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.u.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.u.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.u.toString();
    }
}
