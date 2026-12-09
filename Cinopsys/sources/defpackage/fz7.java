package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fz7 implements gz7 {
    public final String a;

    public fz7(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fz7) && this.a.equals(((fz7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateCheckInMessage(message=", this.a, ")");
    }
}
