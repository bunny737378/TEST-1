package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b4h {
    public final u5h a;
    public final int b;

    public b4h(u5h u5hVar, int i) {
        this.a = u5hVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4h)) {
            return false;
        }
        b4h b4hVar = (b4h) obj;
        return this.b == b4hVar.b && this.a.equals(b4hVar.a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }
}
