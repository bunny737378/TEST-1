package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class cu1 implements hc3 {
    public final yb3 q;

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    public cu1(yb3 yb3Var, zs1 zs1Var, String str, Long l) throws IOException {
        yb3Var.getClass();
        this.q = yb3Var;
        wt1 wt1Var = p2a.a;
        o83 o83Var = m83.a;
        boolean z = true;
        if (!xcg.o1(str, "multipart/", true)) {
            throw new kj2("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) str));
        }
        int length = str.length();
        int i = 0;
        char c = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (c != 0) {
                if (c == 1) {
                    if (cCharAt != '=') {
                        if (cCharAt != ';') {
                            if (cCharAt != ',') {
                                if (cCharAt != ' ') {
                                    if (i2 == 0 && xcg.n1(str, "boundary=", i, true)) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                c = 0;
                            }
                        } else {
                            i2 = 0;
                        }
                    } else {
                        c = 2;
                    }
                } else if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            c = 3;
                        }
                    } else if (cCharAt == '\"') {
                        c = 1;
                        i2 = 0;
                    } else if (cCharAt == '\\') {
                        c = 4;
                    }
                } else if (cCharAt == '\"') {
                    c = 3;
                } else if (cCharAt == ',') {
                    c = 0;
                } else if (cCharAt == ';') {
                    c = 1;
                    i2 = 0;
                }
            } else if (cCharAt == ';') {
                c = 1;
                i2 = 0;
            }
            i++;
        }
        if (i == -1) {
            w46.k("Failed to parse multipart: Content-Type's boundary parameter is missing");
            throw null;
        }
        int i3 = i + 9;
        byte[] bArr = new byte[74];
        m1d m1dVar = new m1d();
        p2a.a(m1dVar, bArr, (byte) 13);
        p2a.a(m1dVar, bArr, (byte) 10);
        p2a.a(m1dVar, bArr, (byte) 45);
        p2a.a(m1dVar, bArr, (byte) 45);
        int length2 = str.length();
        char c2 = 0;
        while (i3 < length2) {
            char cCharAt2 = str.charAt(i3);
            int i4 = cCharAt2 & 65535;
            if (i4 > 127) {
                jn4.y(16);
                String string = Integer.toString(i4, 16);
                string.getClass();
                throw new IOException("Failed to parse multipart: wrong boundary byte 0x" + string + " - should be 7bit character");
            }
            if (c2 != 0) {
                if (c2 != z) {
                    if (c2 == 2) {
                        if (cCharAt2 == '\"') {
                            break;
                        } else if (cCharAt2 != '\\') {
                            p2a.a(m1dVar, bArr, (byte) i4);
                        } else {
                            c2 = 3;
                        }
                    } else if (c2 == 3) {
                        p2a.a(m1dVar, bArr, (byte) i4);
                        c2 = 2;
                    }
                } else if (cCharAt2 == ' ' || cCharAt2 == ',' || cCharAt2 == ';') {
                    break;
                } else {
                    p2a.a(m1dVar, bArr, (byte) i4);
                }
            } else if (cCharAt2 == ' ') {
                continue;
            } else if (cCharAt2 == '\"') {
                c2 = 2;
            } else {
                if (cCharAt2 == ',' || cCharAt2 == ';') {
                    break;
                }
                p2a.a(m1dVar, bArr, (byte) i4);
                c2 = 1;
            }
            i3++;
            z = true;
        }
        int i5 = m1dVar.q;
        if (i5 == 4) {
            w46.k("Empty multipart boundary is not allowed");
            throw null;
        }
        byte[] bArrE0 = ze0.E0(bArr, 0, i5);
        e77.N(this, 0, new l2a(zs1Var, new wt1(bArrE0, 0, bArrE0.length), l, null), 3);
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.q;
    }
}
