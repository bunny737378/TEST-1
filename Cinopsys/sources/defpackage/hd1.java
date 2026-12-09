package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hd1 extends jd1 {
    public hd1(String str, String str2) {
        dd1 dd1Var = new dd1(str, str2.toCharArray());
        super(dd1Var, (Character) '=');
        qgl.q(dd1Var.b.length == 64);
    }

    @Override // defpackage.jd1
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        qgl.A(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            dd1 dd1Var = this.a;
            char[] cArr = dd1Var.b;
            char[] cArr2 = dd1Var.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            b(sb, bArr, i2, i - i2);
        }
    }
}
