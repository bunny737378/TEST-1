package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jib {
    public static final zb1 a;

    static {
        zb1.f.getClass();
        a = zb1.h.d(yb1.t);
    }

    public static String a(String str) {
        ajd ajdVar = new ajd(ajd.A);
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            bArr[i] = cCharAt < 128 ? (byte) cCharAt : (byte) 63;
        }
        return zb1.b(a, ajdVar.digest(bArr));
    }

    public static String b() {
        byte[] bArr = new byte[64];
        lhk.a.nextBytes(bArr);
        return zb1.b(a, bArr);
    }
}
