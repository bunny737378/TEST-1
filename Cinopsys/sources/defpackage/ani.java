package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ani implements cni {
    public final tmi a;

    public ani(tmi tmiVar) {
        tmiVar.getClass();
        this.a = tmiVar;
    }

    public final tmi a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ani) && e77.i(this.a, ((ani) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(uiConfig=" + this.a + ')';
    }
}
