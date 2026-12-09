package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qm8 implements sm8 {
    public final String a;

    public qm8(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qm8) && this.a.equals(((qm8) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Failed(reason=", this.a, ")");
    }
}
