package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class yfk extends eqc implements Serializable {
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    @Override // defpackage.eqc
    public final int a(int i) {
        return fcb.S(b(), i);
    }

    @Override // defpackage.eqc
    public final int b() {
        int i = this.u;
        int i2 = i ^ (i >>> 2);
        this.u = this.v;
        this.v = this.w;
        this.w = this.x;
        int i3 = this.y;
        this.x = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.y = i4;
        int i5 = this.z + 362437;
        this.z = i5;
        return i4 + i5;
    }
}
