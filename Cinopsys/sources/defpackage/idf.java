package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class idf implements jdf {
    public final List a;
    public final boolean b;

    public idf(List list, boolean z) {
        list.getClass();
        this.a = list;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idf)) {
            return false;
        }
        idf idfVar = (idf) obj;
        return e77.i(this.a, idfVar.a) && this.b == idfVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Read(lists=" + this.a + ", complete=" + this.b + ")";
    }
}
