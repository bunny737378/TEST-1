package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xzf implements zzf {
    public final i0g a;

    public xzf(i0g i0gVar) {
        this.a = i0gVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xzf) && this.a == ((xzf) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectTab(listType=" + this.a + ")";
    }
}
