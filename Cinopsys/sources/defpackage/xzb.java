package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xzb implements z2c {
    public final m9c a;
    public final th9 b;

    public xzb(m9c m9cVar, th9 th9Var) {
        this.a = m9cVar;
        this.b = th9Var;
    }

    public final th9 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xzb)) {
            return false;
        }
        xzb xzbVar = (xzb) obj;
        return this.a == xzbVar.a && this.b == xzbVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ChangeSortOption(option=" + this.a + ", mediaTab=" + this.b + ")";
    }
}
