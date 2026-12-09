package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ree implements pfe {
    public final tl9 a;

    public ree(tl9 tl9Var) {
        this.a = tl9Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ree) && this.a == ((ree) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetMetadataSource(source=" + this.a + ")";
    }
}
