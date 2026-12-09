package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gk implements qk {
    public final boolean a;

    public gk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gk) && this.a == ((gk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetExcludeHiddenFromStats(exclude=", ")", this.a);
    }
}
