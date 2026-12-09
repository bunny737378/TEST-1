package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a7l extends i5l {
    public final byte[] h;

    public a7l(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.h = bArr;
    }

    @Override // defpackage.i5l
    public final byte[] f() {
        return this.h;
    }
}
