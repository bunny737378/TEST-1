package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d6d implements e6d {
    public final uc a;
    public final boolean b;

    public d6d(uc ucVar, boolean z) {
        this.a = ucVar;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final uc b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6d)) {
            return false;
        }
        d6d d6dVar = (d6d) obj;
        return this.a == d6dVar.a && this.b == d6dVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SetEnabled(id=" + this.a + ", enabled=" + this.b + ")";
    }
}
