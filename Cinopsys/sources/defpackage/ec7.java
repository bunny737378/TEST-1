package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ec7 implements Closeable {
    public int A;
    public int[] B;
    public String[] D;
    public int[] E;
    public final Reader q;
    public long z;
    public int F = 2;
    public final char[] t = new char[1024];
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public byte y = 0;
    public int C = 1;

    public ec7(Reader reader) {
        int[] iArr = new int[32];
        this.B = iArr;
        iArr[0] = 6;
        this.D = new String[32];
        this.E = new int[32];
        this.q = reader;
    }

    public final char B() throws kj2 {
        int i;
        if (this.u == this.v && !i(1)) {
            N("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.u;
        int i3 = i2 + 1;
        this.u = i3;
        char[] cArr = this.t;
        char c = cArr[i2];
        if (c != '\n') {
            if (c != '\"') {
                if (c != '\'') {
                    if (c != '/' && c != '\\') {
                        if (c == 'b') {
                            return '\b';
                        }
                        if (c == 'f') {
                            return '\f';
                        }
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c == 'r') {
                            return '\r';
                        }
                        if (c == 't') {
                            return '\t';
                        }
                        if (c != 'u') {
                            N("Invalid escape sequence");
                            throw null;
                        }
                        if (i2 + 5 > this.v && !i(4)) {
                            N("Unterminated escape sequence");
                            throw null;
                        }
                        int i4 = this.u;
                        int i5 = i4 + 4;
                        int i6 = 0;
                        while (i4 < i5) {
                            char c2 = cArr[i4];
                            int i7 = i6 << 4;
                            if (c2 >= '0' && c2 <= '9') {
                                i = c2 - '0';
                            } else if (c2 >= 'a' && c2 <= 'f') {
                                i = c2 - 'W';
                            } else {
                                if (c2 < 'A' || c2 > 'F') {
                                    N("Malformed Unicode escape \\u".concat(new String(cArr, this.u, 4)));
                                    throw null;
                                }
                                i = c2 - '7';
                            }
                            i6 = i + i7;
                            i4++;
                        }
                        this.u += 4;
                        return (char) i6;
                    }
                }
            }
            return c;
        }
        if (this.F == 3) {
            N("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.w++;
        this.x = i3;
        if (this.F == 3) {
            N("Invalid escaped character \"'\" in strict mode");
            throw null;
        }
        return c;
    }

    public final void E(char c) throws kj2 {
        do {
            int i = this.u;
            int i2 = this.v;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.t[i];
                if (c2 == c) {
                    this.u = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.u = i3;
                    B();
                    i = this.u;
                    i2 = this.v;
                } else {
                    if (c2 == '\n') {
                        this.w++;
                        this.x = i3;
                    }
                    i = i3;
                }
            }
            this.u = i;
        } while (i(1));
        N("Unterminated string");
        throw null;
    }

    public final void G() {
        char c;
        do {
            if (this.u >= this.v && !i(1)) {
                return;
            }
            int i = this.u;
            int i2 = i + 1;
            this.u = i2;
            c = this.t[i];
            if (c == '\n') {
                this.w++;
                this.x = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void K() throws kj2 {
        do {
            int i = 0;
            while (true) {
                int i2 = this.u + i;
                if (i2 < this.v) {
                    char c = this.t[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        c();
                    }
                    this.u += i;
                    return;
                }
                this.u = i2;
            }
        } while (i(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M() throws IOException {
        int i = 0;
        do {
            int iG = this.y;
            if (iG == 0) {
                iG = g();
            }
            switch (iG) {
                case 1:
                    z(3);
                    i++;
                    this.y = (byte) 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.D[this.C - 1] = null;
                    }
                    this.C--;
                    i--;
                    this.y = (byte) 0;
                    break;
                case 3:
                    z(1);
                    i++;
                    this.y = (byte) 0;
                    break;
                case 4:
                    this.C--;
                    i--;
                    this.y = (byte) 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.y = (byte) 0;
                    break;
                case 8:
                    E('\'');
                    this.y = (byte) 0;
                    break;
                case 9:
                    E('\"');
                    this.y = (byte) 0;
                    break;
                case 10:
                    K();
                    this.y = (byte) 0;
                    break;
                case 12:
                    E('\'');
                    if (i == 0) {
                        this.D[this.C - 1] = "<skipped>";
                    }
                    this.y = (byte) 0;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    E('\"');
                    if (i == 0) {
                        this.D[this.C - 1] = "<skipped>";
                    }
                    this.y = (byte) 0;
                    break;
                case 14:
                    K();
                    if (i == 0) {
                        this.D[this.C - 1] = "<skipped>";
                    }
                    this.y = (byte) 0;
                    break;
                case 16:
                    this.u += this.A;
                    this.y = (byte) 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.E;
        int i2 = this.C - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final void N(String str) throws kj2 {
        throw new kj2(str + m() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
    }

    public final IllegalStateException O(String str) {
        String str2;
        String str3 = y() == 9 ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sbU = lra.u("Expected ", str, " but was ");
        switch (y()) {
            case 1:
                str2 = "BEGIN_ARRAY";
                break;
            case 2:
                str2 = "END_ARRAY";
                break;
            case 3:
                str2 = "BEGIN_OBJECT";
                break;
            case 4:
                str2 = "END_OBJECT";
                break;
            case 5:
                str2 = "NAME";
                break;
            case 6:
                str2 = "STRING";
                break;
            case 7:
                str2 = "NUMBER";
                break;
            case 8:
                str2 = "BOOLEAN";
                break;
            case 9:
                str2 = "NULL";
                break;
            case 10:
                str2 = "END_DOCUMENT";
                break;
            default:
                str2 = "null";
                break;
        }
        sbU.append(str2);
        sbU.append(m());
        sbU.append("\nSee ");
        sbU.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str3));
        return new IllegalStateException(sbU.toString());
    }

    public final void c() throws kj2 {
        if (this.F == 1) {
            return;
        }
        N("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.y = (byte) 0;
        this.B[0] = 8;
        this.C = 1;
        this.q.close();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:115:0x0189  */
    /* JADX WARN: Code duplicated, block: B:117:0x018c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0199  */
    /* JADX WARN: Code duplicated, block: B:122:0x019d A[PHI: r1 r10
      0x019d: PHI (r1v56 int) = (r1v55 int), (r1v72 int) binds: [B:114:0x0187, B:121:0x0199] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r10v6 int) = (r10v5 int), (r10v7 int) binds: [B:114:0x0187, B:121:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0211  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x0233 A[DONT_INVERT, PHI: r8
      0x0233: PHI (r8v19 char) = (r8v18 char), (r8v20 char) binds: [B:161:0x020f, B:173:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0235  */
    /* JADX WARN: Code duplicated, block: B:187:0x024f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0252  */
    /* JADX WARN: Code duplicated, block: B:192:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0262 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0263  */
    /* JADX WARN: Code duplicated, block: B:200:0x026d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0275  */
    /* JADX WARN: Code duplicated, block: B:263:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0194 A[SYNTHETIC] */
    public final int g() throws IOException {
        int iP;
        int i;
        String str;
        String str2;
        byte b;
        byte b2;
        char c;
        int i2;
        int i3;
        boolean z;
        int i4;
        char c2;
        char c3;
        int i5;
        char c4;
        int[] iArr = this.B;
        boolean z2 = true;
        int i6 = this.C - 1;
        int i7 = iArr[i6];
        char[] cArr = this.t;
        if (i7 == 1) {
            iArr[i6] = 2;
        } else if (i7 == 2) {
            int iP2 = p(true);
            if (iP2 != 44) {
                if (iP2 != 59) {
                    if (iP2 == 93) {
                        this.y = (byte) 4;
                        return 4;
                    }
                    N("Unterminated array");
                    throw null;
                }
                c();
            }
        } else {
            if (i7 == 3 || i7 == 5) {
                iArr[i6] = 4;
                if (i7 == 5 && (iP = p(true)) != 44) {
                    if (iP != 59) {
                        if (iP == 125) {
                            this.y = (byte) 2;
                            return 2;
                        }
                        N("Unterminated object");
                        throw null;
                    }
                    c();
                }
                int iP3 = p(true);
                if (iP3 == 34) {
                    this.y = (byte) 13;
                    return 13;
                }
                if (iP3 == 39) {
                    c();
                    this.y = (byte) 12;
                    return 12;
                }
                if (iP3 == 125) {
                    if (i7 != 5) {
                        this.y = (byte) 2;
                        return 2;
                    }
                    N("Expected name");
                    throw null;
                }
                c();
                this.u--;
                if (l((char) iP3)) {
                    this.y = (byte) 14;
                    return 14;
                }
                N("Expected name");
                throw null;
            }
            if (i7 == 4) {
                iArr[i6] = 5;
                int iP4 = p(true);
                if (iP4 != 58) {
                    if (iP4 != 61) {
                        N("Expected ':'");
                        throw null;
                    }
                    c();
                    if (this.u < this.v || i(1)) {
                        int i8 = this.u;
                        if (cArr[i8] == '>') {
                            this.u = i8 + 1;
                        }
                    }
                }
            } else if (i7 == 6) {
                if (this.F == 1) {
                    p(true);
                    int i9 = this.u;
                    this.u = i9 - 1;
                    if (i9 + 4 <= this.v || i(5)) {
                        int i10 = this.u;
                        if (cArr[i10] == ')' && cArr[i10 + 1] == ']' && cArr[i10 + 2] == '}' && cArr[i10 + 3] == '\'' && cArr[i10 + 4] == '\n') {
                            this.u = i10 + 5;
                        }
                    }
                }
                this.B[this.C - 1] = 7;
            } else if (i7 == 7) {
                if (p(false) == -1) {
                    this.y = (byte) 17;
                    return 17;
                }
                c();
                this.u--;
            } else if (i7 == 8) {
                ds.r("JsonReader is closed");
                return 0;
            }
        }
        int iP5 = p(true);
        if (iP5 == 34) {
            this.y = (byte) 9;
            return 9;
        }
        if (iP5 == 39) {
            c();
            this.y = (byte) 8;
            return 8;
        }
        if (iP5 == 44 || iP5 == 59) {
            i = 1;
        } else {
            if (iP5 == 91) {
                this.y = (byte) 3;
                return 3;
            }
            if (iP5 != 93) {
                if (iP5 == 123) {
                    this.y = (byte) 1;
                    return 1;
                }
                int i11 = this.u - 1;
                this.u = i11;
                char c5 = cArr[i11];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    b = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            b2 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        b = 7;
                        if (b2 != 0) {
                            return b2;
                        }
                        i2 = this.u;
                        i3 = this.v;
                        z = true;
                        i4 = 0;
                        long j = 0;
                        boolean z3 = false;
                        c2 = 0;
                        while (true) {
                            if (i2 + i4 != i3) {
                                c3 = cArr[i2 + i4];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i4++;
                                            z2 = true;
                                        }
                                    } else if (c3 == '-') {
                                        if (c2 == 0) {
                                            z3 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                        }
                                        i4++;
                                        z2 = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == z2 || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i4++;
                                            z2 = true;
                                        } else if (!l(c3)) {
                                            c4 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                    this.A = i4;
                                                    i5 = 16;
                                                    this.y = (byte) 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                c4 = 2;
                                                if (c2 != c4) {
                                                }
                                                this.A = i4;
                                                i5 = 16;
                                                this.y = (byte) 16;
                                            } else {
                                                long j5 = j;
                                                if (!z3) {
                                                    j5 = -j5;
                                                }
                                                this.z = j5;
                                                this.u += i4;
                                                i5 = 15;
                                                this.y = (byte) 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i4++;
                                        z2 = true;
                                    }
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (l(cArr[this.u])) {
                                        N("Expected value");
                                        throw null;
                                    }
                                    c();
                                    this.y = (byte) 10;
                                    return 10;
                                }
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i4++;
                                z2 = true;
                            } else if (i4 == cArr.length) {
                                if (!i(i4 + 1)) {
                                    i2 = this.u;
                                    i3 = this.v;
                                    c3 = cArr[i2 + i4];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i4++;
                                            z2 = true;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i4++;
                                            z2 = true;
                                        }
                                        if (i5 != 0) {
                                            return i5;
                                        }
                                        if (l(cArr[this.u])) {
                                            N("Expected value");
                                            throw null;
                                        }
                                        c();
                                        this.y = (byte) 10;
                                        return 10;
                                    }
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i4++;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.A = i4;
                                    i5 = 16;
                                    this.y = (byte) 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.A = i4;
                                    i5 = 16;
                                    this.y = (byte) 16;
                                }
                                if (i5 != 0) {
                                    return i5;
                                }
                                if (l(cArr[this.u])) {
                                    N("Expected value");
                                    throw null;
                                }
                                c();
                                this.y = (byte) 10;
                                return 10;
                            }
                            i5 = 0;
                            if (i5 != 0) {
                                return i5;
                            }
                            if (l(cArr[this.u])) {
                                N("Expected value");
                                throw null;
                            }
                            c();
                            this.y = (byte) 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    b = 6;
                }
                boolean z4 = this.F != 3;
                int length = str.length();
                int i12 = 0;
                while (true) {
                    int i13 = this.u;
                    int i14 = this.v;
                    if (i12 >= length) {
                        if ((i13 + length >= i14 && !i(length + 1)) || !l(cArr[this.u + length])) {
                            this.u += length;
                            this.y = b;
                            b2 = b;
                            break;
                        }
                        break;
                    }
                    if ((i13 + i12 < i14 || i(i12 + 1)) && ((c = cArr[this.u + i12]) == str.charAt(i12) || (z4 && c == str2.charAt(i12)))) {
                        i12++;
                    }
                    b2 = 0;
                    break;
                }
                if (b2 != 0) {
                    return b2;
                }
                i2 = this.u;
                i3 = this.v;
                z = true;
                i4 = 0;
                long j6 = 0;
                boolean z5 = false;
                c2 = 0;
                while (true) {
                    if (i2 + i4 != i3) {
                        c3 = cArr[i2 + i4];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i4++;
                                z2 = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i4++;
                                z2 = true;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (l(cArr[this.u])) {
                                N("Expected value");
                                throw null;
                            }
                            c();
                            this.y = (byte) 10;
                            return 10;
                        }
                        if (c2 != 5) {
                        }
                        c2 = 6;
                        i4++;
                        z2 = true;
                    } else if (i4 == cArr.length) {
                        if (!i(i4 + 1)) {
                            i2 = this.u;
                            i3 = this.v;
                            c3 = cArr[i2 + i4];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i4++;
                                    z2 = true;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i4++;
                                    z2 = true;
                                }
                                if (i5 != 0) {
                                    return i5;
                                }
                                if (l(cArr[this.u])) {
                                    N("Expected value");
                                    throw null;
                                }
                                c();
                                this.y = (byte) 10;
                                return 10;
                            }
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            i4++;
                            z2 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.A = i4;
                            i5 = 16;
                            this.y = (byte) 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.A = i4;
                            i5 = 16;
                            this.y = (byte) 16;
                        }
                        if (i5 != 0) {
                            return i5;
                        }
                        if (l(cArr[this.u])) {
                            N("Expected value");
                            throw null;
                        }
                        c();
                        this.y = (byte) 10;
                        return 10;
                    }
                    i5 = 0;
                    if (i5 != 0) {
                        return i5;
                    }
                    if (l(cArr[this.u])) {
                        N("Expected value");
                        throw null;
                    }
                    c();
                    this.y = (byte) 10;
                    return 10;
                }
            }
            i = 1;
            if (i7 == 1) {
                this.y = (byte) 4;
                return 4;
            }
        }
        if (i7 != i && i7 != 2) {
            N("Unexpected value");
            throw null;
        }
        c();
        this.u -= i;
        this.y = (byte) 7;
        return 7;
    }

    public final boolean i(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.x;
        int i5 = this.u;
        this.x = i4 - i5;
        int i6 = this.v;
        char[] cArr = this.t;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.v = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.v = 0;
        }
        this.u = 0;
        do {
            int i8 = this.v;
            int i9 = this.q.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.v + i9;
            this.v = i2;
            if (this.w == 0 && (i3 = this.x) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.u++;
                this.x = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final boolean l(char c) throws kj2 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    public final String m() {
        StringBuilder sbS = cg5.s(this.w + 1, (this.u - this.x) + 1, " at line ", " column ", " path ");
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.C; i++) {
            int i2 = this.B[i];
            switch (i2) {
                case 1:
                case 2:
                    int i3 = this.E[i];
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.D[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(bjb.C(i2, "Unknown scope value: "));
            }
        }
        sbS.append(sb.toString());
        return sbS.toString();
    }

    public final int p(boolean z) throws IOException {
        int i = this.u;
        int i2 = this.v;
        while (true) {
            if (i == i2) {
                this.u = i;
                if (!i(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m()));
                    }
                    return -1;
                }
                i = this.u;
                i2 = this.v;
            }
            int i3 = i + 1;
            char[] cArr = this.t;
            char c = cArr[i];
            if (c == '\n') {
                this.w++;
                this.x = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.u = i3;
                    if (i3 == i2) {
                        this.u = i;
                        boolean zI = i(2);
                        this.u++;
                        if (zI) {
                        }
                        return c;
                    }
                    c();
                    int i4 = this.u;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.u = i4 + 1;
                        while (true) {
                            if (this.u + 2 > this.v && !i(2)) {
                                N("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.u;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.u;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.v;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.w++;
                                this.x = i5 + 1;
                            }
                            this.u++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.u = i4 + 1;
                        G();
                        i = this.u;
                        i2 = this.v;
                    }
                } else {
                    if (c != '#') {
                        this.u = i3;
                        return c;
                    }
                    this.u = i3;
                    c();
                    G();
                    i = this.u;
                    i2 = this.v;
                }
            }
            i = i3;
        }
    }

    public final String r(char c) throws kj2 {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.u;
            int i3 = this.v;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.t;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (this.F == 3 && c2 < ' ') {
                            N("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                            throw null;
                        }
                        if (c2 == c) {
                            this.u = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.u = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 << 1, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(B());
                            i2 = this.u;
                            i3 = this.v;
                        } else {
                            if (c2 == '\n') {
                                this.w++;
                                this.x = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) << 1, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.u = i2;
        } while (i(1));
        N("Unterminated string");
        throw null;
    }

    public final String toString() {
        return ec7.class.getSimpleName().concat(m());
    }

    public final String v() throws IOException {
        String str;
        int iG = this.y;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 10) {
            str = w();
        } else if (iG == 8) {
            str = r('\'');
        } else if (iG == 9) {
            str = r('\"');
        } else if (iG == 11) {
            str = null;
        } else if (iG == 15) {
            str = Long.toString(this.z);
        } else {
            if (iG != 16) {
                throw O("a string");
            }
            str = new String(this.t, this.u, this.A);
            this.u += this.A;
        }
        this.y = (byte) 0;
        int[] iArr = this.E;
        int i = this.C - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String w() throws kj2 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.u + i2;
                int i4 = this.v;
                char[] cArr = this.t;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.u, i2);
                    this.u += i2;
                    if (!i(1)) {
                    }
                } else if (!i(i2 + 1)) {
                    i = i2;
                }
                int i5 = this.u;
                if (sb == null) {
                    string = new String(cArr, i5, i);
                } else {
                    sb.append(cArr, i5, i);
                    string = sb.toString();
                }
                this.u += i;
                return string;
            }
        }
    }

    public final int y() throws IOException {
        int iG = this.y;
        if (iG == 0) {
            iG = g();
        }
        switch (iG) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void z(int i) {
        int i2 = this.C;
        int[] iArr = this.B;
        if (i2 == iArr.length) {
            int i3 = i2 << 1;
            this.B = Arrays.copyOf(iArr, i3);
            this.E = Arrays.copyOf(this.E, i3);
            this.D = (String[]) Arrays.copyOf(this.D, i3);
        }
        int[] iArr2 = this.B;
        int i4 = this.C;
        this.C = i4 + 1;
        iArr2[i4] = i;
    }
}
