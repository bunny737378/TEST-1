package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class io0 {
    public final long a;
    public final long b;
    public final long c;

    public io0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        if (e6h.a(j, qt.M(Float.NaN, 0L))) {
            ds.i("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (e6h.a(j2, qt.M(Float.NaN, 0L))) {
            ds.i("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (e6h.a(j3, qt.M(Float.NaN, 0L))) {
            ds.i("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (f6h.a(e6h.b(j), e6h.b(j2))) {
            qt.g(j, j2);
            if (Float.compare(e6h.c(j), e6h.c(j2)) > 0) {
                this.a = j2;
                j = j2;
            }
        }
        if (f6h.a(e6h.b(j3), 4294967296L)) {
            long jM = qt.M(1.0E-4f, 4294967296L);
            qt.g(j3, jM);
            if (Float.compare(e6h.c(j3), e6h.c(jM)) < 0) {
                ds.i("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (e6h.c(j) < 0.0f) {
            ds.i("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (e6h.c(j2) >= 0.0f) {
            return;
        }
        ds.i("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    public static boolean a(u4h u4hVar) {
        int i = u4hVar.a.f;
        if (i == 1 || i == 3) {
            return u4hVar.e() || u4hVar.d();
        }
        if (i != 4 && i != 5 && i != 2) {
            ds.i(lra.p("TextOverflow type ", dtk.F(i), " is not supported."));
            return false;
        }
        int i2 = u4hVar.b.f;
        if (i2 != 0) {
            if (i2 == 1) {
                return u4hVar.n(0);
            }
            if (i == 4 || i == 5) {
                return u4hVar.e() || u4hVar.d();
            }
            if (i == 2) {
                return u4hVar.n(i2 - 1);
            }
        }
        return false;
    }

    public final long b(r1a r1aVar, long j, b40 b40Var) {
        float fW0 = r1aVar.W0(this.c);
        float fW1 = r1aVar.W0(this.a);
        float fW2 = r1aVar.W0(this.b);
        float f = (fW1 + fW2) / 2.0f;
        float f2 = fW2;
        float f3 = fW1;
        while (f2 - f3 >= fW0) {
            if (a(r1aVar.c(j, r1aVar.b0(f)))) {
                f2 = f;
            } else {
                f3 = f;
            }
            f = (f3 + f2) / 2.0f;
        }
        float fFloor = (((float) Math.floor((f3 - fW1) / fW0)) * fW0) + fW1;
        float f4 = fW0 + fFloor;
        if (f4 <= fW2 && !a(r1aVar.c(j, r1aVar.b0(f4)))) {
            fFloor = f4;
        }
        return r1aVar.b0(fFloor);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof io0)) {
            return false;
        }
        io0 io0Var = (io0) obj;
        return e6h.a(io0Var.a, this.a) && e6h.a(io0Var.b, this.b) && e6h.a(io0Var.c, this.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.d(Long.hashCode(this.a) * 31, 31, this.b);
    }
}
