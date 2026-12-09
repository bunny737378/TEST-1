package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lve implements lwe {
    public final String a;

    public lve(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lve) && this.a.equals(((lve) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("SaveNote(noteText=", this.a, ")");
    }
}
