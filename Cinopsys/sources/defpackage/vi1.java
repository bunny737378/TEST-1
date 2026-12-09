package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vi1 extends h3b {
    public final long A;
    public float B;
    public dm2 C;
    public final rt6 x;
    public final long y;
    public int z = 1;

    public vi1(rt6 rt6Var, long j) {
        int i;
        this.x = rt6Var;
        this.y = j;
        int i2 = (int) (j >> 32);
        if (i2 >= 0 && (i = (int) (4294967295L & j)) >= 0) {
            hv hvVar = (hv) rt6Var;
            if (i2 <= hvVar.a.getWidth() && i <= hvVar.a.getHeight()) {
                this.A = j;
                this.B = 1.0f;
                return;
            }
        }
        ds.i("Failed requirement.");
        throw null;
    }

    @Override // defpackage.h3b
    public final boolean b(float f) {
        this.B = f;
        return true;
    }

    @Override // defpackage.h3b
    public final boolean c(dm2 dm2Var) {
        this.C = dm2Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi1)) {
            return false;
        }
        vi1 vi1Var = (vi1) obj;
        return e77.i(this.x, vi1Var.x) && r47.b(0L, 0L) && a57.b(this.y, vi1Var.y) && this.z == vi1Var.z;
    }

    @Override // defpackage.h3b
    public final long h() {
        return d26.P(this.A);
    }

    public final int hashCode() {
        return Integer.hashCode(this.z) + bjb.d(this.x.hashCode() * 961, 31, this.y);
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        ph4.t(ei7Var, this.x, this.y, (((long) Math.round(Float.intBitsToFloat((int) (oy1Var.i() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) & 4294967295L), this.B, this.C, this.z, 328);
    }

    public final String toString() {
        String str;
        String strE = r47.e(0L);
        String strC = a57.c(this.y);
        int i = this.z;
        if (i == 0) {
            str = "None";
        } else if (i == 1) {
            str = "Low";
        } else if (i == 2) {
            str = "Medium";
        } else {
            str = i == 3 ? "High" : "Unknown";
        }
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.x);
        sb.append(", srcOffset=");
        sb.append(strE);
        sb.append(", srcSize=");
        return cg5.r(sb, strC, ", filterQuality=", str, ")");
    }
}
