package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xmj implements zmj {
    public final stj a;

    public xmj(stj stjVar) {
        this.a = stjVar;
    }

    public final stj a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xmj) && this.a.equals(((xmj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
