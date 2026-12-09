package defpackage;

import android.util.Base64;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class ey3 {
    public final ztk a;

    /* JADX WARN: Illegal instructions before constructor call */
    public ey3() {
        byte[] bArrDecode = Base64.decode("UC1upXWg5QVmyOSwozp755xLqquBKjjU+di6U8QhMlM=", 0);
        bArrDecode.getClass();
        this(bArrDecode);
    }

    public final boolean a(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        try {
            this.a.H(bArr, bArr2);
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public ey3(byte[] bArr) {
        this.a = new ztk(bArr);
    }
}
