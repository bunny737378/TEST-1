package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class tb1 {
    public long a;
    public long b;
    public int c;
    public Object d;

    public final void a() {
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= 16) {
            b(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = this.a ^ (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L);
        this.a = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.b;
        this.a = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = j3 ^ (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L));
        this.b = jRotateLeft3;
        this.b = ((Long.rotateLeft(jRotateLeft3, 31) + this.a) * 5) + 944331445;
        this.c += 16;
    }

    public final tb1 c(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                a();
            }
            return this;
        }
        int iPosition = 16 - byteBuffer.position();
        for (int i = 0; i < iPosition; i++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        a();
        while (byteBufferOrder.remaining() >= 16) {
            b(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }
}
