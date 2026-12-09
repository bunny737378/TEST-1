package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qee implements pfe {
    public final i41 a;

    public qee(i41 i41Var) {
        this.a = i41Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qee) && this.a == ((qee) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetLocalBackupFrequency(frequency=" + this.a + ")";
    }
}
