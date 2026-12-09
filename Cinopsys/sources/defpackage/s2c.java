package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s2c implements z2c {
    public final String a;

    public s2c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof s2c) && this.a.equals(((s2c) obj).a);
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
