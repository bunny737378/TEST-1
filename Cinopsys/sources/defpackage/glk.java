package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class glk {
    public static final long d;
    public static final glk e;
    public final int a;
    public final int b;
    public final int c;

    static {
        long jCharAt = 0;
        for (int i = 0; i < 7; i++) {
            jCharAt |= (((long) i) + 1) << ((int) (((long) (" #(+,-0".charAt(i) - ' ')) * 3));
        }
        d = jCharAt;
        e = new glk(0, -1, -1);
    }

    public glk(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static glk a(int i, int i2, String str, boolean z) {
        if (i == i2 && !z) {
            return e;
        }
        int i3 = true != z ? 0 : 128;
        while (i != i2) {
            int i4 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < ' ' || cCharAt > '0') {
                if (cCharAt > '9') {
                    throw at3.b(i, "invalid flag", str);
                }
                int i5 = cCharAt - '0';
                while (i4 != i2) {
                    int i6 = i4 + 1;
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 == '.') {
                        return new glk(i3, i5, h(i6, i2, str));
                    }
                    char c = (char) (cCharAt2 - '0');
                    if (c >= '\n') {
                        throw at3.b(i4, "invalid width character", str);
                    }
                    i5 = (i5 * 10) + c;
                    if (i5 > 999999) {
                        throw at3.a(i, i2, "width too large", str);
                    }
                    i4 = i6;
                }
                return new glk(i3, i5, -1);
            }
            int i7 = ((int) ((d >>> ((cCharAt - ' ') * 3)) & 7)) - 1;
            if (i7 < 0) {
                if (cCharAt == '.') {
                    return new glk(i3, -1, h(i4, i2, str));
                }
                throw at3.b(i, "invalid flag", str);
            }
            int i8 = 1 << i7;
            if ((i3 & i8) != 0) {
                throw at3.b(i, "repeated flag", str);
            }
            i3 |= i8;
            i = i4;
        }
        return new glk(i3, -1, -1);
    }

    public static int h(int i, int i2, String str) {
        if (i == i2) {
            throw at3.b(i - 1, "missing precision", str);
        }
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char cCharAt = (char) (str.charAt(i4) - '0');
            if (cCharAt >= '\n') {
                throw at3.b(i4, "invalid precision character", str);
            }
            i3 = (i3 * 10) + cCharAt;
            if (i3 > 999999) {
                throw at3.a(i, i2, "precision too large", str);
            }
        }
        if (i3 != 0) {
            return i3;
        }
        if (i2 == i + 1) {
            return 0;
        }
        throw at3.a(i, i2, "invalid precision", str);
    }

    public final glk b() {
        if (!c()) {
            int i = this.a;
            int i2 = i & 128;
            if (i2 == 0) {
                return e;
            }
            if (i2 != i || this.b != -1 || this.c != -1) {
                return new glk(i2, -1, -1);
            }
        }
        return this;
    }

    public final boolean c() {
        return this == e;
    }

    public final boolean d(int i, boolean z) {
        int i2;
        if (c()) {
            return true;
        }
        int i3 = ~i;
        int i4 = this.a;
        if ((i3 & i4) != 0) {
            return false;
        }
        if ((!z && this.c != -1) || (i4 & 9) == 9 || (i2 = i4 & 96) == 96) {
            return false;
        }
        return i2 == 0 || this.b != -1;
    }

    public final boolean e(flk flkVar) {
        int i = flkVar.u;
        int i2 = flkVar.t;
        boolean z = true;
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                z = false;
            } else if (i2 != 5) {
                throw null;
            }
        }
        return d(i, z);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof glk) {
            glk glkVar = (glk) obj;
            if (glkVar.a == this.a && glkVar.b == this.b && glkVar.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return (this.a & 128) != 0;
    }

    public final void g(StringBuilder sb) {
        if (c()) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = this.a & (-129);
            int i3 = 1 << i;
            if (i3 > i2) {
                break;
            }
            if ((i2 & i3) != 0) {
                sb.append(" #(+,-0".charAt(i));
            }
            i++;
        }
        int i4 = this.b;
        if (i4 != -1) {
            sb.append(i4);
        }
        int i5 = this.c;
        if (i5 != -1) {
            sb.append('.');
            sb.append(i5);
        }
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }
}
