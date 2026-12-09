package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ik implements qk {
    public final boolean a;

    public ik(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ik) && this.a == ((ik) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetIgnoreLeadingArticles(enabled=", ")", this.a);
    }
}
