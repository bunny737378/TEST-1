package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bjj {
    public final List a;
    public final boolean b;

    public bjj(List list, boolean z) {
        list.getClass();
        this.a = list;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bjj)) {
            return false;
        }
        bjj bjjVar = (bjj) obj;
        return e77.i(this.a, bjjVar.a) && this.b == bjjVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedPeople(rows=" + this.a + ", transientFailure=" + this.b + ")";
    }
}
