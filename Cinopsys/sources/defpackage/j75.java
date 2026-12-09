package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j75 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    public j75(List list, List list2, List list3, List list4, List list5, List list6) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j75)) {
            return false;
        }
        j75 j75Var = (j75) obj;
        return e77.i(this.a, j75Var.a) && e77.i(this.b, j75Var.b) && e77.i(this.c, j75Var.c) && e77.i(this.d, j75Var.d) && e77.i(this.e, j75Var.e) && e77.i(this.f, j75Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.f(bjb.f(bjb.f(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("LocalFavourites(movies=", ", shows=", ", all=", this.a, this.b);
        b3.y(sbK, this.c, ", seasons=", this.d, ", episodes=");
        sbK.append(this.e);
        sbK.append(", people=");
        sbK.append(this.f);
        sbK.append(")");
        return sbK.toString();
    }
}
