package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qke {
    public final String a;
    public final String b;
    public final String c;

    public qke(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qke)) {
            return false;
        }
        qke qkeVar = (qke) obj;
        return this.a.equals(qkeVar.a) && this.b.equals(qkeVar.b) && this.c.equals(qkeVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("TicketLabels(admitOne=", this.a, ", rating=", this.b, ", watched="), this.c, ")");
    }
}
