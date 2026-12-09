package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kwe implements lwe {
    public final String a;

    public kwe(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kwe) && this.a.equals(((kwe) obj).a);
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
