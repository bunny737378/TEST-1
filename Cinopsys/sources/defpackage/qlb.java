package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qlb {
    public static final plb Companion = new plb();
    public final hlb a;

    public /* synthetic */ qlb(int i, hlb hlbVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = hlbVar;
        }
    }

    public final hlb a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qlb) && e77.i(this.a, ((qlb) obj).a);
    }

    public final int hashCode() {
        hlb hlbVar = this.a;
        if (hlbVar == null) {
            return 0;
        }
        return hlbVar.hashCode();
    }

    public final String toString() {
        return "PlexSearchResult(metadata=" + this.a + ")";
    }
}
