package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fd1 extends jd1 {
    public final char[] d;

    public fd1() {
        dd1 dd1Var = new dd1("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'});
        super(dd1Var, (Character) null);
        this.d = new char[512];
        char[] cArr = dd1Var.b;
        qgl.q(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.d;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // defpackage.jd1
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        qgl.A(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.d;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
