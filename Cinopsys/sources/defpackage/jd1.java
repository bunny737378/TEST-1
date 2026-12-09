package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class jd1 {
    public static final hd1 c;
    public final dd1 a;
    public final Character b;

    static {
        new hd1("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        c = new hd1("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new jd1("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new jd1("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new fd1();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public jd1(dd1 dd1Var, Character ch) {
        boolean z;
        this.a = dd1Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = dd1Var.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        qgl.o(ch, "Padding character %s was already in alphabet", z);
        this.b = ch;
    }

    public final String a(byte[] bArr) {
        int length = bArr.length;
        qgl.A(0, length, bArr.length);
        dd1 dd1Var = this.a;
        int i = dd1Var.e;
        int i2 = dd1Var.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(lt4.v(length, i2) * i);
        try {
            c(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final void b(StringBuilder sb, byte[] bArr, int i, int i2) {
        qgl.A(i, i + i2, bArr.length);
        dd1 dd1Var = this.a;
        int i3 = dd1Var.f;
        int i4 = dd1Var.d;
        int i5 = 0;
        qgl.q(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(dd1Var.b[((int) (j >>> (i7 - i5))) & dd1Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (dd1Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        qgl.A(0, i, bArr.length);
        while (i2 < i) {
            dd1 dd1Var = this.a;
            b(sb, bArr, i2, Math.min(dd1Var.f, i - i2));
            i2 += dd1Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jd1) {
            jd1 jd1Var = (jd1) obj;
            if (this.a.equals(jd1Var.a) && Objects.equals(this.b, jd1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        dd1 dd1Var = this.a;
        sb.append(dd1Var);
        if (8 % dd1Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public jd1(String str, String str2) {
        this(new dd1(str, str2.toCharArray()), (Character) '=');
    }
}
