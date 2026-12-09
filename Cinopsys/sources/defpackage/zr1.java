package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zr1 extends z1 {
    public final byte[] c;
    public final int d;

    public zr1(String str, byte[] bArr, int i) {
        super(str);
        bArr.getClass();
        this.c = bArr;
        qgl.r(i >= 0 && i <= bArr.length, "offset %s, length %s, array length %s", 0, Integer.valueOf(i), Integer.valueOf(bArr.length));
        this.d = i;
    }

    @Override // defpackage.yn6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.z1
    public final InputStream d() {
        return new ByteArrayInputStream(this.c, 0, this.d);
    }

    @Override // defpackage.yn6
    public final long getLength() {
        return this.d;
    }
}
