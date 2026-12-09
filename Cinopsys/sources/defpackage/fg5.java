package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface fg5 extends b30 {
    @Override // defpackage.b30
    default dxi a(zji zjiVar) {
        return new gy0(this);
    }

    float b(long j, float f, float f2, float f3);

    long c(float f, float f2, float f3);

    default float d(float f, float f2, float f3) {
        return b(c(f, f2, f3), f, f2, f3);
    }

    float e(long j, float f, float f2, float f3);
}
