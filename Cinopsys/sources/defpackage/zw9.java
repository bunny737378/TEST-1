package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zw9 implements qx9 {
    public final String a;

    public zw9(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zw9) && this.a.equals(((zw9) obj).a);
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
