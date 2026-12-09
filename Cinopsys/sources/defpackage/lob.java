package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lob {
    public final Boolean a;

    public lob(Boolean bool) {
        this.a = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lob) && e77.i(this.a, ((lob) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "PostReceiptProductInfo(shouldConsume=" + this.a + ')';
    }
}
