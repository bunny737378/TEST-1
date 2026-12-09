package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qhf implements rhf {
    public final ArrayList a;
    public final String b;
    public final emf c;
    public final int d;

    public qhf(ArrayList arrayList, String str, emf emfVar, int i) {
        str.getClass();
        this.a = arrayList;
        this.b = str;
        this.c = emfVar;
        this.d = i;
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final emf c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhf)) {
            return false;
        }
        qhf qhfVar = (qhf) obj;
        return this.a.equals(qhfVar.a) && e77.i(this.b, qhfVar.b) && this.c == qhfVar.c && this.d == qhfVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "UnifiedDelta(items=" + this.a + ", dateFrom=" + this.b + ", rewatch=" + this.c + ", skipped=" + this.d + ")";
    }
}
