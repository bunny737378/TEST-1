package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class es1 implements l1g {
    public final ByteBuffer q;
    public final int t;

    public es1(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.q = byteBufferSlice;
        this.t = byteBufferSlice.capacity();
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        ByteBuffer byteBuffer = this.q;
        int iPosition = byteBuffer.position();
        int i = this.t;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return dp1Var.write(byteBuffer);
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return kbh.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
