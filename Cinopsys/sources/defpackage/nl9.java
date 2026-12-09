package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class nl9 extends yi8 {
    public final void d(ml9 ml9Var, int i) {
        int iA = a(6);
        if (iA != 0) {
            int i2 = iA + this.q;
            int i3 = ((ByteBuffer) this.v).getInt(i2) + i2 + 4 + (i << 2);
            int i4 = ((ByteBuffer) this.v).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) this.v;
            ml9Var.v = byteBuffer;
            if (byteBuffer == null) {
                ml9Var.q = 0;
                ml9Var.t = 0;
                ml9Var.u = 0;
            } else {
                ml9Var.q = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                ml9Var.t = i5;
                ml9Var.u = ((ByteBuffer) ml9Var.v).getShort(i5);
            }
        }
    }
}
