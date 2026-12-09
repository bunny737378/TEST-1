package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lr5 extends kr5 {
    public long f;
    public long g;

    @Override // defpackage.kr5
    public final boolean equals(Object obj) {
        if (!(obj instanceof lr5) || !super.equals(obj)) {
            return false;
        }
        lr5 lr5Var = (lr5) obj;
        return this.f == lr5Var.f && this.g == lr5Var.g;
    }

    @Override // defpackage.kr5
    public final int hashCode() {
        return Long.hashCode(this.g) + (Long.hashCode(this.f) * 31) + (super.hashCode() * 31);
    }

    @Override // defpackage.kr5
    public final String toString() {
        return "FrameData(frameStartNanos=" + this.b + ", frameDurationUiNanos=" + this.c + ", frameDurationCpuNanos=" + this.e + ", frameDurationTotalNanos=" + this.f + ", frameOverrunNanos=" + this.g + ", isJank=" + this.d + ", states=" + this.a + ')';
    }
}
