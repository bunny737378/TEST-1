package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class w7d {
    public final kcc a;
    public final mx6 b;
    public final mx6 c;
    public final mx6 d;
    public final deb e;
    public final deb f;
    public final deb g;
    public final boolean h;

    public w7d(kcc kccVar, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, deb debVar, deb debVar2, deb debVar3, boolean z) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        debVar.getClass();
        debVar2.getClass();
        debVar3.getClass();
        this.a = kccVar;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = mx6Var3;
        this.e = debVar;
        this.f = debVar2;
        this.g = debVar3;
        this.h = z;
    }

    public static w7d a(w7d w7dVar, kcc kccVar, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, deb debVar, deb debVar2, deb debVar3, boolean z, int i) {
        if ((i & 1) != 0) {
            kccVar = w7dVar.a;
        }
        kcc kccVar2 = kccVar;
        if ((i & 2) != 0) {
            mx6Var = w7dVar.b;
        }
        mx6 mx6Var4 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = w7dVar.c;
        }
        mx6 mx6Var5 = mx6Var2;
        if ((i & 8) != 0) {
            mx6Var3 = w7dVar.d;
        }
        mx6 mx6Var6 = mx6Var3;
        if ((i & 16) != 0) {
            debVar = w7dVar.e;
        }
        deb debVar4 = debVar;
        if ((i & 32) != 0) {
            debVar2 = w7dVar.f;
        }
        deb debVar5 = debVar2;
        deb debVar6 = (i & 64) != 0 ? w7dVar.g : debVar3;
        boolean z2 = (i & 128) != 0 ? w7dVar.h : z;
        w7dVar.getClass();
        kccVar2.getClass();
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        debVar4.getClass();
        debVar5.getClass();
        debVar6.getClass();
        return new w7d(kccVar2, mx6Var4, mx6Var5, mx6Var6, debVar4, debVar5, debVar6, z2);
    }

    public final int b(kcc kccVar) {
        int iOrdinal = kccVar.ordinal();
        int i = 0;
        if (iOrdinal == 0) {
            mx6 mx6Var = this.b;
            if (mx6Var == null || !mx6Var.isEmpty()) {
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    if (!this.e.contains((a1a) it.next()) && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
                return i;
            }
        } else if (iOrdinal == 1) {
            mx6 mx6Var2 = this.c;
            if (mx6Var2 == null || !mx6Var2.isEmpty()) {
                Iterator<E> it2 = mx6Var2.iterator();
                while (it2.hasNext()) {
                    if (!this.f.contains((i1f) it2.next()) && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
                return i;
            }
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return 0;
            }
            mx6 mx6Var3 = this.d;
            if (mx6Var3 == null || !mx6Var3.isEmpty()) {
                Iterator<E> it3 = mx6Var3.iterator();
                while (it3.hasNext()) {
                    if (!this.g.contains((i1f) it3.next()) && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
                return i;
            }
        }
        return 0;
    }

    public final deb c() {
        return this.g;
    }

    public final mx6 d() {
        return this.d;
    }

    public final deb e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7d)) {
            return false;
        }
        w7d w7dVar = (w7d) obj;
        return this.a == w7dVar.a && e77.i(this.b, w7dVar.b) && e77.i(this.c, w7dVar.c) && e77.i(this.d, w7dVar.d) && e77.i(this.e, w7dVar.e) && e77.i(this.f, w7dVar.f) && e77.i(this.g, w7dVar.g) && this.h == w7dVar.h;
    }

    public final mx6 f() {
        return this.b;
    }

    public final deb g() {
        return this.f;
    }

    public final mx6 h() {
        return this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + ee6.f(this.g, ee6.f(this.f, ee6.f(this.e, fk2.d(this.d, fk2.d(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReorderProgressTabsUiState(selectedScope=");
        sb.append(this.a);
        sb.append(", movieOrder=");
        sb.append(this.b);
        sb.append(", showOrder=");
        fk2.w(sb, this.c, ", animeOrder=", this.d, ", movieDisabled=");
        sb.append(this.e);
        sb.append(", showDisabled=");
        sb.append(this.f);
        sb.append(", animeDisabled=");
        sb.append(this.g);
        sb.append(", showAnime=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w7d() {
        deb debVar = deb.v;
        kcc kccVar = kcc.q;
        dvf dvfVar = dvf.t;
        this(kccVar, dvfVar, dvfVar, dvfVar, debVar, debVar, debVar, false);
    }
}
