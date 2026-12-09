package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nmg {
    public final skg a;
    public final String b;
    public final Long c;

    public nmg(skg skgVar, String str, Long l) {
        skgVar.getClass();
        this.a = skgVar;
        this.b = str;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nmg)) {
            return false;
        }
        nmg nmgVar = (nmg) obj;
        return this.a == nmgVar.a && e77.i(this.b, nmgVar.b) && e77.i(this.c, nmgVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SyncMetadataEntity(category=" + this.a + ", lastPulledRemoteActivityAt=" + this.b + ", lastSyncAttemptAt=" + this.c + ")";
    }
}
