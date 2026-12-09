package defpackage;

import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class cj2 {
    public static final dh0 a;
    public static final dh0 b;
    public static final dh0 c;
    public static final dh0 d;
    public static final dh0 e;

    static {
        ArrayList arrayListF1;
        ArrayList arrayListF2;
        Iterable c52Var = new c52('a', 'z');
        c52 c52Var2 = new c52('A', 'Z');
        if (c52Var instanceof Collection) {
            arrayListF1 = ql2.f1((Collection) c52Var, c52Var2);
        } else {
            ArrayList arrayList = new ArrayList();
            vl2.x0(arrayList, c52Var);
            vl2.x0(arrayList, c52Var2);
            arrayListF1 = arrayList;
        }
        dh0 dh0VarK = qt.K(ql2.f1(arrayListF1, new c52('0', '9')));
        a = dh0VarK;
        Iterable c52Var3 = new c52('a', 'f');
        c52 c52Var4 = new c52('A', 'F');
        if (c52Var3 instanceof Collection) {
            arrayListF2 = ql2.f1((Collection) c52Var3, c52Var4);
        } else {
            ArrayList arrayList2 = new ArrayList();
            vl2.x0(arrayList2, c52Var3);
            vl2.x0(arrayList2, c52Var4);
            arrayListF2 = arrayList2;
        }
        b = qt.K(ql2.f1(arrayListF2, new c52('0', '9')));
        c = qt.L(":/?#[]@!$&'()*,;=-._~+");
        d = qt.L(":@!$&'()*+,;=-._~");
        qt.L("!#$&+-.^_`|~");
        e = dh0VarK.b(qt.L("-._~"));
    }

    public static final void a(StringBuilder sb, byte b2) {
        sb.append('%');
        int i = (b2 & 255) >> 4;
        sb.append((char) ((i < 0 || i >= 10) ? ((char) (i + 65)) - '\n' : i + 48));
        int i2 = b2 & 15;
        sb.append((char) ((i2 < 0 || i2 >= 10) ? ((char) (i2 + 65)) - '\n' : i2 + 48));
    }

    public static final int b(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        if ('a' > c2 || c2 >= 'g') {
            return -1;
        }
        return c2 - 'W';
    }

    public static final String c(int i, int i2, String str, boolean z) throws o71 {
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                int i4 = i2 - i;
                if (i4 > 255) {
                    i4 /= 3;
                }
                StringBuilder sb = new StringBuilder(i4);
                if (i3 > i) {
                    sb.append((CharSequence) str, i, i3);
                }
                byte[] bArr = null;
                while (i3 < i2) {
                    char cCharAt2 = str.charAt(i3);
                    if (z && cCharAt2 == '+') {
                        sb.append(' ');
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i2 - i3) / 3];
                        }
                        int i5 = 0;
                        while (i3 < i2 && str.charAt(i3) == '%') {
                            int i6 = i3 + 2;
                            if (i6 >= i2) {
                                StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                                sb2.append(str.subSequence(i3, str.length()).toString());
                                sb2.append(", in ");
                                sb2.append((Object) str);
                                throw new o71((byte) 6, bjb.s(sb2, " at ", i3), false);
                            }
                            int i7 = i3 + 1;
                            int iB = b(str.charAt(i7));
                            int iB2 = b(str.charAt(i6));
                            if (iB == -1 || iB2 == -1) {
                                throw new o71((byte) 6, "Wrong HEX escape: %" + str.charAt(i7) + str.charAt(i6) + ", in " + ((Object) str) + ", at " + i3, false);
                            }
                            bArr[i5] = (byte) ((iB << 4) + iB2);
                            i3 += 3;
                            i5++;
                        }
                        sb.append(edg.u0(bArr, i5, 4));
                    } else {
                        sb.append(cCharAt2);
                    }
                    i3++;
                }
                return sb.toString();
            }
            i3++;
        }
        return (i == 0 && i2 == str.length()) ? str.toString() : str.substring(i, i2);
    }

    public static String d(String str) {
        int length = str.length();
        Charset charset = g52.a;
        str.getClass();
        charset.getClass();
        return c(0, length, str, false);
    }

    public static String e(int i, int i2, int i3, String str) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        Charset charset = g52.a;
        str.getClass();
        charset.getClass();
        return c(i, i2, str, z);
    }

    public static final String f(String str, boolean z) {
        str.getClass();
        byte[] bArrZ = rn3.Z(str, g52.a);
        StringBuilder sb = new StringBuilder(bArrZ.length);
        for (byte b2 : bArrZ) {
            if (e.a(b2)) {
                sb.append((char) b2);
            } else if (z && b2 == 32) {
                sb.append('+');
            } else {
                a(sb, b2);
            }
        }
        return sb.toString();
    }

    public static String g(int i, String str) throws CharacterCodingException {
        int i2;
        int i3 = 0;
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) != 0;
        StringBuilder sb = new StringBuilder();
        Charset charset = g52.a;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if ((!z && cCharAt == '/') || a.a(cCharAt) || d.a(cCharAt)) {
                sb.append(cCharAt);
                i3++;
            } else {
                if (!z2 && cCharAt == '%' && (i2 = i3 + 2) < str.length()) {
                    int i4 = i3 + 1;
                    char cCharAt2 = str.charAt(i4);
                    dh0 dh0Var = b;
                    if (dh0Var.a(cCharAt2) && dh0Var.a(str.charAt(i2))) {
                        sb.append(cCharAt);
                        sb.append(str.charAt(i4));
                        sb.append(str.charAt(i2));
                        i3 += 3;
                    }
                }
                if (cCharAt < 128) {
                    a(sb, (byte) cCharAt);
                    i3++;
                } else {
                    int i5 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                    CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                    charsetEncoderNewEncoder.getClass();
                    int i6 = i5 + i3;
                    ep1 ep1VarK = dq4.k(charsetEncoderNewEncoder, str, i3, i6);
                    j0 j0Var = new j0((Object) new d2(sb, (byte) 8), (byte) 19);
                    while (!ep1VarK.t()) {
                        j0Var.j(ep1VarK);
                    }
                    i3 = i6;
                }
            }
        }
        return sb.toString();
    }
}
