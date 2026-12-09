package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ed1 extends id1 {
    public final char[] d;

    public ed1() {
        cd1 cd1Var = new cd1("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'});
        super(cd1Var, null);
        this.d = new char[512];
        char[] cArr = cd1Var.b;
        if (cArr.length != 16) {
            vbd.q();
            throw null;
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.d;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }
}
