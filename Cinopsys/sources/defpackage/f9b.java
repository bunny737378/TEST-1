package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f9b {
    public static final e9b Companion = new e9b();
    public static final zj7[] d = {null, e77.H(ip7.t, new gq9(24)), null};
    public final String a;
    public final List b;
    public final String c;

    public /* synthetic */ f9b(int i, String str, List list, String str2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, d9b.a.e());
            throw null;
        }
        this.a = str;
        this.b = list;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9b)) {
            return false;
        }
        f9b f9bVar = (f9b) obj;
        return e77.i(this.a, f9bVar.a) && e77.i(this.b, f9bVar.b) && e77.i(this.c, f9bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Tier(id=");
        sb.append(this.a);
        sb.append(", packageIds=");
        sb.append(this.b);
        sb.append(", defaultPackageId=");
        return tb2.p(sb, this.c, ')');
    }
}
