package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sj0 {
    public final ebd a;

    public sj0(ebd ebdVar) {
        this.a = ebdVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sj0) && e77.i(this.a, ((sj0) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.a + ", loaderKey=null)";
    }
}
