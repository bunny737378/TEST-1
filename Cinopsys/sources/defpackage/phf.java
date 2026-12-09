package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class phf implements rhf {
    public final ArrayList a;
    public final int b;

    public phf(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
    }

    public final List a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof phf)) {
            return false;
        }
        phf phfVar = (phf) obj;
        return this.a.equals(phfVar.a) && this.b == phfVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PerTypeDelta(items=" + this.a + ", skipped=" + this.b + ")";
    }
}
