package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qxa {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    public qxa(List list, List list2, List list3, List list4, List list5, List list6) {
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

    public final List a() {
        return this.c;
    }

    public final List b() {
        return this.e;
    }

    public final List c() {
        return this.a;
    }

    public final List d() {
        return this.f;
    }

    public final List e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxa)) {
            return false;
        }
        qxa qxaVar = (qxa) obj;
        return e77.i(this.a, qxaVar.a) && e77.i(this.b, qxaVar.b) && e77.i(this.c, qxaVar.c) && e77.i(this.d, qxaVar.d) && e77.i(this.e, qxaVar.e) && e77.i(this.f, qxaVar.f);
    }

    public final List f() {
        return this.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.f(bjb.f(bjb.f(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("FavouritesSnapshot(movies=", ", shows=", ", all=", this.a, this.b);
        b3.y(sbK, this.c, ", seasons=", this.d, ", episodes=");
        sbK.append(this.e);
        sbK.append(", people=");
        sbK.append(this.f);
        sbK.append(")");
        return sbK.toString();
    }
}
