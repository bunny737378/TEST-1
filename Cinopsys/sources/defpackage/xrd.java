package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xrd implements isd {
    public final itd a;

    public xrd(itd itdVar) {
        this.a = itdVar;
    }

    public final itd a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xrd) && this.a == ((xrd) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSearchType(type=" + this.a + ")";
    }
}
