package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vs2 implements it2 {
    public final yth a;

    public vs2(yth ythVar) {
        this.a = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vs2) && this.a.equals(((vs2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ReportComment(comment=" + this.a + ")";
    }
}
