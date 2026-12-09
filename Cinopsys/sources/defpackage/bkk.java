package defpackage;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes2.dex */
public final class bkk extends xdd {
    public final PendingIntent q;
    public final boolean t;

    public bkk(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            vbd.s("Null pendingIntent");
            throw null;
        }
        this.q = pendingIntent;
        this.t = z;
    }

    @Override // defpackage.xdd
    public final PendingIntent a() {
        return this.q;
    }

    @Override // defpackage.xdd
    public final boolean b() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xdd) {
            bkk bkkVar = (bkk) ((xdd) obj);
            if (this.q.equals(bkkVar.q) && this.t == bkkVar.t) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.q.hashCode() ^ 1000003) * 1000003) ^ (true != this.t ? 1237 : 1231);
    }

    public final String toString() {
        return lra.r(lra.u("ReviewInfo{pendingIntent=", this.q.toString(), ", isNoOp="), this.t, "}");
    }
}
