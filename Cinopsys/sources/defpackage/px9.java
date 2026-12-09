package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class px9 implements qx9 {
    public final String a;

    public px9(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof px9) && this.a.equals(((px9) obj).a);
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
