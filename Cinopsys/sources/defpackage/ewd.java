package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ewd implements ywd {
    public final String a;

    public ewd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ewd) && this.a.equals(((ewd) obj).a);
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
