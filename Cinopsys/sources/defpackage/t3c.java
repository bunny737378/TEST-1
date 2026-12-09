package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t3c {
    public final m9c a;
    public final i1g b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final deb f;
    public final deb g;
    public final deb h;

    public t3c(m9c m9cVar, i1g i1gVar, boolean z, deb debVar, deb debVar2, deb debVar3, int i) {
        this((i & 1) != 0 ? m9c.v : m9cVar, (i & 2) != 0 ? i1g.t : i1gVar, "", false, (i & 16) != 0 ? false : z, (i & 32) != 0 ? deb.v : debVar, (i & 64) != 0 ? deb.v : debVar2, (i & 128) != 0 ? deb.v : debVar3);
    }

    public static t3c a(t3c t3cVar, m9c m9cVar, i1g i1gVar, String str, boolean z, boolean z2, deb debVar, deb debVar2, deb debVar3, int i) {
        if ((i & 1) != 0) {
            m9cVar = t3cVar.a;
        }
        m9c m9cVar2 = m9cVar;
        if ((i & 2) != 0) {
            i1gVar = t3cVar.b;
        }
        i1g i1gVar2 = i1gVar;
        if ((i & 4) != 0) {
            str = t3cVar.c;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = t3cVar.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = t3cVar.e;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            debVar = t3cVar.f;
        }
        deb debVar4 = debVar;
        deb debVar5 = (i & 64) != 0 ? t3cVar.g : debVar2;
        deb debVar6 = (i & 128) != 0 ? t3cVar.h : debVar3;
        t3cVar.getClass();
        m9cVar2.getClass();
        i1gVar2.getClass();
        str2.getClass();
        debVar4.getClass();
        debVar5.getClass();
        debVar6.getClass();
        return new t3c(m9cVar2, i1gVar2, str2, z3, z4, debVar4, debVar5, debVar6);
    }

    public final deb b() {
        return this.f;
    }

    public final deb c() {
        return this.h;
    }

    public final deb d() {
        return this.g;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3c)) {
            return false;
        }
        t3c t3cVar = (t3c) obj;
        return this.a == t3cVar.a && this.b == t3cVar.b && e77.i(this.c, t3cVar.c) && this.d == t3cVar.d && this.e == t3cVar.e && e77.i(this.f, t3cVar.f) && e77.i(this.g, t3cVar.g) && e77.i(this.h, t3cVar.h);
    }

    public final boolean f() {
        return this.d;
    }

    public final int hashCode() {
        return this.h.hashCode() + ee6.f(this.g, ee6.f(this.f, tb2.d(tb2.d(bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressFilterState(sortOption=");
        sb.append(this.a);
        sb.append(", sortDirection=");
        sb.append(this.b);
        sb.append(", searchQuery=");
        bvc.x(this.c, ", showReleasedOnly=", ", showOnHoldOnly=", sb, this.d);
        sb.append(this.e);
        sb.append(", disabledStatuses=");
        sb.append(this.f);
        sb.append(", selectedProviderIds=");
        sb.append(this.g);
        sb.append(", selectedGenres=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public t3c(m9c m9cVar, i1g i1gVar, String str, boolean z, boolean z2, deb debVar, deb debVar2, deb debVar3) {
        m9cVar.getClass();
        i1gVar.getClass();
        debVar.getClass();
        debVar2.getClass();
        debVar3.getClass();
        this.a = m9cVar;
        this.b = i1gVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = debVar;
        this.g = debVar2;
        this.h = debVar3;
    }
}
