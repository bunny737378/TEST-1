package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x4l extends cqi {
    @Override // defpackage.cqi
    public final double i(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    @Override // defpackage.cqi
    public final float k(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    @Override // defpackage.cqi
    public final void n(Object obj, long j, boolean z) {
        if (a5l.e) {
            a5l.e(obj, j, z);
        } else {
            a5l.f(obj, j, z);
        }
    }

    @Override // defpackage.cqi
    public final void o(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.cqi
    public final void r(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.cqi
    public final boolean t(long j, Object obj) {
        return a5l.e ? a5l.i(j, obj) : a5l.j(j, obj);
    }
}
