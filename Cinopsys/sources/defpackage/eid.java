package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eid extends lid {
    public final boolean a;

    public eid(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eid) && this.a == ((eid) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.l(new StringBuilder("BoolValue(value="), this.a, ')');
    }
}
