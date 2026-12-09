package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x3f {
    public static final w3f Companion = new w3f();
    public static final zj7[] d;
    public final List a;
    public final List b;
    public final List c;

    static {
        s1e s1eVar = new s1e((byte) 25);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{e77.H(ip7Var, s1eVar), e77.H(ip7Var, new s1e((byte) 26)), e77.H(ip7Var, new s1e((byte) 27))};
    }

    public /* synthetic */ x3f(int i, List list, List list2, List list3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.c;
    }

    public final List c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3f)) {
            return false;
        }
        x3f x3fVar = (x3f) obj;
        return e77.i(this.a, x3fVar.a) && e77.i(this.b, x3fVar.b) && e77.i(this.c, x3fVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("SimklAllItemsDto(shows=", ", anime=", ", movies=", this.a, this.b), this.c);
    }
}
