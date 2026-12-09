package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wne {
    public static final vne Companion = new vne();
    public final edh a;
    public final zne b;

    public /* synthetic */ wne(int i, edh edhVar, zne zneVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, une.a.e());
            throw null;
        }
        this.a = edhVar;
        this.b = zneVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wne)) {
            return false;
        }
        wne wneVar = (wne) obj;
        return e77.i(this.a, wneVar.a) && e77.i(this.b, wneVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShareTitle(facts=" + this.a + ", item=" + this.b + ")";
    }

    public wne(edh edhVar, zne zneVar) {
        this.a = edhVar;
        this.b = zneVar;
    }
}
