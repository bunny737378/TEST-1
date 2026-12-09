package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vae {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final tn3 e;
    public final String f;
    public final String g;

    public vae(String str, String str2, int i, long j, tn3 tn3Var, String str3, String str4) {
        bjb.z(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = tn3Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vae)) {
            return false;
        }
        vae vaeVar = (vae) obj;
        return e77.i(this.a, vaeVar.a) && e77.i(this.b, vaeVar.b) && this.c == vaeVar.c && this.d == vaeVar.d && this.e.equals(vaeVar.e) && this.f.equals(vaeVar.f) && e77.i(this.g, vaeVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + bjb.e((this.e.hashCode() + bjb.d(bjb.b(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return tb2.p(sb, this.g, ')');
    }
}
