package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ove implements lwe {
    public final nx4 a;

    public ove(nx4 nx4Var) {
        this.a = nx4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ove) && this.a.equals(((ove) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowEpisodeSheet(episode=" + this.a + ")";
    }
}
