package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ohf implements rhf {
    public final List a;
    public final emf b;

    public ohf(List list, emf emfVar) {
        this.a = list;
        this.b = emfVar;
    }

    public final List a() {
        return this.a;
    }

    public final emf b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ohf)) {
            return false;
        }
        ohf ohfVar = (ohf) obj;
        return this.a.equals(ohfVar.a) && this.b == ohfVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FullLibrary(items=" + this.a + ", rewatch=" + this.b + ")";
    }
}
