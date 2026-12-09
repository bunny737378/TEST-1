package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class mvi extends ick {
    @Override // defpackage.ick
    public final String I(byte[] bArr, int i, int i2) throws p87 {
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, i, i2, charset);
        if (str.indexOf(65533) < 0 || Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
            return str;
        }
        throw p87.a();
    }

    @Override // defpackage.ick
    public final int L(String str, byte[] bArr, int i, int i2) {
        return ick.M(str, bArr, i, i2);
    }
}
