package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zbj {
    public final o6k a;
    public final List b;
    public final List c;
    public final List d;

    public zbj(o6k o6kVar, List list, List list2, List list3) {
        o6kVar.getClass();
        list.getClass();
        list2.getClass();
        this.a = o6kVar;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    public final o6k a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbj)) {
            return false;
        }
        zbj zbjVar = (zbj) obj;
        return e77.i(this.a, zbjVar.a) && e77.i(this.b, zbjVar.b) && e77.i(this.c, zbjVar.c) && e77.i(this.d, zbjVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.f(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "WetrakrBuilt(body=" + this.a + ", sent=" + this.b + ", unsendable=" + this.c + ", waiting=" + this.d + ")";
    }
}
