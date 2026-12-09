package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mq2 extends oq2 {
    public final String a;

    public mq2(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mq2) && e77.i(this.a, ((mq2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Error(message=", this.a, ")");
    }
}
