package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y7e implements ux5 {
    public final v7e a;

    public y7e(v7e v7eVar) {
        this.a = v7eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y7e) && this.a == ((y7e) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SemanticsModifier(configuration=" + this.a + ')';
    }
}
