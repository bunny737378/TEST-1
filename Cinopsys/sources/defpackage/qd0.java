package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qd0 implements ud0, od0 {
    public final /* synthetic */ od0 q;
    public final eh7 t;

    public qd0(od0 od0Var, eh7 eh7Var) {
        this.q = od0Var;
        this.t = eh7Var;
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        int i3 = i < 0 ? 0 : i;
        int i4 = i2 < 0 ? 0 : i2;
        if ((i3 & (-16777216)) != 0 || ((-16777216) & i4) != 0) {
            j17.c("Size(" + i3 + " x " + i4 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new pd0(i3, i4, map, p60Var, (byte) 0);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.t;
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    @Override // defpackage.od0
    public final long j() {
        return this.q.j();
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.r0();
    }

    @Override // defpackage.w67
    public final boolean u0() {
        return this.q.u0();
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.y0(f);
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.z(j);
    }
}
