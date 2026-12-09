package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface vp1 extends ssf, WritableByteChannel {
    vp1 H(int i, byte[] bArr);

    vp1 I(String str);

    vp1 X(xt1 xt1Var);

    vp1 b0(long j);

    OutputStream d0();

    vp1 writeByte(int i);
}
