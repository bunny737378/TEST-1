package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e13 extends b13 {
    public final boolean c;

    public e13(n67 n67Var, boolean z) {
        super(n67Var);
        this.c = z;
    }

    @Override // defpackage.b13
    public final void e(byte b) {
        boolean z = this.c;
        String strValueOf = String.valueOf(b & 255);
        if (z) {
            j(strValueOf);
        } else {
            strValueOf.getClass();
            ((n67) this.b).h(strValueOf);
        }
    }

    @Override // defpackage.b13
    public final void g(int i) {
        boolean z = this.c;
        String string = Long.toString(((long) i) & 4294967295L, 10);
        if (z) {
            j(string);
        } else {
            string.getClass();
            ((n67) this.b).h(string);
        }
    }

    @Override // defpackage.b13
    public final void h(long j) {
        int i = 63;
        String str = "0";
        if (this.c) {
            if (j != 0) {
                if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i--;
                        cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i, 64 - i);
                }
            }
            j(str);
            return;
        }
        if (j != 0) {
            if (j > 0) {
                str = Long.toString(j, 10);
            } else {
                char[] cArr2 = new char[64];
                long j3 = (j >>> 1) / 5;
                cArr2[63] = Character.forDigit((int) (j - (j3 * 10)), 10);
                while (j3 > 0) {
                    i--;
                    cArr2[i] = Character.forDigit((int) (j3 % 10), 10);
                    j3 /= 10;
                }
                str = new String(cArr2, i, 64 - i);
            }
        }
        str.getClass();
        ((n67) this.b).h(str);
    }

    @Override // defpackage.b13
    public final void i(short s) {
        boolean z = this.c;
        String strValueOf = String.valueOf(s & 65535);
        if (z) {
            j(strValueOf);
        } else {
            strValueOf.getClass();
            ((n67) this.b).h(strValueOf);
        }
    }
}
