package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yv3 extends iw3 {
    public final String a;

    public yv3(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yv3) && e77.i(this.a, ((yv3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ListDetail(listBackendId=", this.a, ")");
    }
}
