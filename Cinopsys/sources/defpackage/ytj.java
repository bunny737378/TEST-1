package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ytj {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final Set d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final o37 h;

    public ytj(int i, boolean z, boolean z2, Set set, boolean z3, boolean z4, boolean z5, o37 o37Var) {
        set.getClass();
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = set;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = o37Var;
    }

    public final boolean a() {
        return this.e;
    }

    public final Set b() {
        return this.d;
    }

    public final boolean c() {
        return this.f;
    }

    public final boolean d() {
        return this.g;
    }

    public final boolean e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ytj)) {
            return false;
        }
        ytj ytjVar = (ytj) obj;
        return this.a == ytjVar.a && this.b == ytjVar.b && this.c == ytjVar.c && e77.i(this.d, ytjVar.d) && this.e == ytjVar.e && this.f == ytjVar.f && this.g == ytjVar.g && e77.i(this.h, ytjVar.h);
    }

    public final boolean f() {
        return this.b;
    }

    public final o37 g() {
        return this.h;
    }

    public final int h() {
        return this.a;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(tb2.d((this.d.hashCode() + tb2.d(tb2.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g);
        o37 o37Var = this.h;
        return iD + (o37Var == null ? 0 : o37Var.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrPageEffect(skipped=");
        sb.append(this.a);
        sb.append(", needRatings=");
        sb.append(this.b);
        sb.append(", needNotes=");
        sb.append(this.c);
        sb.append(", dirtyLists=");
        sb.append(this.d);
        sb.append(", commentsChanged=");
        ee6.t(sb, this.e, ", favoritesChanged=", this.f, ", followedChanged=");
        sb.append(this.g);
        sb.append(", newestFollowAt=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
