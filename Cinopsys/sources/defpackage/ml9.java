package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ml9 extends yi8 {
    public final int d(int i) {
        int iA = a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.v;
        int i2 = iA + this.q;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final int f() {
        int iA = a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + this.q;
        return ((ByteBuffer) this.v).getInt(((ByteBuffer) this.v).getInt(i) + i);
    }
}
