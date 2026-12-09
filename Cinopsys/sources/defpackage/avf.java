package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class avf implements n13, Iterable, zc7 {
    public final zuf q;
    public final int t;
    public final int u;

    public avf(zuf zufVar, int i, int i2) {
        this.q = zufVar;
        this.t = i;
        this.u = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof avf)) {
            return false;
        }
        avf avfVar = (avf) obj;
        return avfVar.t == this.t && avfVar.u == this.u && avfVar.q == this.q;
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + this.t;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        zuf zufVar = this.q;
        if (zufVar.z != this.u) {
            bvf.e();
        }
        int i = this.t;
        zufVar.q(i);
        return new c66(zufVar, i + 1, zufVar.q[(i * 5) + 3] + i);
    }
}
