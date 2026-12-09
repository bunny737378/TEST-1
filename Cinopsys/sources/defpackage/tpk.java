package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tpk extends cqi {
    @Override // defpackage.cqi
    public final boolean j(long j, Object obj) {
        return vpk.e ? vpk.i(j, obj) : vpk.j(j, obj);
    }

    @Override // defpackage.cqi
    public final void l(Object obj, long j, boolean z) {
        if (vpk.e) {
            vpk.k(obj, j, z);
        } else {
            vpk.l(obj, j, z);
        }
    }

    @Override // defpackage.cqi
    public final float m(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    @Override // defpackage.cqi
    public final void p(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.cqi
    public final double q(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    @Override // defpackage.cqi
    public final void s(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
