package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bqi extends cqi {
    @Override // defpackage.cqi
    public final boolean a(long j, Object obj) {
        if (fqi.e) {
            return fqi.e(j, obj);
        }
        return ((byte) ((fqi.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    @Override // defpackage.cqi
    public final double b(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    @Override // defpackage.cqi
    public final float c(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    @Override // defpackage.cqi
    public final void d(Object obj, long j, boolean z) {
        if (fqi.e) {
            fqi.k(obj, j, z);
        } else {
            fqi.l(obj, j, z);
        }
    }

    @Override // defpackage.cqi
    public final void e(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.cqi
    public final void f(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.cqi
    public final boolean h() {
        return false;
    }
}
