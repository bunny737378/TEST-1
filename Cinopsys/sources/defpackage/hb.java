package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hb implements jg5 {
    public final float q;
    public final float t;

    public hb() {
        this.q = 0.1f;
        this.t = -4.2f;
    }

    public final float a(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float fT = f;
        for (int i = 0; i < 8; i++) {
            float f2 = 1.0f - fT;
            float f3 = this.q;
            float f4 = 3.0f * f3;
            float f5 = this.t;
            float f6 = ((1.0f - f5) * 3.0f * fT * fT) + ((f5 - f3) * 6.0f * fT * f2) + (f4 * f2 * f2);
            if (Math.abs(f6) >= 1.0E-6f) {
                fT = zsk.t(fT - (((((fT * fT) * fT) + (((((3.0f * f5) * fT) * fT) * f2) + (((f4 * fT) * f2) * f2))) - f) / f6), 0.0f, 1.0f);
            }
        }
        float f7 = 1.0f - fT;
        return b3.b(fT, fT, fT, (3.0f * fT * fT * f7) + (0.0f * fT * f7 * f7));
    }

    @Override // defpackage.jg5
    public final float b() {
        return this.q;
    }

    @Override // defpackage.jg5
    public final float f(float f, long j) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.t));
    }

    @Override // defpackage.jg5
    public final float h(float f, float f2, long j) {
        float f3 = this.t;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // defpackage.jg5
    public final long m(float f) {
        return ((long) ((((float) Math.log(this.q / Math.abs(f))) * 1000.0f) / this.t)) * 1000000;
    }

    @Override // defpackage.jg5
    public final float o(float f, float f2) {
        float fAbs = Math.abs(f2);
        float f3 = this.q;
        if (fAbs <= f3) {
            return f;
        }
        double dLog = Math.log(Math.abs(f3 / f2));
        float f4 = this.t;
        return ((f2 / f4) * ((float) Math.exp((((double) f4) * ((dLog / ((double) f4)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f4));
    }

    public hb(float f, float f2) {
        this.q = f;
        this.t = f2;
    }
}
